package com.android.systemui.battery;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.settingslib.graph.ThemedBatteryDrawable;
import com.android.settingslib.graph.ThemedBatteryDrawable$$ExternalSyntheticLambda0;
import com.android.systemui.battery.unified.BatteryDrawableState;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryMeterViewController extends ViewController {
    public final BatteryController mBatteryController;
    public final AnonymousClass3 mBatteryStateChangeCallback;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public final ContentResolver mContentResolver;
    public final FeatureFlags mFeatureFlags;
    public boolean mIsSubscribedForTunerUpdates;
    public final StatusBarLocation mLocation;
    public final Handler mMainHandler;
    public final SettingObserver mSettingObserver;
    public final String mSlotBattery;
    public final AnonymousClass2 mTunable;
    public final TunerService mTunerService;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.battery.BatteryMeterViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            BatteryMeterView batteryMeterView = (BatteryMeterView) this.this$0.mView;
            Resources resources = batteryMeterView.getContext().getResources();
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.status_bar_icon_scale_factor, typedValue, true);
            float f = typedValue.getFloat();
            batteryMeterView.mBatteryIconView.setLayoutParams(new LinearLayout.LayoutParams(Math.round(resources.getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_width) * f), Math.round(resources.getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_height) * f)));
            batteryMeterView.mBatteryIconView.invalidateDrawable(batteryMeterView.mUnifiedBattery);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.battery.BatteryMeterViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TunerService.Tunable {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.tuner.TunerService.Tunable
        public final void onTuningChanged(String str, String str2) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            if ("icon_blacklist".equals(str)) {
                ((BatteryMeterView) batteryMeterViewController.mView).setVisibility(StatusBarIconController.getIconHideList(batteryMeterViewController.mView.getContext(), str2).contains(batteryMeterViewController.mSlotBattery) ? 8 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.battery.BatteryMeterViewController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback, com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            String str;
            printWriter.print(toString());
            StringBuilder sb = new StringBuilder(" location=");
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            sb.append(batteryMeterViewController.mLocation);
            printWriter.println(sb.toString());
            BatteryMeterView batteryMeterView = (BatteryMeterView) batteryMeterViewController.mView;
            AccessorizedBatteryDrawable accessorizedBatteryDrawable = batteryMeterView.mDrawable;
            if (accessorizedBatteryDrawable == null) {
                str = null;
            } else {
                ((ThemedBatteryDrawable) accessorizedBatteryDrawable.getDrawable()).getClass();
                str = "false";
            }
            String str2 = batteryMeterView.mDrawable == null ? null : "false";
            String strM = batteryMeterView.mDrawable == null ? null : AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(new StringBuilder(), ((ThemedBatteryDrawable) batteryMeterView.mDrawable.getDrawable()).charging, "");
            TextView textView = batteryMeterView.mBatteryPercentView;
            CharSequence text = textView != null ? textView.getText() : null;
            printWriter.println("  BatteryMeterView:");
            printWriter.println("    mDrawable.getPowerSave: " + str);
            printWriter.println("    mDrawable.getDisplayShield: " + str2);
            printWriter.println("    mDrawable.getCharging: " + strM);
            printWriter.println("    mBatteryPercentView.getText(): " + ((Object) text));
            printWriter.println("    mTextColor: #" + Integer.toHexString(0));
            StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mBatteryStateUnknown: "), batteryMeterView.mBatteryStateUnknown, printWriter, "    mIsIncompatibleCharging: "), batteryMeterView.mIsIncompatibleCharging, printWriter, "    mPluggedIn: "), batteryMeterView.mPluggedIn, printWriter, "    mLevel: "), batteryMeterView.mLevel, printWriter, "    mMode: "), batteryMeterView.mShowPercentMode, printWriter, "    mUnifiedBatteryState: ");
            sbM.append(batteryMeterView.mUnifiedBatteryState);
            printWriter.println(sbM.toString());
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
            int i2;
            BatteryMeterView batteryMeterView = (BatteryMeterView) this.this$0.mView;
            boolean zIsCharging = batteryMeterView.isCharging();
            batteryMeterView.mPluggedIn = z;
            batteryMeterView.mLevel = i;
            boolean zIsCharging2 = batteryMeterView.isCharging();
            ThemedBatteryDrawable themedBatteryDrawable = (ThemedBatteryDrawable) batteryMeterView.mDrawable.getDrawable();
            themedBatteryDrawable.charging = zIsCharging2;
            final ThemedBatteryDrawable$$ExternalSyntheticLambda0 themedBatteryDrawable$$ExternalSyntheticLambda0 = themedBatteryDrawable.invalidateRunnable;
            themedBatteryDrawable.unscheduleSelf(new Runnable() { // from class: com.android.settingslib.graph.ThemedBatteryDrawable$sam$java_lang_Runnable$0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    themedBatteryDrawable$$ExternalSyntheticLambda0.invoke();
                }
            });
            final ThemedBatteryDrawable$$ExternalSyntheticLambda0 themedBatteryDrawable$$ExternalSyntheticLambda02 = themedBatteryDrawable.invalidateRunnable;
            themedBatteryDrawable.scheduleSelf(new Runnable() { // from class: com.android.settingslib.graph.ThemedBatteryDrawable$sam$java_lang_Runnable$0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    themedBatteryDrawable$$ExternalSyntheticLambda02.invoke();
                }
            }, 0L);
            ThemedBatteryDrawable themedBatteryDrawable2 = (ThemedBatteryDrawable) batteryMeterView.mDrawable.getDrawable();
            themedBatteryDrawable2.getClass();
            themedBatteryDrawable2.invertFillIcon = i >= 67 ? true : i <= 33 ? false : themedBatteryDrawable2.invertFillIcon;
            themedBatteryDrawable2.batteryLevel = i;
            if (!themedBatteryDrawable2.charging) {
                int i3 = 0;
                i2 = 0;
                while (true) {
                    int[] iArr = themedBatteryDrawable2.colorLevels;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    int i4 = iArr[i3];
                    int i5 = iArr[i3 + 1];
                    if (i <= i4) {
                        i2 = i3 == iArr.length + (-2) ? themedBatteryDrawable2.fillColor : i5;
                    } else {
                        i3 += 2;
                        i2 = i5;
                    }
                }
            } else {
                i2 = themedBatteryDrawable2.fillColor;
            }
            themedBatteryDrawable2.levelColor = i2;
            themedBatteryDrawable2.invalidateSelf();
            batteryMeterView.updatePercentText();
            Drawable batteryAttribution = batteryMeterView.mUnifiedBatteryState.attribution;
            if (zIsCharging2 != zIsCharging) {
                batteryAttribution = batteryMeterView.getBatteryAttribution(zIsCharging2);
            }
            batteryMeterView.setBatteryDrawableState(new BatteryDrawableState(i, batteryMeterView.mUnifiedBatteryState.showPercent, batteryMeterView.getCurrentColorProfile(), batteryAttribution));
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onBatteryUnknownStateChanged(boolean z) {
            ((BatteryMeterView) this.this$0.mView).onBatteryUnknownStateChanged(z);
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onIsBatteryDefenderChanged(boolean z) {
            BatteryMeterView batteryMeterView = (BatteryMeterView) this.this$0.mView;
            boolean z2 = batteryMeterView.mIsBatteryDefender != z;
            batteryMeterView.mIsBatteryDefender = z;
            if (z2) {
                batteryMeterView.updateContentDescription();
                BatteryDrawableState batteryDrawableState = batteryMeterView.mUnifiedBatteryState;
                batteryMeterView.setBatteryDrawableState(new BatteryDrawableState(batteryDrawableState.level, batteryDrawableState.showPercent, batteryMeterView.getCurrentColorProfile(), batteryMeterView.getBatteryAttribution(batteryMeterView.isCharging())));
            }
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onIsIncompatibleChargingChanged(boolean z) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            if (((FeatureFlagsClassicDebug) batteryMeterViewController.mFeatureFlags).isEnabledInternal(Flags.INCOMPATIBLE_CHARGING_BATTERY_ICON)) {
                BatteryMeterView batteryMeterView = (BatteryMeterView) batteryMeterViewController.mView;
                boolean z2 = batteryMeterView.mIsIncompatibleCharging != z;
                batteryMeterView.mIsIncompatibleCharging = z;
                if (z2) {
                    BatteryDrawableState batteryDrawableState = batteryMeterView.mUnifiedBatteryState;
                    batteryMeterView.setBatteryDrawableState(new BatteryDrawableState(batteryDrawableState.level, batteryDrawableState.showPercent, batteryMeterView.getCurrentColorProfile(), batteryMeterView.getBatteryAttribution(batteryMeterView.isCharging())));
                    batteryMeterView.updateContentDescription();
                }
            }
        }

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            BatteryMeterView batteryMeterView = (BatteryMeterView) this.this$0.mView;
            if (z == batteryMeterView.mPowerSaveEnabled) {
                return;
            }
            batteryMeterView.mPowerSaveEnabled = z;
            BatteryDrawableState batteryDrawableState = batteryMeterView.mUnifiedBatteryState;
            batteryMeterView.setBatteryDrawableState(new BatteryDrawableState(batteryDrawableState.level, batteryDrawableState.showPercent, batteryMeterView.getCurrentColorProfile(), batteryMeterView.getBatteryAttribution(batteryMeterView.isCharging())));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.battery.BatteryMeterViewController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements UserTracker.Callback {
        public /* synthetic */ BatteryMeterViewController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            BatteryMeterViewController batteryMeterViewController = this.this$0;
            ContentResolver contentResolver = batteryMeterViewController.mContentResolver;
            SettingObserver settingObserver = batteryMeterViewController.mSettingObserver;
            contentResolver.unregisterContentObserver(settingObserver);
            batteryMeterViewController.mContentResolver.registerContentObserver(Settings.System.getUriFor("status_bar_show_battery_percent"), false, settingObserver, i);
            ((BatteryMeterView) batteryMeterViewController.mView).updateShowPercent();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public final BatteryController mBatteryController;
        public final ConfigurationController mConfigurationController;
        public final ContentResolver mContentResolver;
        public final FeatureFlags mFeatureFlags;
        public final Handler mMainHandler;
        public final TunerService mTunerService;
        public final UserTracker mUserTracker;

        public Factory(UserTracker userTracker, ConfigurationController configurationController, TunerService tunerService, Handler handler, ContentResolver contentResolver, FeatureFlags featureFlags, BatteryController batteryController) {
            this.mUserTracker = userTracker;
            this.mConfigurationController = configurationController;
            this.mTunerService = tunerService;
            this.mMainHandler = handler;
            this.mContentResolver = contentResolver;
            this.mFeatureFlags = featureFlags;
            this.mBatteryController = batteryController;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingObserver extends ContentObserver {
        public SettingObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            ((BatteryMeterView) BatteryMeterViewController.this.mView).updateShowPercent();
            if (TextUtils.equals(uri.getLastPathSegment(), "battery_estimates_last_update_time")) {
                ((BatteryMeterView) BatteryMeterViewController.this.mView).updatePercentText();
            }
        }
    }

    public BatteryMeterViewController(BatteryMeterView batteryMeterView, StatusBarLocation statusBarLocation, UserTracker userTracker, ConfigurationController configurationController, TunerService tunerService, Handler handler, ContentResolver contentResolver, FeatureFlags featureFlags, BatteryController batteryController) {
        super(batteryMeterView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTunable = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryStateChangeCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass4;
        this.mLocation = statusBarLocation;
        this.mUserTracker = userTracker;
        this.mConfigurationController = configurationController;
        this.mTunerService = tunerService;
        this.mMainHandler = handler;
        this.mContentResolver = contentResolver;
        this.mFeatureFlags = featureFlags;
        this.mBatteryController = batteryController;
        Objects.requireNonNull(batteryController);
        BatteryMeterViewController$$ExternalSyntheticLambda0 batteryMeterViewController$$ExternalSyntheticLambda0 = new BatteryMeterViewController$$ExternalSyntheticLambda0();
        batteryMeterViewController$$ExternalSyntheticLambda0.f$0 = batteryController;
        VarHandle.storeStoreFence();
        batteryMeterView.mBatteryEstimateFetcher = batteryMeterViewController$$ExternalSyntheticLambda0;
        this.mSlotBattery = batteryMeterView.getResources().getString(android.R.string.stk_cc_ss_to_dial_video);
        this.mSettingObserver = new SettingObserver(handler);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        UserTracker userTracker = this.mUserTracker;
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        if (!this.mIsSubscribedForTunerUpdates) {
            this.mTunerService.addTunable(this.mTunable, "icon_blacklist");
            this.mIsSubscribedForTunerUpdates = true;
        }
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this.mBatteryStateChangeCallback);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        int userId = userTrackerImpl.getUserId();
        ContentResolver contentResolver = this.mContentResolver;
        Uri uriFor = Settings.System.getUriFor("status_bar_show_battery_percent");
        SettingObserver settingObserver = this.mSettingObserver;
        contentResolver.registerContentObserver(uriFor, false, settingObserver, userId);
        this.mContentResolver.registerContentObserver(Settings.Global.getUriFor("battery_estimates_last_update_time"), false, settingObserver);
        userTrackerImpl.addCallback(this.mUserChangedCallback, new HandlerExecutor(this.mMainHandler));
        ((BatteryMeterView) this.mView).updateShowPercent();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        if (this.mIsSubscribedForTunerUpdates) {
            this.mTunerService.removeTunable(this.mTunable);
            this.mIsSubscribedForTunerUpdates = false;
        }
        ((BatteryControllerImpl) this.mBatteryController).removeCallback(this.mBatteryStateChangeCallback);
        ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mUserChangedCallback);
        this.mContentResolver.unregisterContentObserver(this.mSettingObserver);
    }
}
