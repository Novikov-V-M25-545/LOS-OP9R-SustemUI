package com.android.systemui.power;

import android.animation.Animator;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.IBinder;
import android.os.IThermalEventListener;
import android.os.IThermalService;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.Temperature;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.Log;
import android.util.Slog;
import android.view.WindowManager;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.Estimate;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerUI implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks {
    public static final boolean DEBUG = Log.isLoggable("PowerUI", 3);
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    BatteryStateSnapshot mCurrentBatteryStateSnapshot;
    public boolean mEnableSkinTemperatureWarning;
    public boolean mEnableUsbTemperatureAlarm;
    public final EnhancedEstimates mEnhancedEstimates;
    public boolean mInVrMode;
    BatteryStateSnapshot mLastBatteryStateSnapshot;
    public ListenableFuture mLastShowWarningTask;
    public int mLowBatteryAlertCloseLevel;
    boolean mLowWarningShownThisChargeCycle;
    public InattentiveSleepWarningView mOverlayView;
    public final PowerManager mPowerManager;
    boolean mSevereWarningShownThisChargeCycle;
    public IThermalEventListener mSkinThermalEventListener;
    IThermalService mThermalService;
    public IThermalEventListener mUsbThermalEventListener;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final IVrManager mVrManager;
    public final AnonymousClass3 mVrStateCallbacks;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass1 mWakefulnessObserver;
    public final PowerNotificationWarnings mWarnings;
    public final WindowManager mWindowManager;
    public final Handler mHandler = new Handler();
    final Receiver mReceiver = new Receiver();
    public final Configuration mLastConfiguration = new Configuration();
    public int mPlugType = 0;
    public int mInvalidCharger = 0;
    public final int[] mLowBatteryReminderLevels = new int[2];
    public long mScreenOffTime = -1;
    int mBatteryLevel = 100;
    int mBatteryStatus = 1;

    /* JADX INFO: renamed from: com.android.systemui.power.PowerUI$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ PowerUI this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            this.this$0.mScreenOffTime = SystemClock.elapsedRealtime();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            this.this$0.mScreenOffTime = -1L;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.power.PowerUI$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ PowerUI this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.mWarnings.updateNotification();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class Receiver extends BroadcastReceiver {
        public boolean mHasReceivedBattery = false;

        public Receiver() {
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0197  */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onReceive(android.content.Context r14, android.content.Intent r15) {
            /*
                Method dump skipped, instruction units count: 481
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.power.PowerUI.Receiver.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SkinThermalEventListener extends IThermalEventListener.Stub {
        public SkinThermalEventListener() {
        }

        public final void notifyThrottling(Temperature temperature) {
            int status = temperature.getStatus();
            if (status < 5) {
                PowerNotificationWarnings powerNotificationWarnings = PowerUI.this.mWarnings;
                if (powerNotificationWarnings.mHighTempWarning) {
                    powerNotificationWarnings.dismissHighTemperatureWarningInternal();
                    return;
                }
                return;
            }
            PowerUI powerUI = PowerUI.this;
            if (powerUI.mInVrMode) {
                return;
            }
            PowerNotificationWarnings powerNotificationWarnings2 = powerUI.mWarnings;
            if (!powerNotificationWarnings2.mHighTempWarning) {
                powerNotificationWarnings2.mHighTempWarning = true;
                String string = powerNotificationWarnings2.mContext.getString(R.string.high_temp_notif_message);
                Notification.Builder color = new Notification.Builder(powerNotificationWarnings2.mContext, "ALR").setSmallIcon(R.drawable.ic_device_thermostat_24).setWhen(0L).setShowWhen(false).setContentTitle(powerNotificationWarnings2.mContext.getString(R.string.high_temp_title)).setContentText(string).setStyle(new Notification.BigTextStyle().bigText(string)).setVisibility(1).setContentIntent(powerNotificationWarnings2.pendingBroadcast("PNW.clickedTempWarning")).setDeleteIntent(powerNotificationWarnings2.pendingBroadcast("PNW.dismissedTempWarning")).setColor(Utils.getColorAttrDefaultColor(android.R.attr.colorError, 0, powerNotificationWarnings2.mContext));
                NotificationUtils.overrideNotificationAppName(powerNotificationWarnings2.mContext, color, false);
                powerNotificationWarnings2.mNoMan.notifyAsUser("high_temp", 4, color.build(), UserHandle.ALL);
            }
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(status, "SkinThermalEventListener: notifyThrottling was called , current skin status = ", ", temperature = ");
            sbM.append(temperature.getValue());
            Slog.d("PowerUI", sbM.toString());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class UsbThermalEventListener extends IThermalEventListener.Stub {
        public UsbThermalEventListener() {
        }

        public final void notifyThrottling(Temperature temperature) {
            int status = temperature.getStatus();
            if (status >= 5) {
                PowerNotificationWarnings powerNotificationWarnings = PowerUI.this.mWarnings;
                Handler handler = powerNotificationWarnings.mHandler;
                PowerNotificationWarnings$$ExternalSyntheticLambda0 powerNotificationWarnings$$ExternalSyntheticLambda0 = new PowerNotificationWarnings$$ExternalSyntheticLambda0();
                powerNotificationWarnings$$ExternalSyntheticLambda0.f$0 = powerNotificationWarnings;
                VarHandle.storeStoreFence();
                handler.post(powerNotificationWarnings$$ExternalSyntheticLambda0);
                Slog.d("PowerUI", "UsbThermalEventListener: notifyThrottling was called , current usb port status = " + status + ", temperature = " + temperature.getValue());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.android.systemui.power.PowerUI$3] */
    public PowerUI(Context context, BroadcastDispatcher broadcastDispatcher, CommandQueue commandQueue, IVrManager iVrManager, PowerNotificationWarnings powerNotificationWarnings, EnhancedEstimates enhancedEstimates, WakefulnessLifecycle wakefulnessLifecycle, PowerManager powerManager, UserTracker userTracker, WindowManager windowManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        this.mVrStateCallbacks = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.power.PowerUI.3
            public final void onVrStateChanged(boolean z) {
                PowerUI.this.mInVrMode = z;
            }
        };
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mCommandQueue = commandQueue;
        this.mVrManager = iVrManager;
        this.mWarnings = powerNotificationWarnings;
        this.mEnhancedEstimates = enhancedEstimates;
        this.mPowerManager = powerManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUserTracker = userTracker;
        this.mWindowManager = windowManager;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void dismissInattentiveSleepWarning(boolean z) {
        InattentiveSleepWarningView inattentiveSleepWarningView = this.mOverlayView;
        if (inattentiveSleepWarningView == null || inattentiveSleepWarningView.getParent() == null) {
            return;
        }
        inattentiveSleepWarningView.mDismissing = true;
        if (!z) {
            inattentiveSleepWarningView.setVisibility(4);
            inattentiveSleepWarningView.mWindowManager.removeView(inattentiveSleepWarningView);
            return;
        }
        Animator animator = inattentiveSleepWarningView.mFadeOutAnimator;
        Objects.requireNonNull(animator);
        InattentiveSleepWarningView$$ExternalSyntheticLambda1 inattentiveSleepWarningView$$ExternalSyntheticLambda1 = new InattentiveSleepWarningView$$ExternalSyntheticLambda1();
        inattentiveSleepWarningView$$ExternalSyntheticLambda1.f$0 = animator;
        VarHandle.storeStoreFence();
        inattentiveSleepWarningView.postOnAnimation(inattentiveSleepWarningView$$ExternalSyntheticLambda1);
    }

    public synchronized void doSkinThermalEventListenerRegistration() {
        boolean z;
        boolean zRegisterThermalEventListenerWithType;
        boolean z2;
        try {
            z = this.mEnableSkinTemperatureWarning;
            zRegisterThermalEventListenerWithType = false;
            z2 = Settings.Global.getInt(this.mContext.getContentResolver(), "show_temperature_warning", this.mContext.getResources().getInteger(R.integer.config_showTemperatureWarning)) != 0;
            this.mEnableSkinTemperatureWarning = z2;
        } catch (RemoteException e) {
            Slog.e("PowerUI", "Exception while (un)registering skin thermal event listener.", e);
        } finally {
        }
        if (z2 != z) {
            if (this.mSkinThermalEventListener == null) {
                this.mSkinThermalEventListener = new SkinThermalEventListener();
            }
            if (this.mThermalService == null) {
                this.mThermalService = IThermalService.Stub.asInterface(ServiceManager.getService("thermalservice"));
            }
            zRegisterThermalEventListenerWithType = this.mEnableSkinTemperatureWarning ? this.mThermalService.registerThermalEventListenerWithType(this.mSkinThermalEventListener, 3) : this.mThermalService.unregisterThermalEventListener(this.mSkinThermalEventListener);
            if (!zRegisterThermalEventListenerWithType) {
                this.mEnableSkinTemperatureWarning = !this.mEnableSkinTemperatureWarning;
                Slog.e("PowerUI", "Failed to register or unregister skin thermal event listener.");
            }
        }
    }

    public synchronized void doUsbThermalEventListenerRegistration() {
        boolean z;
        boolean zRegisterThermalEventListenerWithType;
        boolean z2;
        try {
            z = this.mEnableUsbTemperatureAlarm;
            zRegisterThermalEventListenerWithType = false;
            z2 = Settings.Global.getInt(this.mContext.getContentResolver(), "show_usb_temperature_alarm", this.mContext.getResources().getInteger(R.integer.config_showUsbPortAlarm)) != 0;
            this.mEnableUsbTemperatureAlarm = z2;
        } catch (RemoteException e) {
            Slog.e("PowerUI", "Exception while (un)registering usb thermal event listener.", e);
        } finally {
        }
        if (z2 != z) {
            if (this.mUsbThermalEventListener == null) {
                this.mUsbThermalEventListener = new UsbThermalEventListener();
            }
            if (this.mThermalService == null) {
                this.mThermalService = IThermalService.Stub.asInterface(ServiceManager.getService("thermalservice"));
            }
            zRegisterThermalEventListenerWithType = this.mEnableUsbTemperatureAlarm ? this.mThermalService.registerThermalEventListenerWithType(this.mUsbThermalEventListener, 4) : this.mThermalService.unregisterThermalEventListener(this.mUsbThermalEventListener);
            if (!zRegisterThermalEventListenerWithType) {
                this.mEnableUsbTemperatureAlarm = !this.mEnableUsbTemperatureAlarm;
                Slog.e("PowerUI", "Failed to register or unregister usb thermal event listener.");
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("mLowBatteryAlertCloseLevel=");
        printWriter.println(this.mLowBatteryAlertCloseLevel);
        printWriter.print("mLowBatteryReminderLevels=");
        printWriter.println(Arrays.toString(this.mLowBatteryReminderLevels));
        printWriter.print("mBatteryLevel=");
        printWriter.println(Integer.toString(this.mBatteryLevel));
        printWriter.print("mBatteryStatus=");
        printWriter.println(Integer.toString(this.mBatteryStatus));
        printWriter.print("mPlugType=");
        printWriter.println(Integer.toString(this.mPlugType));
        printWriter.print("mInvalidCharger=");
        printWriter.println(Integer.toString(this.mInvalidCharger));
        printWriter.print("mScreenOffTime=");
        printWriter.print(this.mScreenOffTime);
        if (this.mScreenOffTime >= 0) {
            printWriter.print(" (");
            printWriter.print(SystemClock.elapsedRealtime() - this.mScreenOffTime);
            printWriter.print(" ago)");
        }
        printWriter.println();
        printWriter.print("soundTimeout=");
        printWriter.println(Settings.Global.getInt(this.mContext.getContentResolver(), "low_battery_sound_timeout", 0));
        printWriter.print("bucket: ");
        printWriter.println(Integer.toString(findBatteryLevelBucket(this.mBatteryLevel)));
        printWriter.print("mEnableSkinTemperatureWarning=");
        printWriter.println(this.mEnableSkinTemperatureWarning);
        printWriter.print("mEnableUsbTemperatureAlarm=");
        printWriter.println(this.mEnableUsbTemperatureAlarm);
        PowerNotificationWarnings powerNotificationWarnings = this.mWarnings;
        powerNotificationWarnings.getClass();
        printWriter.print("mWarning=");
        printWriter.println(powerNotificationWarnings.mWarning);
        printWriter.print("mPlaySound=");
        printWriter.println(powerNotificationWarnings.mPlaySound);
        printWriter.print("mInvalidCharger=");
        printWriter.println(powerNotificationWarnings.mInvalidCharger);
        printWriter.print("mShowing=");
        printWriter.println(PowerNotificationWarnings.SHOWING_STRINGS[powerNotificationWarnings.mShowing]);
        printWriter.print("mSaverConfirmation=");
        printWriter.println(powerNotificationWarnings.mSaverConfirmation != null ? "not null" : null);
        printWriter.print("mSaverEnabledConfirmation=");
        printWriter.print("mHighTempWarning=");
        printWriter.println(powerNotificationWarnings.mHighTempWarning);
        printWriter.print("mHighTempDialog=");
        printWriter.println(powerNotificationWarnings.mHighTempDialog != null ? "not null" : null);
        printWriter.print("mThermalShutdownDialog=");
        printWriter.println(powerNotificationWarnings.mThermalShutdownDialog != null ? "not null" : null);
        printWriter.print("mUsbHighTempDialog=");
        printWriter.println(powerNotificationWarnings.mUsbHighTempDialog != null ? "not null" : null);
    }

    public final int findBatteryLevelBucket(int i) {
        if (i >= this.mLowBatteryAlertCloseLevel) {
            return 1;
        }
        int[] iArr = this.mLowBatteryReminderLevels;
        if (i > iArr[0]) {
            return 0;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            if (i <= iArr[length]) {
                return (-1) - length;
            }
        }
        throw new RuntimeException("not possible!");
    }

    public void maybeShowHybridWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        int i = batteryStateSnapshot.batteryLevel;
        boolean z = DEBUG;
        if (i >= 30) {
            this.mLowWarningShownThisChargeCycle = false;
            this.mSevereWarningShownThisChargeCycle = false;
            if (z) {
                Slog.d("PowerUI", "Charge cycle reset! Can show warnings again");
            }
        }
        boolean z2 = batteryStateSnapshot.bucket != batteryStateSnapshot2.bucket || batteryStateSnapshot2.plugged;
        boolean zShouldShowHybridWarning = shouldShowHybridWarning(batteryStateSnapshot);
        PowerNotificationWarnings powerNotificationWarnings = this.mWarnings;
        if (!zShouldShowHybridWarning) {
            if (shouldDismissHybridWarning(batteryStateSnapshot)) {
                if (z) {
                    Slog.d("PowerUI", "Dismissing warning");
                }
                powerNotificationWarnings.dismissLowBatteryWarning();
                return;
            } else {
                if (z) {
                    Slog.d("PowerUI", "Updating warning");
                }
                powerNotificationWarnings.updateNotification();
                return;
            }
        }
        Slog.i("PowerUI.Notification", "show low battery warning: level=" + powerNotificationWarnings.mBatteryLevel + " [" + powerNotificationWarnings.mBucket + "] playSound=" + z2);
        powerNotificationWarnings.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.LOW_BATTERY_NOTIFICATION);
        powerNotificationWarnings.mPlaySound = z2;
        powerNotificationWarnings.mWarning = true;
        powerNotificationWarnings.updateNotification();
        if (batteryStateSnapshot.batteryLevel > batteryStateSnapshot.severeLevelThreshold) {
            Slog.d("PowerUI", "Low warning marked as shown this cycle");
            this.mLowWarningShownThisChargeCycle = true;
            return;
        }
        this.mSevereWarningShownThisChargeCycle = true;
        this.mLowWarningShownThisChargeCycle = true;
        if (z) {
            Slog.d("PowerUI", "Severe warning marked as shown this cycle");
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if ((this.mLastConfiguration.updateFrom(configuration) & 3) != 0) {
            PowerUI$$ExternalSyntheticLambda0 powerUI$$ExternalSyntheticLambda0 = new PowerUI$$ExternalSyntheticLambda0(0);
            powerUI$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mHandler.post(powerUI$$ExternalSyntheticLambda0);
        }
    }

    public Estimate refreshEstimateIfNeeded() {
        ((EnhancedEstimatesImpl) this.mEnhancedEstimates).getClass();
        Estimate estimate = new Estimate();
        estimate.estimateMillis = -1L;
        VarHandle.storeStoreFence();
        if (DEBUG) {
            Slog.d("PowerUI", "updated estimate: -1");
        }
        return estimate;
    }

    public boolean shouldDismissHybridWarning(BatteryStateSnapshot batteryStateSnapshot) {
        return batteryStateSnapshot.plugged || batteryStateSnapshot.batteryLevel > batteryStateSnapshot.lowLevelThreshold;
    }

    public boolean shouldDismissLowBatteryWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        if (batteryStateSnapshot.isPowerSaver || batteryStateSnapshot.plugged) {
            return true;
        }
        int i = batteryStateSnapshot.bucket;
        return i > batteryStateSnapshot2.bucket && i > 0;
    }

    public boolean shouldShowHybridWarning(BatteryStateSnapshot batteryStateSnapshot) {
        boolean z = batteryStateSnapshot.plugged;
        int i = batteryStateSnapshot.batteryLevel;
        int i2 = batteryStateSnapshot.batteryStatus;
        if (z || i2 == 1) {
            StringBuilder sb = new StringBuilder("can't show warning due to - plugged: ");
            sb.append(batteryStateSnapshot.plugged);
            sb.append(" status unknown: ");
            sb.append(i2 == 1);
            Slog.d("PowerUI", sb.toString());
            return false;
        }
        boolean z2 = (!this.mLowWarningShownThisChargeCycle && !batteryStateSnapshot.isPowerSaver && i <= batteryStateSnapshot.lowLevelThreshold) || (!this.mSevereWarningShownThisChargeCycle && i <= batteryStateSnapshot.severeLevelThreshold);
        if (DEBUG) {
            Slog.d("PowerUI", "Enhanced trigger is: " + z2 + "\nwith battery snapshot: mLowWarningShownThisChargeCycle: " + this.mLowWarningShownThisChargeCycle + " mSevereWarningShownThisChargeCycle: " + this.mSevereWarningShownThisChargeCycle + "\n" + batteryStateSnapshot.toString());
        }
        return z2;
    }

    public boolean shouldShowLowBatteryWarning(BatteryStateSnapshot batteryStateSnapshot, BatteryStateSnapshot batteryStateSnapshot2) {
        if (batteryStateSnapshot.plugged || batteryStateSnapshot.isPowerSaver) {
            return false;
        }
        int i = batteryStateSnapshot.bucket;
        return (i < batteryStateSnapshot2.bucket || batteryStateSnapshot2.plugged) && i < 0 && batteryStateSnapshot.batteryStatus != 1;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showInattentiveSleepWarning() {
        if (this.mOverlayView == null) {
            this.mOverlayView = new InattentiveSleepWarningView(this.mContext, this.mWindowManager);
        }
        InattentiveSleepWarningView inattentiveSleepWarningView = this.mOverlayView;
        if (inattentiveSleepWarningView.getParent() != null) {
            if (inattentiveSleepWarningView.mFadeOutAnimator.isStarted()) {
                inattentiveSleepWarningView.mFadeOutAnimator.cancel();
                return;
            }
            return;
        }
        inattentiveSleepWarningView.setAlpha(1.0f);
        inattentiveSleepWarningView.setVisibility(0);
        WindowManager windowManager = inattentiveSleepWarningView.mWindowManager;
        IBinder iBinder = inattentiveSleepWarningView.mWindowToken;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2006, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT, -3);
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("InattentiveSleepWarning");
        layoutParams.token = iBinder;
        windowManager.addView(inattentiveSleepWarningView, layoutParams);
        inattentiveSleepWarningView.announceForAccessibility(inattentiveSleepWarningView.getContext().getString(R.string.inattentive_sleep_warning_message));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Intent intentRegisterReceiver;
        this.mScreenOffTime = this.mPowerManager.isScreenOn() ? -1L : SystemClock.elapsedRealtime();
        this.mLastConfiguration.setTo(this.mContext.getResources().getConfiguration());
        Handler handler = this.mHandler;
        final int i = 0;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        };
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i2 = -1;
        contentResolver.registerContentObserver(Settings.Global.getUriFor("low_power_trigger_level"), false, contentObserver, -1);
        updateBatteryWarningLevels();
        Receiver receiver = this.mReceiver;
        receiver.getClass();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        PowerUI powerUI = PowerUI.this;
        powerUI.mBroadcastDispatcher.registerReceiverWithHandler(receiver, intentFilter, powerUI.mHandler);
        if (!receiver.mHasReceivedBattery && (intentRegisterReceiver = PowerUI.this.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            receiver.onReceive(PowerUI.this.mContext, intentRegisterReceiver);
        }
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        int i3 = this.mContext.getSharedPreferences("powerui_prefs", 0).getInt("boot_count", -1);
        try {
            i2 = Settings.Global.getInt(this.mContext.getContentResolver(), "boot_count");
        } catch (Settings.SettingNotFoundException unused) {
            Slog.e("PowerUI", "Failed to read system boot count from Settings.Global.BOOT_COUNT");
        }
        final int i4 = 1;
        if (i2 > i3) {
            this.mContext.getSharedPreferences("powerui_prefs", 0).edit().putInt("boot_count", i2).apply();
            if (this.mPowerManager.getLastShutdownReason() == 4) {
                PowerNotificationWarnings powerNotificationWarnings = this.mWarnings;
                String string = powerNotificationWarnings.mContext.getString(R.string.thermal_shutdown_message);
                Notification.Builder color = new Notification.Builder(powerNotificationWarnings.mContext, "ALR").setSmallIcon(R.drawable.ic_device_thermostat_24).setWhen(0L).setShowWhen(false).setContentTitle(powerNotificationWarnings.mContext.getString(R.string.thermal_shutdown_title)).setContentText(string).setStyle(new Notification.BigTextStyle().bigText(string)).setVisibility(1).setContentIntent(powerNotificationWarnings.pendingBroadcast("PNW.clickedThermalShutdownWarning")).setDeleteIntent(powerNotificationWarnings.pendingBroadcast("PNW.dismissedThermalShutdownWarning")).setColor(Utils.getColorAttrDefaultColor(android.R.attr.colorError, 0, powerNotificationWarnings.mContext));
                NotificationUtils.overrideNotificationAppName(powerNotificationWarnings.mContext, color, false);
                powerNotificationWarnings.mNoMan.notifyAsUser("high_temp", 39, color.build(), UserHandle.ALL);
            }
        }
        contentResolver.registerContentObserver(Settings.Global.getUriFor("show_temperature_warning"), false, new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i4) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        });
        final int i5 = 2;
        contentResolver.registerContentObserver(Settings.Global.getUriFor("show_usb_temperature_alarm"), false, new ContentObserver(this, handler) { // from class: com.android.systemui.power.PowerUI.4
            public final /* synthetic */ PowerUI this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i5) {
                    case 0:
                        this.this$0.updateBatteryWarningLevels();
                        break;
                    case 1:
                        this.this$0.doSkinThermalEventListenerRegistration();
                        break;
                    default:
                        this.this$0.doUsbThermalEventListenerRegistration();
                        break;
                }
            }
        });
        doSkinThermalEventListenerRegistration();
        doUsbThermalEventListenerRegistration();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        IVrManager iVrManager = this.mVrManager;
        if (iVrManager != null) {
            try {
                iVrManager.registerListener(this.mVrStateCallbacks);
            } catch (RemoteException e) {
                Slog.e("PowerUI", "Failed to register VR mode state listener: " + e);
            }
        }
    }

    public final void updateBatteryWarningLevels() {
        int integer = this.mContext.getResources().getInteger(android.R.integer.config_defaultKeyboardVibrationIntensity);
        int integer2 = this.mContext.getResources().getInteger(android.R.integer.config_metrics_pull_cooldown_millis);
        if (integer2 < integer) {
            integer2 = integer;
        }
        int[] iArr = this.mLowBatteryReminderLevels;
        iArr[0] = integer2;
        iArr[1] = integer;
        this.mLowBatteryAlertCloseLevel = this.mContext.getResources().getInteger(android.R.integer.config_mediaRouter_builtInSpeakerSuitability) + integer2;
    }
}
