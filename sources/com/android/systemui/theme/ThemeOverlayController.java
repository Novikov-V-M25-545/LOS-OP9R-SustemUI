package com.android.systemui.theme;

import android.R;
import android.app.ActivityManager;
import android.app.UiModeManager;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.om.FabricatedOverlay;
import android.content.om.OverlayIdentifier;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.content.theming.ThemeStyle;
import android.database.ContentObserver;
import android.graphics.Color;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.monet.CustomDynamicColors;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda0;
import com.android.systemui.monet.DynamicColors;
import com.android.systemui.monet.DynamicColors$$ExternalSyntheticLambda0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import lineageos.providers.LineageSettings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ThemeOverlayController implements CoreStartable, Dumpable {
    public FabricatedOverlay mAccentOverlay;
    public final ActivityManager mActivityManager;
    public final Executor mBgExecutor;
    public final Handler mBgHandler;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass4 mBroadcastReceiver;
    protected ColorScheme mColorScheme;
    public final Context mContext;
    public final ThemeOverlayController$$ExternalSyntheticLambda0 mContrastChangeListener;
    public ColorScheme mDarkColorScheme;
    public boolean mDeferredThemeEvaluation;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final AnonymousClass1 mDeviceProvisionedListener;
    public FabricatedOverlay mDynamicOverlay;
    public final ReadonlyStateFlow mIsKeyguardOnAsleepState;
    public final boolean mIsMonetEnabled;
    public ColorScheme mLightColorScheme;
    public final Executor mMainExecutor;
    public boolean mNeedsOverlayCreation;
    public FabricatedOverlay mNeutralOverlay;
    public final AnonymousClass2 mOnColorsChangedListener;
    public final Resources mResources;
    public final SecureSettings mSecureSettings;
    public boolean mSkipSettingChange;
    public final SystemPropertiesHelper mSystemPropertiesHelper;
    public final ThemeOverlayApplier mThemeManager;
    public final UserScopedService mUiModeManagerProvider;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final UserTracker.Callback mUserTrackerCallback;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WallpaperManager mWallpaperManager;
    protected final SparseArray mCurrentColors = new SparseArray();
    public int mMainWallpaperColor = 0;
    public double mContrast = 0.0d;
    protected int mThemeStyle = 1;
    public boolean mAcceptColorEvents = true;
    public final SparseArray mDeferredWallpaperColors = new SparseArray();
    public final SparseIntArray mDeferredWallpaperColorsFlags = new SparseIntArray();

    /* JADX INFO: renamed from: com.android.systemui.theme.ThemeOverlayController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ ThemeOverlayController this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            ThemeOverlayController themeOverlayController = this.this$0;
            if (((DeviceProvisionedControllerImpl) themeOverlayController.mDeviceProvisionedController).isCurrentUserSetup() && themeOverlayController.mDeferredThemeEvaluation) {
                Log.i("ThemeOverlayController", "Applying deferred theme");
                themeOverlayController.mDeferredThemeEvaluation = false;
                themeOverlayController.reevaluateSystemTheme(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.theme.ThemeOverlayController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements WallpaperManager.OnColorsChangedListener {
        public /* synthetic */ ThemeOverlayController this$0;

        @Override // android.app.WallpaperManager.OnColorsChangedListener
        public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
            throw new IllegalStateException("This should never be invoked, all messages should arrive on the overload that has a user id");
        }

        public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
            WallpaperColors wallpaperColors2 = (WallpaperColors) this.this$0.mCurrentColors.get(i2);
            if (wallpaperColors == null || !wallpaperColors.equals(wallpaperColors2)) {
                boolean z = i2 == ((UserTrackerImpl) this.this$0.mUserTracker).getUserId();
                ThemeOverlayController themeOverlayController = this.this$0;
                boolean z2 = themeOverlayController.mWakefulnessLifecycle.mWakefulness != 0;
                if (!z || themeOverlayController.mAcceptColorEvents || !z2) {
                    if (z && wallpaperColors != null) {
                        themeOverlayController.mAcceptColorEvents = false;
                        themeOverlayController.mDeferredWallpaperColors.put(i2, null);
                        this.this$0.mDeferredWallpaperColorsFlags.put(i2, 0);
                    }
                    this.this$0.handleWallpaperColors(wallpaperColors, i, i2);
                    return;
                }
                themeOverlayController.mDeferredWallpaperColors.put(i2, wallpaperColors);
                this.this$0.mDeferredWallpaperColorsFlags.put(i2, i);
                Log.i("ThemeOverlayController", "colors received; processing deferred until screen off: " + wallpaperColors + " user: " + i2);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.theme.ThemeOverlayController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements UserTracker.Callback {
        public /* synthetic */ ThemeOverlayController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ThemeOverlayController themeOverlayController = this.this$0;
            UiModeManager uiModeManager = (UiModeManager) ((UserScopedServiceImpl) themeOverlayController.mUiModeManagerProvider).forUser(UserHandle.of(i));
            ThemeOverlayController$$ExternalSyntheticLambda0 themeOverlayController$$ExternalSyntheticLambda0 = themeOverlayController.mContrastChangeListener;
            uiModeManager.removeContrastChangeListener(themeOverlayController$$ExternalSyntheticLambda0);
            uiModeManager.addContrastChangeListener(themeOverlayController.mMainExecutor, themeOverlayController$$ExternalSyntheticLambda0);
            themeOverlayController.mContrast = uiModeManager.getContrast();
            boolean zIsManagedProfile = themeOverlayController.mUserManager.isManagedProfile(i);
            if (((DeviceProvisionedControllerImpl) themeOverlayController.mDeviceProvisionedController).isCurrentUserSetup() || !zIsManagedProfile) {
                themeOverlayController.reevaluateSystemTheme(true);
                return;
            }
            Log.i("ThemeOverlayController", "User setup not finished when new user event was received. Deferring... Managed profile? " + zIsManagedProfile);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.theme.ThemeOverlayController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ ThemeOverlayController$$ExternalSyntheticLambda3 val$whenAsleepHandler;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            this.val$whenAsleepHandler.run();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HardwareDefaultSetting extends Record {
        public final String colorSource;
        public final Color seedColor;
        public final int style;

        public HardwareDefaultSetting(Color color, int i, String str) {
            this.seedColor = color;
            this.style = i;
            this.colorSource = str;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof HardwareDefaultSetting)) {
                return false;
            }
            HardwareDefaultSetting hardwareDefaultSetting = (HardwareDefaultSetting) obj;
            return this.style == hardwareDefaultSetting.style && Objects.equals(this.seedColor, hardwareDefaultSetting.seedColor) && Objects.equals(this.colorSource, hardwareDefaultSetting.colorSource);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.style;
            Color color = this.seedColor;
            String str = this.colorSource;
            int iHashCode = Objects.hashCode(color);
            return Objects.hashCode(str) + ((iHashCode + (i * 31)) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.seedColor, Integer.valueOf(this.style), this.colorSource};
            String[] strArrSplit = "seedColor;style;colorSource".length() == 0 ? new String[0] : "seedColor;style;colorSource".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(HardwareDefaultSetting.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.android.systemui.theme.ThemeOverlayController$4] */
    public ThemeOverlayController(Context context, BroadcastDispatcher broadcastDispatcher, Handler handler, Executor executor, Executor executor2, ThemeOverlayApplier themeOverlayApplier, SecureSettings secureSettings, WallpaperManager wallpaperManager, UserManager userManager, DeviceProvisionedController deviceProvisionedController, UserTracker userTracker, DumpManager dumpManager, FeatureFlags featureFlags, Resources resources, WakefulnessLifecycle wakefulnessLifecycle, JavaAdapter javaAdapter, KeyguardTransitionInteractor keyguardTransitionInteractor, UiModeManager uiModeManager, UserScopedService userScopedService, ActivityManager activityManager, SystemPropertiesHelper systemPropertiesHelper) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceProvisionedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnColorsChangedListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass3;
        ThemeOverlayController$$ExternalSyntheticLambda0 themeOverlayController$$ExternalSyntheticLambda0 = new ThemeOverlayController$$ExternalSyntheticLambda0();
        themeOverlayController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContrastChangeListener = themeOverlayController$$ExternalSyntheticLambda0;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.theme.ThemeOverlayController.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (!"android.intent.action.PROFILE_ADDED".equals(intent.getAction())) {
                    if ("android.intent.action.WALLPAPER_CHANGED".equals(intent.getAction())) {
                        if (intent.getBooleanExtra("android.service.wallpaper.extra.FROM_FOREGROUND_APP", false)) {
                            ThemeOverlayController.this.mAcceptColorEvents = true;
                            Log.i("ThemeOverlayController", "Wallpaper changed, allowing color events again");
                            return;
                        } else {
                            Log.i("ThemeOverlayController", "Wallpaper changed from background app, keep deferring color events. Accepting: " + ThemeOverlayController.this.mAcceptColorEvents);
                            return;
                        }
                    }
                    return;
                }
                UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class);
                boolean zIsManagedProfile = ThemeOverlayController.this.mUserManager.isManagedProfile(userHandle.getIdentifier());
                if (((DeviceProvisionedControllerImpl) ThemeOverlayController.this.mDeviceProvisionedController).isUserSetup(userHandle.getIdentifier()) || !zIsManagedProfile) {
                    if (!ThemeOverlayController.this.isPrivateProfile(userHandle)) {
                        ThemeOverlayController.this.reevaluateSystemTheme(true);
                        return;
                    } else {
                        ThemeOverlayController.this.mDeferredThemeEvaluation = true;
                        Log.i("ThemeOverlayController", "Deferring theme for private profile till user setup is complete");
                        return;
                    }
                }
                Log.i("ThemeOverlayController", "User setup not finished when " + intent.getAction() + " was received. Deferring... Managed profile? " + zIsManagedProfile);
            }
        };
        this.mContext = context;
        this.mIsMonetEnabled = ((FeatureFlagsClassicDebug) featureFlags).isEnabled(Flags.MONET);
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUserManager = userManager;
        this.mBgExecutor = executor2;
        this.mMainExecutor = executor;
        this.mBgHandler = handler;
        this.mThemeManager = themeOverlayApplier;
        this.mSecureSettings = secureSettings;
        this.mWallpaperManager = wallpaperManager;
        this.mUserTracker = userTracker;
        this.mResources = resources;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUiModeManagerProvider = userScopedService;
        this.mActivityManager = activityManager;
        this.mSystemPropertiesHelper = systemPropertiesHelper;
        dumpManager.registerDumpable("ThemeOverlayController", this);
        KeyguardState.Companion companion = KeyguardState.Companion;
        Objects.requireNonNull(companion);
        ThemeOverlayController$$ExternalSyntheticLambda1 themeOverlayController$$ExternalSyntheticLambda1 = new ThemeOverlayController$$ExternalSyntheticLambda1();
        themeOverlayController$$ExternalSyntheticLambda1.f$0 = companion;
        VarHandle.storeStoreFence();
        Flow flowIsFinishedInStateWhere = keyguardTransitionInteractor.isFinishedInStateWhere(themeOverlayController$$ExternalSyntheticLambda1);
        Boolean bool = Boolean.FALSE;
        this.mIsKeyguardOnAsleepState = FlowKt.stateIn(flowIsFinishedInStateWhere, javaAdapter.applicationScope, SharingStarted.Companion.Eagerly, bool);
    }

    public final void assignColorsToOverlay(FabricatedOverlay fabricatedOverlay, List list, Boolean bool) {
        ThemeOverlayController$$ExternalSyntheticLambda5 themeOverlayController$$ExternalSyntheticLambda5 = new ThemeOverlayController$$ExternalSyntheticLambda5();
        themeOverlayController$$ExternalSyntheticLambda5.f$0 = this;
        themeOverlayController$$ExternalSyntheticLambda5.f$1 = bool;
        themeOverlayController$$ExternalSyntheticLambda5.f$2 = fabricatedOverlay;
        VarHandle.storeStoreFence();
        list.forEach(themeOverlayController$$ExternalSyntheticLambda5);
    }

    public final void createOverlays(int i) {
        this.mDarkColorScheme = new ColorScheme(i, true, this.mThemeStyle, this.mContrast);
        this.mLightColorScheme = new ColorScheme(i, false, this.mThemeStyle, this.mContrast);
        this.mColorScheme = isNightMode() ? this.mDarkColorScheme : this.mLightColorScheme;
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay = newFabricatedOverlay("accent");
        this.mAccentOverlay = fabricatedOverlayNewFabricatedOverlay;
        final int i2 = 0;
        final int i3 = 1;
        List list = (List) Arrays.asList(new Pair("accent1", new DynamicColors$$ExternalSyntheticLambda0(0)), new Pair("accent2", new DynamicColors$$ExternalSyntheticLambda0(1)), new Pair("accent3", new DynamicColors$$ExternalSyntheticLambda0(2))).stream().flatMap(new DynamicColors$$ExternalSyntheticLambda0(6)).collect(Collectors.toList());
        Boolean bool = Boolean.FALSE;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay, list, bool);
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay2 = newFabricatedOverlay("neutral");
        this.mNeutralOverlay = fabricatedOverlayNewFabricatedOverlay2;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay2, (List) Arrays.asList(new Pair("neutral1", new DynamicColors$$ExternalSyntheticLambda0(3)), new Pair("neutral2", new DynamicColors$$ExternalSyntheticLambda0(4))).stream().flatMap(new DynamicColors$$ExternalSyntheticLambda0(6)).collect(Collectors.toList()), bool);
        FabricatedOverlay fabricatedOverlayNewFabricatedOverlay3 = newFabricatedOverlay("dynamic");
        this.mDynamicOverlay = fabricatedOverlayNewFabricatedOverlay3;
        assignColorsToOverlay(fabricatedOverlayNewFabricatedOverlay3, DynamicColors.generateSysUINames(new MaterialDynamicColors().allDynamicColors().stream().filter(new Predicate() { // from class: com.android.systemui.monet.DynamicColors$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Supplier supplier = (Supplier) obj;
                switch (i2) {
                    case 0:
                        return !((DynamicColor) supplier.get()).name.contains("fixed");
                    default:
                        return ((DynamicColor) supplier.get()).name.contains("fixed");
                }
            }
        }).toList()), bool);
        assignColorsToOverlay(this.mDynamicOverlay, DynamicColors.generateSysUINames(new MaterialDynamicColors().allDynamicColors().stream().filter(new Predicate() { // from class: com.android.systemui.monet.DynamicColors$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Supplier supplier = (Supplier) obj;
                switch (i3) {
                    case 0:
                        return !((DynamicColor) supplier.get()).name.contains("fixed");
                    default:
                        return ((DynamicColor) supplier.get()).name.contains("fixed");
                }
            }
        }).toList()), Boolean.TRUE);
        FabricatedOverlay fabricatedOverlay = this.mDynamicOverlay;
        CustomDynamicColors customDynamicColors = new CustomDynamicColors();
        customDynamicColors.mMdc = new MaterialDynamicColors();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda0 = new CustomDynamicColors$$ExternalSyntheticLambda0(i2);
        customDynamicColors$$ExternalSyntheticLambda0.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda02 = new CustomDynamicColors$$ExternalSyntheticLambda0(2);
        customDynamicColors$$ExternalSyntheticLambda02.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda03 = new CustomDynamicColors$$ExternalSyntheticLambda0(5);
        customDynamicColors$$ExternalSyntheticLambda03.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda04 = new CustomDynamicColors$$ExternalSyntheticLambda0(6);
        customDynamicColors$$ExternalSyntheticLambda04.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda05 = new CustomDynamicColors$$ExternalSyntheticLambda0(7);
        customDynamicColors$$ExternalSyntheticLambda05.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda06 = new CustomDynamicColors$$ExternalSyntheticLambda0(8);
        customDynamicColors$$ExternalSyntheticLambda06.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda07 = new CustomDynamicColors$$ExternalSyntheticLambda0(9);
        customDynamicColors$$ExternalSyntheticLambda07.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda08 = new CustomDynamicColors$$ExternalSyntheticLambda0(10);
        customDynamicColors$$ExternalSyntheticLambda08.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda09 = new CustomDynamicColors$$ExternalSyntheticLambda0(12);
        customDynamicColors$$ExternalSyntheticLambda09.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda010 = new CustomDynamicColors$$ExternalSyntheticLambda0(13);
        customDynamicColors$$ExternalSyntheticLambda010.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda011 = new CustomDynamicColors$$ExternalSyntheticLambda0(11);
        customDynamicColors$$ExternalSyntheticLambda011.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda012 = new CustomDynamicColors$$ExternalSyntheticLambda0(14);
        customDynamicColors$$ExternalSyntheticLambda012.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda013 = new CustomDynamicColors$$ExternalSyntheticLambda0(15);
        customDynamicColors$$ExternalSyntheticLambda013.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda014 = new CustomDynamicColors$$ExternalSyntheticLambda0(16);
        customDynamicColors$$ExternalSyntheticLambda014.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda015 = new CustomDynamicColors$$ExternalSyntheticLambda0(17);
        customDynamicColors$$ExternalSyntheticLambda015.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda016 = new CustomDynamicColors$$ExternalSyntheticLambda0(18);
        customDynamicColors$$ExternalSyntheticLambda016.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda017 = new CustomDynamicColors$$ExternalSyntheticLambda0(19);
        customDynamicColors$$ExternalSyntheticLambda017.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda018 = new CustomDynamicColors$$ExternalSyntheticLambda0(20);
        customDynamicColors$$ExternalSyntheticLambda018.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda019 = new CustomDynamicColors$$ExternalSyntheticLambda0(21);
        customDynamicColors$$ExternalSyntheticLambda019.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda020 = new CustomDynamicColors$$ExternalSyntheticLambda0(i3);
        customDynamicColors$$ExternalSyntheticLambda020.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda021 = new CustomDynamicColors$$ExternalSyntheticLambda0(3);
        customDynamicColors$$ExternalSyntheticLambda021.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda0 customDynamicColors$$ExternalSyntheticLambda022 = new CustomDynamicColors$$ExternalSyntheticLambda0(4);
        customDynamicColors$$ExternalSyntheticLambda022.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        List listAsList = Arrays.asList(customDynamicColors$$ExternalSyntheticLambda0, customDynamicColors$$ExternalSyntheticLambda02, customDynamicColors$$ExternalSyntheticLambda03, customDynamicColors$$ExternalSyntheticLambda04, customDynamicColors$$ExternalSyntheticLambda05, customDynamicColors$$ExternalSyntheticLambda06, customDynamicColors$$ExternalSyntheticLambda07, customDynamicColors$$ExternalSyntheticLambda08, customDynamicColors$$ExternalSyntheticLambda09, customDynamicColors$$ExternalSyntheticLambda010, customDynamicColors$$ExternalSyntheticLambda011, customDynamicColors$$ExternalSyntheticLambda012, customDynamicColors$$ExternalSyntheticLambda013, customDynamicColors$$ExternalSyntheticLambda014, customDynamicColors$$ExternalSyntheticLambda015, customDynamicColors$$ExternalSyntheticLambda016, customDynamicColors$$ExternalSyntheticLambda017, customDynamicColors$$ExternalSyntheticLambda018, customDynamicColors$$ExternalSyntheticLambda019, customDynamicColors$$ExternalSyntheticLambda020, customDynamicColors$$ExternalSyntheticLambda021, customDynamicColors$$ExternalSyntheticLambda022);
        VarHandle.storeStoreFence();
        assignColorsToOverlay(fabricatedOverlay, DynamicColors.generateSysUINames(listAsList), bool);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("mSystemColors=" + this.mCurrentColors);
        printWriter.println("mMainWallpaperColor=" + Integer.toHexString(this.mMainWallpaperColor));
        printWriter.println("mContrast=" + this.mContrast);
        printWriter.println("mAccentOverlay=" + this.mAccentOverlay);
        printWriter.println("mNeutralOverlay=" + this.mNeutralOverlay);
        printWriter.println("mDynamicOverlay=" + this.mDynamicOverlay);
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("mIsMonetEnabled="), this.mIsMonetEnabled, printWriter, "mColorScheme=");
        sbM.append(this.mColorScheme);
        printWriter.println(sbM.toString());
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("mNeedsOverlayCreation="), this.mNeedsOverlayCreation, printWriter, "mAcceptColorEvents="), this.mAcceptColorEvents, printWriter, "mDeferredThemeEvaluation="), this.mDeferredThemeEvaluation, printWriter, "mThemeStyle=");
        sbM2.append(this.mThemeStyle);
        printWriter.println(sbM2.toString());
    }

    public HardwareDefaultSetting getThemeSettingsDefaults() {
        String[] stringArray = this.mResources.getStringArray(R.array.wfcOperatorErrorNotificationMessages);
        HashMap map = new HashMap();
        for (String str : stringArray) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length == 3) {
                map.put(strArrSplit[0], new Pair(Integer.valueOf(ThemeStyle.valueOf(strArrSplit[1])), strArrSplit[2]));
            }
        }
        Pair pair = (Pair) map.get("*");
        if (pair == null) {
            Log.d("ThemeOverlayController", "Theming wildcard not found. Fallback to TONAL_SPOT|home_wallpaper");
            pair = new Pair(1, "home_wallpaper");
        }
        this.mSystemPropertiesHelper.getClass();
        String str2 = SystemProperties.get("ro.boot.hardware.color");
        Pair pair2 = (Pair) map.get(str2);
        if (pair2 == null) {
            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Sysprop `ro.boot.hardware.color` of value '", str2, "' not found in theming_defaults: ");
            sbM.append(Arrays.toString(stringArray));
            Log.d("ThemeOverlayController", sbM.toString());
        } else {
            pair = pair2;
        }
        Color colorValueOf = Color.valueOf(-14979341);
        boolean zEquals = ((String) pair.second).equals("home_wallpaper");
        if (zEquals) {
            WallpaperManager wallpaperManager = this.mWallpaperManager;
            ((UserTrackerImpl) this.mUserTracker).getUserId();
            WallpaperColors wallpaperColors = wallpaperManager.getWallpaperColors(1);
            if (wallpaperColors != null) {
                colorValueOf = wallpaperColors.getPrimaryColor();
            }
            Log.d("ThemeOverlayController", "Default seed color read from home wallpaper: " + Integer.toHexString(colorValueOf.toArgb()));
        } else {
            try {
                colorValueOf = Color.valueOf(Color.parseColor((String) pair.second));
                Log.d("ThemeOverlayController", "Default seed color read from resource: " + Integer.toHexString(colorValueOf.toArgb()));
            } catch (IllegalArgumentException e) {
                Log.e("ThemeOverlayController", "Error parsing color: " + ((String) pair.second), e);
            }
        }
        return new HardwareDefaultSetting(colorValueOf, ((Integer) pair.first).intValue(), zEquals ? "home_wallpaper" : "preset");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0111 A[Catch: JSONException -> 0x00a6, TryCatch #0 {JSONException -> 0x00a6, blocks: (B:35:0x00a0, B:39:0x00af, B:51:0x00d1, B:54:0x00da, B:56:0x00e0, B:57:0x00e4, B:58:0x00f0, B:60:0x00f6, B:63:0x0103, B:65:0x010b, B:72:0x012a, B:76:0x0133, B:67:0x0111, B:38:0x00a9), top: B:81:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleWallpaperColors(android.app.WallpaperColors r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.theme.ThemeOverlayController.handleWallpaperColors(android.app.WallpaperColors, int, int):void");
    }

    public boolean isNightMode() {
        return (this.mResources.getConfiguration().uiMode & 48) == 32;
    }

    public boolean isPrivateProfile(UserHandle userHandle) {
        return ((UserManager) this.mContext.createContextAsUser(userHandle, 0).getSystemService(UserManager.class)).isPrivateProfile();
    }

    public FabricatedOverlay newFabricatedOverlay(String str) {
        return new FabricatedOverlay.Builder("com.android.systemui", str, "android").build();
    }

    public final void reevaluateSystemTheme(boolean z) {
        FabricatedOverlay[] fabricatedOverlayArr;
        FabricatedOverlay fabricatedOverlay;
        FabricatedOverlay fabricatedOverlay2;
        FabricatedOverlay fabricatedOverlay3;
        SparseArray sparseArray = this.mCurrentColors;
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.mUserTracker;
        WallpaperColors wallpaperColors = (WallpaperColors) sparseArray.get(userTrackerImpl.getUserId());
        char c = 1;
        int seedColor = wallpaperColors == null ? 0 : ColorScheme.getSeedColor(wallpaperColors, true);
        if (this.mMainWallpaperColor != seedColor || z) {
            this.mMainWallpaperColor = seedColor;
            SecureSettings secureSettings = this.mSecureSettings;
            boolean z2 = this.mIsMonetEnabled;
            if (z2) {
                ArrayList arrayList = new ArrayList(Arrays.asList(3, 0, 1, 5, 4, 2, 7));
                int iValueOf = this.mThemeStyle;
                String stringForUser = ((SecureSettingsImpl) secureSettings).getStringForUser(userTrackerImpl.getUserId(), "theme_customization_overlay_packages");
                if (!TextUtils.isEmpty(stringForUser)) {
                    try {
                        iValueOf = ThemeStyle.valueOf(new JSONObject(stringForUser).getString("android.theme.customization.theme_style"));
                    } catch (IllegalArgumentException | JSONException e) {
                        Log.i("ThemeOverlayController", "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e);
                    }
                    if (!arrayList.contains(Integer.valueOf(iValueOf))) {
                        iValueOf = 1;
                    }
                }
                this.mThemeStyle = iValueOf;
                createOverlays(this.mMainWallpaperColor);
                this.mNeedsOverlayCreation = true;
            }
            int userId = userTrackerImpl.getUserId();
            String stringForUser2 = ((SecureSettingsImpl) secureSettings).getStringForUser(userId, "theme_customization_overlay_packages");
            ArrayMap arrayMap = new ArrayMap();
            if (!TextUtils.isEmpty(stringForUser2)) {
                try {
                    JSONObject jSONObject = new JSONObject(stringForUser2);
                    for (String str : ThemeOverlayApplier.THEME_CATEGORIES) {
                        if (jSONObject.has(str)) {
                            arrayMap.put(str, new OverlayIdentifier(jSONObject.getString(str)));
                        }
                    }
                } catch (JSONException e2) {
                    Log.i("ThemeOverlayController", "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e2);
                }
            }
            OverlayIdentifier overlayIdentifier = (OverlayIdentifier) arrayMap.get("android.theme.customization.system_palette");
            if (z2 && overlayIdentifier != null && overlayIdentifier.getPackageName() != null) {
                try {
                    String lowerCase = overlayIdentifier.getPackageName().toLowerCase();
                    if (!lowerCase.startsWith("#")) {
                        lowerCase = "#" + lowerCase;
                    }
                    createOverlays(Color.parseColor(lowerCase));
                    this.mNeedsOverlayCreation = true;
                    arrayMap.remove("android.theme.customization.system_palette");
                    arrayMap.remove("android.theme.customization.accent_color");
                    arrayMap.remove("android.theme.customization.dynamic_color");
                } catch (Exception e3) {
                    Log.w("ThemeOverlayController", "Invalid color definition: " + overlayIdentifier.getPackageName(), e3);
                }
            } else if (!z2 && overlayIdentifier != null) {
                try {
                    arrayMap.remove("android.theme.customization.system_palette");
                    arrayMap.remove("android.theme.customization.accent_color");
                    arrayMap.remove("android.theme.customization.dynamic_color");
                } catch (NumberFormatException unused) {
                }
            }
            boolean z3 = LineageSettings.Secure.getIntForUser(this.mContext.getContentResolver(), "berry_black_theme", 0, userId) == 1 && isNightMode();
            if (!arrayMap.containsKey("android.theme.customization.system_palette") && (fabricatedOverlay3 = this.mNeutralOverlay) != null && !z3) {
                arrayMap.put("android.theme.customization.system_palette", fabricatedOverlay3.getIdentifier());
            }
            if (!arrayMap.containsKey("android.theme.customization.accent_color") && (fabricatedOverlay2 = this.mAccentOverlay) != null) {
                arrayMap.put("android.theme.customization.accent_color", fabricatedOverlay2.getIdentifier());
            }
            if (!arrayMap.containsKey("android.theme.customization.dynamic_color") && (fabricatedOverlay = this.mDynamicOverlay) != null) {
                arrayMap.put("android.theme.customization.dynamic_color", fabricatedOverlay.getIdentifier());
            }
            HashSet hashSet = new HashSet();
            for (UserInfo userInfo : this.mUserManager.getEnabledProfiles(userId)) {
                if (userInfo.isProfile()) {
                    hashSet.add(userInfo.getUserHandle());
                }
            }
            ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = new ThemeOverlayController$$ExternalSyntheticLambda3(1);
            themeOverlayController$$ExternalSyntheticLambda3.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda3.f$1 = userId;
            VarHandle.storeStoreFence();
            if (this.mNeedsOverlayCreation) {
                this.mNeedsOverlayCreation = false;
                fabricatedOverlayArr = new FabricatedOverlay[z3 ? 2 : 3];
                fabricatedOverlayArr[0] = this.mAccentOverlay;
                if (!z3) {
                    fabricatedOverlayArr[1] = this.mNeutralOverlay;
                    c = 2;
                }
                fabricatedOverlayArr[c] = this.mDynamicOverlay;
            } else {
                fabricatedOverlayArr = null;
            }
            ThemeOverlayApplier themeOverlayApplier = this.mThemeManager;
            Executor executor = themeOverlayApplier.mBgExecutor;
            ThemeOverlayApplier$$ExternalSyntheticLambda0 themeOverlayApplier$$ExternalSyntheticLambda0 = new ThemeOverlayApplier$$ExternalSyntheticLambda0();
            themeOverlayApplier$$ExternalSyntheticLambda0.f$0 = themeOverlayApplier;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$1 = arrayMap;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$2 = fabricatedOverlayArr;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$3 = userId;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$4 = hashSet;
            themeOverlayApplier$$ExternalSyntheticLambda0.f$5 = themeOverlayController$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            executor.execute(themeOverlayApplier$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        WallpaperColors wallpaperColors;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.WALLPAPER_CHANGED");
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter, this.mMainExecutor, UserHandle.ALL);
        Handler handler = this.mBgHandler;
        final int i = 0;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.theme.ThemeOverlayController.5
            public final /* synthetic */ ThemeOverlayController this$0;

            {
                this.this$0 = this;
            }

            public final void onChange(boolean z, Collection collection, int i2, int i3) {
                switch (i) {
                    case 0:
                        if (((UserTrackerImpl) this.this$0.mUserTracker).getUserId() == i3) {
                            if (!((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isUserSetup(i3)) {
                                Log.i("ThemeOverlayController", "Theme application deferred when setting changed.");
                                this.this$0.mDeferredThemeEvaluation = true;
                            } else {
                                ThemeOverlayController themeOverlayController = this.this$0;
                                if (!themeOverlayController.mSkipSettingChange) {
                                    themeOverlayController.reevaluateSystemTheme(true);
                                } else {
                                    themeOverlayController.mSkipSettingChange = false;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if (((UserTrackerImpl) this.this$0.mUserTracker).getUserId() == i3) {
                            if (!((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isUserSetup(i3)) {
                                Log.i("ThemeOverlayController", "Theme application deferred when setting changed.");
                                this.this$0.mDeferredThemeEvaluation = true;
                            } else {
                                this.this$0.reevaluateSystemTheme(true);
                            }
                            break;
                        }
                        break;
                }
            }
        };
        SecureSettings secureSettings = this.mSecureSettings;
        secureSettings.registerContentObserverForUserSync("theme_customization_overlay_packages", false, contentObserver, -1);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.mUserTracker;
        int userId = userTrackerImpl.getUserId();
        ((UiModeManager) ((UserScopedServiceImpl) this.mUiModeManagerProvider).forUser(UserHandle.of(userId))).addContrastChangeListener(this.mMainExecutor, this.mContrastChangeListener);
        this.mContrast = r9.getContrast();
        final int i2 = 1;
        secureSettings.registerContentObserverForUserSync(Settings.NameValueTable.getUriFor(LineageSettings.Secure.CONTENT_URI, "berry_black_theme"), false, new ContentObserver(this, handler) { // from class: com.android.systemui.theme.ThemeOverlayController.5
            public final /* synthetic */ ThemeOverlayController this$0;

            {
                this.this$0 = this;
            }

            public final void onChange(boolean z, Collection collection, int i22, int i3) {
                switch (i2) {
                    case 0:
                        if (((UserTrackerImpl) this.this$0.mUserTracker).getUserId() == i3) {
                            if (!((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isUserSetup(i3)) {
                                Log.i("ThemeOverlayController", "Theme application deferred when setting changed.");
                                this.this$0.mDeferredThemeEvaluation = true;
                            } else {
                                ThemeOverlayController themeOverlayController = this.this$0;
                                if (!themeOverlayController.mSkipSettingChange) {
                                    themeOverlayController.reevaluateSystemTheme(true);
                                } else {
                                    themeOverlayController.mSkipSettingChange = false;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        if (((UserTrackerImpl) this.this$0.mUserTracker).getUserId() == i3) {
                            if (!((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isUserSetup(i3)) {
                                Log.i("ThemeOverlayController", "Theme application deferred when setting changed.");
                                this.this$0.mDeferredThemeEvaluation = true;
                            } else {
                                this.this$0.reevaluateSystemTheme(true);
                            }
                            break;
                        }
                        break;
                }
            }
        }, -1);
        if (this.mIsMonetEnabled) {
            userTrackerImpl.addCallback(this.mUserTrackerCallback, this.mMainExecutor);
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.mDeviceProvisionedController;
            deviceProvisionedControllerImpl.addCallback(this.mDeviceProvisionedListener);
            if (deviceProvisionedControllerImpl.isCurrentUserSetup()) {
                WallpaperManager wallpaperManager = this.mWallpaperManager;
                userTrackerImpl.getUserId();
                wallpaperColors = wallpaperManager.getWallpaperColors(1);
            } else {
                HardwareDefaultSetting themeSettingsDefaults = getThemeSettingsDefaults();
                this.mThemeStyle = themeSettingsDefaults.style;
                Color color = themeSettingsDefaults.seedColor;
                wallpaperColors = new WallpaperColors(color, color, color);
                try {
                    JSONObject jSONObject = new JSONObject((String) Objects.requireNonNullElse(((SecureSettingsImpl) secureSettings).getStringForUser(userId, "theme_customization_overlay_packages"), "{}"));
                    String str = String.format("%06X", Integer.valueOf(themeSettingsDefaults.seedColor.toArgb() & 16777215));
                    if (themeSettingsDefaults.colorSource.equals("preset")) {
                        jSONObject.put("android.theme.customization.system_palette", str);
                        jSONObject.put("android.theme.customization.accent_color", str);
                    }
                    jSONObject.put("android.theme.customization.color_source", themeSettingsDefaults.colorSource);
                    jSONObject.put("android.theme.customization.theme_style", ThemeStyle.toString(this.mThemeStyle));
                    ((SecureSettingsImpl) secureSettings).putStringForUser(-2, "theme_customization_overlay_packages", jSONObject.toString());
                    Log.d("ThemeOverlayController", "Hardware Color Defaults loaded: " + jSONObject.toString());
                } catch (JSONException e) {
                    Log.d("ThemeOverlayController", "Failed to store hardware color defaults in THEME_CUSTOMIZATION_OVERLAY_PACKAGES.", e);
                }
            }
            ThemeOverlayController$$ExternalSyntheticLambda2 themeOverlayController$$ExternalSyntheticLambda2 = new ThemeOverlayController$$ExternalSyntheticLambda2();
            themeOverlayController$$ExternalSyntheticLambda2.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda2.f$1 = wallpaperColors;
            VarHandle.storeStoreFence();
            if (deviceProvisionedControllerImpl.isCurrentUserSetup()) {
                this.mBgExecutor.execute(themeOverlayController$$ExternalSyntheticLambda2);
            } else {
                this.mMainExecutor.execute(themeOverlayController$$ExternalSyntheticLambda2);
            }
            this.mWallpaperManager.addOnColorsChangedListener(this.mOnColorsChangedListener, null, -1);
            ThemeOverlayController$$ExternalSyntheticLambda3 themeOverlayController$$ExternalSyntheticLambda3 = new ThemeOverlayController$$ExternalSyntheticLambda3(0);
            themeOverlayController$$ExternalSyntheticLambda3.f$0 = this;
            themeOverlayController$$ExternalSyntheticLambda3.f$1 = userId;
            VarHandle.storeStoreFence();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.val$whenAsleepHandler = themeOverlayController$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            this.mWakefulnessLifecycle.mObservers.add(anonymousClass7);
        }
    }
}
