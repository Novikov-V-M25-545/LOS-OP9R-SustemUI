package com.android.systemui.statusbar.lockscreen;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.smartspace.SmartspaceConfig;
import android.app.smartspace.SmartspaceManager;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTargetEvent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.Utils;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.BcSmartspaceConfigPlugin;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shared.regionsampling.RegionSampler;
import com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController implements Dumpable {
    public final ActivityStarter activityStarter;
    public final Executor bgExecutor;
    public final Handler bgHandler;
    public final KeyguardBypassController bypassController;
    public final LockscreenSmartspaceController$bypassStateChangedListener$1 bypassStateChangedListener;
    public final LockscreenSmartspaceController$configChangeListener$1 configChangeListener;
    public final BcSmartspaceConfigPlugin configPlugin;
    public final ConfigurationController configurationController;
    public final ContentResolver contentResolver;
    public final Context context;
    public final BcSmartspaceDataPlugin datePlugin;
    public final DeviceProvisionedController deviceProvisionedController;
    public final LockscreenSmartspaceController$deviceProvisionedListener$1 deviceProvisionedListener;
    public final ExecutionImpl execution;
    public final FalsingManager falsingManager;
    public final boolean isDateWeatherDecoupled;
    public final boolean isEnabled;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public UserHandle managedUserHandle;
    public final BcSmartspaceDataPlugin plugin;
    public final Deque recentSmartspaceData;
    public final LockscreenSmartspaceController$$ExternalSyntheticLambda0 refreshInvoker;
    public final Map regionSamplers;
    public final boolean regionSamplingEnabled;
    public final SecureSettings secureSettings;
    public SmartspaceSession session;
    public final LockscreenSmartspaceController$sessionListener$1 sessionListener;
    public final LockscreenSmartspaceController$settingsObserver$1 settingsObserver;
    public boolean showNotifications;
    public boolean showSensitiveContentForCurrentUser;
    public boolean showSensitiveContentForManagedUser;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass39 smartspaceViewModelFactory;
    public final Set smartspaceViews;
    public final LockscreenSmartspaceController$stateChangeListener$1 stateChangeListener;
    public final StatusBarStateController statusBarStateController;
    public final LockscreenSmartspaceController$statusBarStateListener$1 statusBarStateListener;
    public boolean suppressDisconnects;
    public final SystemClock systemClock;
    public final Executor uiExecutor;
    public SmartspaceManager userSmartspaceManager;
    public final UserTracker userTracker;
    public final LockscreenSmartspaceController$userTrackerCallback$1 userTrackerCallback;
    public final BcSmartspaceDataPlugin weatherPlugin;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SmartspaceTimeChangedDelegate implements BcSmartspaceDataPlugin.TimeChangedDelegate {
        public KeyguardUpdateMonitor keyguardUpdateMonitor;
        public KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback;

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.TimeChangedDelegate
        public final void register(Runnable runnable) {
            if (this.keyguardUpdateMonitorCallback != null) {
                unregister();
            }
            LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 = new LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1();
            lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1.$callback = runnable;
            VarHandle.storeStoreFence();
            this.keyguardUpdateMonitorCallback = lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1;
            this.keyguardUpdateMonitor.registerCallback(lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1);
            runnable.run();
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.TimeChangedDelegate
        public final void unregister() {
            this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
            this.keyguardUpdateMonitorCallback = null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$buildView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements BcSmartspaceDataPlugin.IntentStarter, BcSmartspaceDataPlugin.SmartspaceEventDispatcher {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenSmartspaceController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceEventDispatcher
        public void notifySmartspaceEvent(SmartspaceTargetEvent smartspaceTargetEvent) {
            switch (this.$r8$classId) {
                case 1:
                    LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController, smartspaceTargetEvent);
                    break;
                case 2:
                    LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController2, smartspaceTargetEvent);
                    break;
                default:
                    LockscreenSmartspaceController lockscreenSmartspaceController3 = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController3, smartspaceTargetEvent);
                    break;
            }
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.IntentStarter
        public void startIntent(View view, Intent intent, boolean z) {
            LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
            if (z) {
                lockscreenSmartspaceController.activityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) null, true);
            } else {
                lockscreenSmartspaceController.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
            }
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.IntentStarter
        public void startPendingIntent(View view, PendingIntent pendingIntent, boolean z) throws PendingIntent.CanceledException {
            if (z) {
                pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
            } else {
                this.this$0.activityStarter.postStartActivityDismissingKeyguard(pendingIntent);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$settingsObserver$1] */
    public LockscreenSmartspaceController(Context context, FeatureFlags featureFlags, ActivityStarter activityStarter, FalsingManager falsingManager, SystemClock systemClock, SecureSettings secureSettings, UserTracker userTracker, ContentResolver contentResolver, ConfigurationController configurationController, StatusBarStateController statusBarStateController, DeviceProvisionedController deviceProvisionedController, KeyguardBypassController keyguardBypassController, KeyguardUpdateMonitor keyguardUpdateMonitor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass39 anonymousClass39, DumpManager dumpManager, ExecutionImpl executionImpl, Executor executor, Executor executor2, final Handler handler, Handler handler2, Optional optional, Optional optional2, Optional optional3, Optional optional4) {
        this.context = context;
        this.activityStarter = activityStarter;
        this.falsingManager = falsingManager;
        this.systemClock = systemClock;
        this.secureSettings = secureSettings;
        this.userTracker = userTracker;
        this.contentResolver = contentResolver;
        this.configurationController = configurationController;
        this.statusBarStateController = statusBarStateController;
        this.deviceProvisionedController = deviceProvisionedController;
        this.bypassController = keyguardBypassController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.smartspaceViewModelFactory = anonymousClass39;
        this.execution = executionImpl;
        this.uiExecutor = executor;
        this.bgExecutor = executor2;
        this.bgHandler = handler2;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = (BcSmartspaceDataPlugin) optional.orElse(null);
        this.datePlugin = bcSmartspaceDataPlugin;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = (BcSmartspaceDataPlugin) optional2.orElse(null);
        this.weatherPlugin = bcSmartspaceDataPlugin2;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = (BcSmartspaceDataPlugin) optional3.orElse(null);
        this.plugin = bcSmartspaceDataPlugin3;
        this.configPlugin = (BcSmartspaceConfigPlugin) optional4.orElse(null);
        this.recentSmartspaceData = new LinkedList();
        this.smartspaceViews = new LinkedHashSet();
        this.regionSamplers = new LinkedHashMap();
        this.regionSamplingEnabled = ((FeatureFlagsClassicDebug) featureFlags).isEnabledInternal(Flags.REGION_SAMPLING);
        boolean z = false;
        LockscreenSmartspaceController$$ExternalSyntheticLambda0 lockscreenSmartspaceController$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$$ExternalSyntheticLambda0(0);
        lockscreenSmartspaceController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.refreshInvoker = lockscreenSmartspaceController$$ExternalSyntheticLambda0;
        LockscreenSmartspaceController$stateChangeListener$1 lockscreenSmartspaceController$stateChangeListener$1 = new LockscreenSmartspaceController$stateChangeListener$1();
        lockscreenSmartspaceController$stateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateChangeListener = lockscreenSmartspaceController$stateChangeListener$1;
        LockscreenSmartspaceController$sessionListener$1 lockscreenSmartspaceController$sessionListener$1 = new LockscreenSmartspaceController$sessionListener$1();
        lockscreenSmartspaceController$sessionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sessionListener = lockscreenSmartspaceController$sessionListener$1;
        LockscreenSmartspaceController$userTrackerCallback$1 lockscreenSmartspaceController$userTrackerCallback$1 = new LockscreenSmartspaceController$userTrackerCallback$1();
        lockscreenSmartspaceController$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = lockscreenSmartspaceController$userTrackerCallback$1;
        this.settingsObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z2, Uri uri) {
                this.this$0.execution.assertIsMainThread();
                this.this$0.reloadSmartspace();
            }
        };
        LockscreenSmartspaceController$configChangeListener$1 lockscreenSmartspaceController$configChangeListener$1 = new LockscreenSmartspaceController$configChangeListener$1();
        lockscreenSmartspaceController$configChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeListener = lockscreenSmartspaceController$configChangeListener$1;
        LockscreenSmartspaceController$statusBarStateListener$1 lockscreenSmartspaceController$statusBarStateListener$1 = new LockscreenSmartspaceController$statusBarStateListener$1();
        lockscreenSmartspaceController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = lockscreenSmartspaceController$statusBarStateListener$1;
        LockscreenSmartspaceController$deviceProvisionedListener$1 lockscreenSmartspaceController$deviceProvisionedListener$1 = new LockscreenSmartspaceController$deviceProvisionedListener$1();
        lockscreenSmartspaceController$deviceProvisionedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceProvisionedListener = lockscreenSmartspaceController$deviceProvisionedListener$1;
        LockscreenSmartspaceController$bypassStateChangedListener$1 lockscreenSmartspaceController$bypassStateChangedListener$1 = new LockscreenSmartspaceController$bypassStateChangedListener$1();
        lockscreenSmartspaceController$bypassStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bypassStateChangedListener = lockscreenSmartspaceController$bypassStateChangedListener$1;
        ((DeviceProvisionedControllerImpl) deviceProvisionedController).addCallback(lockscreenSmartspaceController$deviceProvisionedListener$1);
        dumpManager.registerDumpable(this);
        this.isEnabled = bcSmartspaceDataPlugin3 != null;
        if (bcSmartspaceDataPlugin != null && bcSmartspaceDataPlugin2 != null) {
            z = true;
        }
        this.isDateWeatherDecoupled = z;
    }

    public static final void access$notifySmartspaceEvent(LockscreenSmartspaceController lockscreenSmartspaceController, SmartspaceTargetEvent smartspaceTargetEvent) {
        Log.d("LockscreenSmartspaceController", "notifySmartspaceEvent: " + smartspaceTargetEvent);
        SmartspaceSession smartspaceSession = lockscreenSmartspaceController.session;
        if (smartspaceSession != null) {
            smartspaceSession.notifySmartspaceEvent(smartspaceTargetEvent);
        }
    }

    public static final void access$updateTextColorFromWallpaper(LockscreenSmartspaceController lockscreenSmartspaceController) {
        if (lockscreenSmartspaceController.regionSamplingEnabled && !lockscreenSmartspaceController.regionSamplers.isEmpty()) {
            lockscreenSmartspaceController.updateTextColorFromRegionSampler();
            return;
        }
        int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, lockscreenSmartspaceController.context);
        Iterator it = lockscreenSmartspaceController.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setPrimaryTextColor(colorAttrDefaultColor);
        }
    }

    public final View buildAndConnectDateView(Context context, boolean z) {
        this.execution.assertIsMainThread();
        if (!this.isEnabled) {
            throw new RuntimeException("Cannot build view when not enabled");
        }
        if (!this.isDateWeatherDecoupled) {
            throw new RuntimeException("Cannot build date view when not decoupled");
        }
        View viewBuildView = buildView("date_view", context, this.datePlugin, null, z);
        connectSession();
        return viewBuildView;
    }

    public final View buildAndConnectView(Context context) {
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin;
        this.execution.assertIsMainThread();
        if (!this.isEnabled) {
            throw new RuntimeException("Cannot build view when not enabled");
        }
        BcSmartspaceConfigPlugin bcSmartspaceConfigPlugin = this.configPlugin;
        if (bcSmartspaceConfigPlugin != null && (bcSmartspaceDataPlugin = this.plugin) != null) {
            bcSmartspaceDataPlugin.registerConfigProvider(bcSmartspaceConfigPlugin);
        }
        View viewBuildView = buildView("general_view", context, this.plugin, this.configPlugin, false);
        connectSession();
        return viewBuildView;
    }

    public final View buildAndConnectWeatherView(Context context, boolean z) {
        this.execution.assertIsMainThread();
        if (!this.isEnabled) {
            throw new RuntimeException("Cannot build view when not enabled");
        }
        if (!this.isDateWeatherDecoupled) {
            throw new RuntimeException("Cannot build weather view when not decoupled");
        }
        View viewBuildView = buildView("weather_view", context, this.weatherPlugin, null, z);
        connectSession();
        return viewBuildView;
    }

    public final View buildView(String str, Context context, BcSmartspaceDataPlugin bcSmartspaceDataPlugin, BcSmartspaceConfigPlugin bcSmartspaceConfigPlugin, boolean z) {
        if (bcSmartspaceDataPlugin == null) {
            return null;
        }
        if (context == null) {
            context = this.context;
        }
        BcSmartspaceDataPlugin.SmartspaceView largeClockView = z ? bcSmartspaceDataPlugin.getLargeClockView(context) : bcSmartspaceDataPlugin.getView(context);
        if (bcSmartspaceConfigPlugin != null) {
            largeClockView.registerConfigProvider(bcSmartspaceConfigPlugin);
        }
        largeClockView.setBgHandler(this.bgHandler);
        largeClockView.setUiSurface(BcSmartspaceDataPlugin.UI_SURFACE_LOCK_SCREEN_AOD);
        SmartspaceTimeChangedDelegate smartspaceTimeChangedDelegate = new SmartspaceTimeChangedDelegate();
        smartspaceTimeChangedDelegate.keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        VarHandle.storeStoreFence();
        largeClockView.setTimeChangedDelegate(smartspaceTimeChangedDelegate);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        bcSmartspaceDataPlugin.setIntentStarter(anonymousClass2);
        largeClockView.registerDataProvider(bcSmartspaceDataPlugin);
        largeClockView.setFalsingManager(this.falsingManager);
        largeClockView.setKeyguardBypassEnabled(this.bypassController.getBypassEnabled());
        View view = (View) largeClockView;
        view.setTag(R.id.tag_smartspace_view, new Object());
        view.addOnAttachStateChangeListener(this.stateChangeListener);
        SmartspaceViewBinder.bind(largeClockView, this.refreshInvoker, this.smartspaceViewModelFactory.create(str));
        return view;
    }

    public final void connectSession() {
        KeyguardBypassController keyguardBypassController = this.bypassController;
        UserTracker userTracker = this.userTracker;
        if (this.userSmartspaceManager == null) {
            this.userSmartspaceManager = (SmartspaceManager) ((UserTrackerImpl) userTracker).getUserContext().getSystemService(SmartspaceManager.class);
        }
        if (this.userSmartspaceManager == null) {
            return;
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.weatherPlugin;
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = this.datePlugin;
        if ((bcSmartspaceDataPlugin3 == null && bcSmartspaceDataPlugin2 == null && bcSmartspaceDataPlugin == null) || this.session != null || this.smartspaceViews.isEmpty()) {
            return;
        }
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.deviceProvisionedController;
        if (deviceProvisionedControllerImpl.deviceProvisioned.get() && deviceProvisionedControllerImpl.isCurrentUserSetup()) {
            SmartspaceManager smartspaceManager = this.userSmartspaceManager;
            SmartspaceSession smartspaceSessionCreateSmartspaceSession = smartspaceManager != null ? smartspaceManager.createSmartspaceSession(new SmartspaceConfig.Builder(((UserTrackerImpl) userTracker).getUserContext(), BcSmartspaceDataPlugin.UI_SURFACE_LOCK_SCREEN_AOD).build()) : null;
            Log.d("LockscreenSmartspaceController", "Starting smartspace session for lockscreen");
            if (smartspaceSessionCreateSmartspaceSession != null) {
                smartspaceSessionCreateSmartspaceSession.addOnTargetsAvailableListener(this.uiExecutor, this.sessionListener);
            }
            this.session = smartspaceSessionCreateSmartspaceSession;
            deviceProvisionedControllerImpl.removeCallback(this.deviceProvisionedListener);
            ((UserTrackerImpl) userTracker).addCallback(this.userTrackerCallback, this.uiExecutor);
            ContentResolver contentResolver = this.contentResolver;
            SecureSettingsImpl secureSettingsImpl = (SecureSettingsImpl) this.secureSettings;
            secureSettingsImpl.getClass();
            Uri uriFor = Settings.Secure.getUriFor("lock_screen_allow_private_notifications");
            int i = 1;
            LockscreenSmartspaceController$settingsObserver$1 lockscreenSmartspaceController$settingsObserver$1 = this.settingsObserver;
            contentResolver.registerContentObserver(uriFor, true, lockscreenSmartspaceController$settingsObserver$1, -1);
            ContentResolver contentResolver2 = this.contentResolver;
            secureSettingsImpl.getClass();
            contentResolver2.registerContentObserver(Settings.Secure.getUriFor("lock_screen_show_notifications"), true, lockscreenSmartspaceController$settingsObserver$1, -1);
            this.configurationController.addCallback(this.configChangeListener);
            this.statusBarStateController.addCallback(this.statusBarStateListener);
            keyguardBypassController.registerOnBypassStateChangedListener(this.bypassStateChangedListener);
            if (bcSmartspaceDataPlugin3 != null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                bcSmartspaceDataPlugin3.setEventDispatcher(anonymousClass2);
            }
            if (bcSmartspaceDataPlugin2 != null) {
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(2);
                anonymousClass22.this$0 = this;
                VarHandle.storeStoreFence();
                bcSmartspaceDataPlugin2.setEventDispatcher(anonymousClass22);
            }
            if (bcSmartspaceDataPlugin != null) {
                AnonymousClass2 anonymousClass23 = new AnonymousClass2(3);
                anonymousClass23.this$0 = this;
                VarHandle.storeStoreFence();
                bcSmartspaceDataPlugin.setEventDispatcher(anonymousClass23);
            }
            boolean bypassEnabled = keyguardBypassController.getBypassEnabled();
            Iterator it = this.smartspaceViews.iterator();
            while (it.hasNext()) {
                ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setKeyguardBypassEnabled(bypassEnabled);
            }
            reloadSmartspace();
        }
    }

    public final void disconnect() {
        if (this.smartspaceViews.isEmpty() && !this.suppressDisconnects) {
            this.execution.assertIsMainThread();
            SmartspaceSession smartspaceSession = this.session;
            if (smartspaceSession == null) {
                return;
            }
            smartspaceSession.removeOnTargetsAvailableListener(this.sessionListener);
            smartspaceSession.close();
            ((UserTrackerImpl) this.userTracker).removeCallback(this.userTrackerCallback);
            this.contentResolver.unregisterContentObserver(this.settingsObserver);
            this.configurationController.removeCallback(this.configChangeListener);
            this.statusBarStateController.removeCallback(this.statusBarStateListener);
            this.bypassController.unregisterOnBypassStateChangedListener(this.bypassStateChangedListener);
            this.session = null;
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.datePlugin;
            if (bcSmartspaceDataPlugin != null) {
                bcSmartspaceDataPlugin.setEventDispatcher(null);
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.weatherPlugin;
            if (bcSmartspaceDataPlugin2 != null) {
                bcSmartspaceDataPlugin2.setEventDispatcher(null);
            }
            if (bcSmartspaceDataPlugin2 != null) {
                bcSmartspaceDataPlugin2.onTargetsAvailable(EmptyList.INSTANCE);
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = this.plugin;
            if (bcSmartspaceDataPlugin3 != null) {
                bcSmartspaceDataPlugin3.setEventDispatcher(null);
            }
            if (bcSmartspaceDataPlugin3 != null) {
                bcSmartspaceDataPlugin3.onTargetsAvailable(EmptyList.INSTANCE);
            }
            Log.d("LockscreenSmartspaceController", "Ended smartspace session for lockscreen");
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Collection collectionValues = this.regionSamplers.values();
        printWriterAsIndenting.append("Region Samplers").append((CharSequence) ": ").println(collectionValues.size());
        printWriterAsIndenting.increaseIndent();
        try {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((RegionSampler) it.next()).dump(printWriterAsIndenting);
            }
            printWriterAsIndenting.decreaseIndent();
            printWriter.println("Recent BC Smartspace Targets (most recent first)");
            synchronized (this.recentSmartspaceData) {
                if (((LinkedList) this.recentSmartspaceData).size() == 0) {
                    printWriter.println("   No data\n");
                    return;
                }
                Iterator itDescendingIterator = ((LinkedList) this.recentSmartspaceData).descendingIterator();
                LockscreenSmartspaceController$dump$2$1 lockscreenSmartspaceController$dump$2$1 = new LockscreenSmartspaceController$dump$2$1();
                lockscreenSmartspaceController$dump$2$1.$pw = printWriter;
                VarHandle.storeStoreFence();
                itDescendingIterator.forEachRemaining(lockscreenSmartspaceController$dump$2$1);
            }
        } catch (Throwable th) {
            printWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final void reloadSmartspace() {
        UserHandle userHandle;
        UserTracker userTracker = this.userTracker;
        int userId = ((UserTrackerImpl) userTracker).getUserId();
        SecureSettings secureSettings = this.secureSettings;
        this.showNotifications = secureSettings.getIntForUser(0, "lock_screen_show_notifications", userId) == 1;
        this.showSensitiveContentForCurrentUser = secureSettings.getIntForUser(0, "lock_screen_allow_private_notifications", ((UserTrackerImpl) userTracker).getUserId()) == 1;
        Iterator it = ((UserTrackerImpl) userTracker).getUserProfiles().iterator();
        while (true) {
            if (!it.hasNext()) {
                userHandle = null;
                break;
            }
            UserInfo userInfo = (UserInfo) it.next();
            if (userInfo.isManagedProfile()) {
                userHandle = userInfo.getUserHandle();
                break;
            }
        }
        this.managedUserHandle = userHandle;
        Integer numValueOf = userHandle != null ? Integer.valueOf(userHandle.getIdentifier()) : null;
        if (numValueOf != null) {
            this.showSensitiveContentForManagedUser = secureSettings.getIntForUser(0, "lock_screen_allow_private_notifications", numValueOf.intValue()) == 1;
        }
        SmartspaceSession smartspaceSession = this.session;
        if (smartspaceSession != null) {
            smartspaceSession.requestSmartspaceUpdate();
        }
    }

    public final void updateTextColorFromRegionSampler() {
        for (Map.Entry entry : this.regionSamplers.entrySet()) {
            BcSmartspaceDataPlugin.SmartspaceView smartspaceView = (BcSmartspaceDataPlugin.SmartspaceView) entry.getKey();
            RegionSampler regionSampler = (RegionSampler) entry.getValue();
            smartspaceView.setPrimaryTextColor(regionSampler.regionDarkness.isDark() ? regionSampler.lightForegroundColor : regionSampler.darkForegroundColor);
        }
    }

    public static /* synthetic */ void getSmartspaceViews$annotations() {
    }
}
