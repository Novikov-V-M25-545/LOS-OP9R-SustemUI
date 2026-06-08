package com.android.systemui.statusbar.phone;

import android.app.AlarmManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.UserManager;
import android.telecom.TelecomManager;
import android.text.format.DateFormat;
import android.util.Log;
import com.android.internal.view.RotationPolicy;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.BluetoothController$Callback;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.statusbar.policy.DataSaverController$Listener;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.HotspotController$Callback;
import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.statusbar.policy.SensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.util.RingerModeTrackerImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.DateFormatUtil;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStatusBarPolicy implements BluetoothController$Callback, CommandQueue.Callbacks, RotationLockController.RotationLockControllerCallback, DataSaverController$Listener, DeviceProvisionedController.DeviceProvisionedListener, KeyguardStateController.Callback, PrivacyItemController.Callback, LocationController.LocationChangeCallback, ScreenRecordUxController.StateChangeCallback {
    public static final boolean DEBUG = Log.isLoggable("PhoneStatusBarPolicy", 3);
    public static final int LOCATION_STATUS_ICON_ID = PrivacyType.TYPE_LOCATION.getIconId();
    public AlarmManager mAlarmManager;
    public BluetoothControllerImpl mBluetooth;
    public BroadcastDispatcher mBroadcastDispatcher;
    public CommandQueue mCommandQueue;
    public ConnectedDisplayInteractorImpl mConnectedDisplayInteractor;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public boolean mCurrentUserSetup;
    public DataSaverControllerImpl mDataSaver;
    public DateFormatUtil mDateFormatUtil;
    public int mDisplayId;
    public boolean mFirewallVisible;
    public Handler mHandler;
    public HotspotControllerImpl mHotspot;
    public AnonymousClass4 mHotspotCallback;
    public StatusBarIconController mIconController;
    public AnonymousClass7 mIntentReceiver;
    public JavaAdapter mJavaAdapter;
    public KeyguardStateController mKeyguardStateController;
    public int mLastResumedActivityUid;
    public LocationController mLocationController;
    public Executor mMainExecutor;
    public boolean mMuteVisible;
    public AnonymousClass2 mNetworkCallback;
    public AlarmManager.AlarmClockInfo mNextAlarm;
    public AnonymousClass5 mNextAlarmCallback;
    public NextAlarmControllerImpl mNextAlarmController;
    public PrivacyItemController mPrivacyItemController;
    public PrivacyLogger mPrivacyLogger;
    public boolean mProfileIconVisible;
    public DeviceProvisionedController mProvisionedController;
    public Resources mResources;
    public RingerModeTrackerImpl mRingerModeTracker;
    public RotationLockController mRotationLockController;
    public SensorPrivacyControllerImpl mSensorPrivacyController;
    public AnonymousClass6 mSensorPrivacyListener;
    public String mSlotAlarmClock;
    public String mSlotBluetooth;
    public String mSlotCamera;
    public String mSlotConnectedDisplay;
    public String mSlotDataSaver;
    public String mSlotFirewall;
    public String mSlotHeadset;
    public String mSlotHotspot;
    public String mSlotLocation;
    public String mSlotManagedProfile;
    public String mSlotMicrophone;
    public String mSlotMute;
    public String mSlotRotate;
    public String mSlotScreenRecord;
    public String mSlotSensorsOff;
    public String mSlotTty;
    public String mSlotVibrate;
    public String mSlotZen;
    public TelecomManager mTelecomManager;
    public Executor mUiBgExecutor;
    public UserInfoControllerImpl mUserInfoController;
    public UserManager mUserManager;
    public UserTracker.Callback mUserSwitchListener;
    public UserTracker mUserTracker;
    public boolean mVibrateVisible;
    public ZenModeController mZenController;
    public AnonymousClass1 mZenControllerCallback;
    public ZenModeInteractor mZenModeInteractor;
    public boolean mZenVisible;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ZenModeController.Callback {
        public /* synthetic */ PhoneStatusBarPolicy this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onConsolidatedPolicyChanged() {
            this.this$0.updateVolumeZen();
        }

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged() {
            this.this$0.updateVolumeZen();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends ConnectivityManager.NetworkCallback {
        public AnonymousClass2() {
        }

        public final void onBlockedStatusChanged(Network network, int i) {
            Handler handler = PhoneStatusBarPolicy.this.mHandler;
            PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0 phoneStatusBarPolicy$2$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$2$$ExternalSyntheticLambda0(0);
            phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$0 = this;
            phoneStatusBarPolicy$2$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements UserTracker.Callback {
        public /* synthetic */ PhoneStatusBarPolicy this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Handler handler = this.this$0.mHandler;
            PhoneStatusBarPolicy$3$$ExternalSyntheticLambda0 phoneStatusBarPolicy$3$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$3$$ExternalSyntheticLambda0(0);
            phoneStatusBarPolicy$3$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$3$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i) {
            Handler handler = this.this$0.mHandler;
            PhoneStatusBarPolicy$3$$ExternalSyntheticLambda0 phoneStatusBarPolicy$3$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$3$$ExternalSyntheticLambda0(1);
            phoneStatusBarPolicy$3$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(phoneStatusBarPolicy$3$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements HotspotController$Callback {
        public /* synthetic */ PhoneStatusBarPolicy this$0;

        @Override // com.android.systemui.statusbar.policy.HotspotController$Callback
        public final void onHotspotChanged(int i, boolean z) {
            PhoneStatusBarPolicy phoneStatusBarPolicy = this.this$0;
            ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotHotspot, z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements NextAlarmController$NextAlarmChangeCallback {
        public /* synthetic */ PhoneStatusBarPolicy this$0;

        @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
        public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
            PhoneStatusBarPolicy phoneStatusBarPolicy = this.this$0;
            phoneStatusBarPolicy.mNextAlarm = alarmClockInfo;
            phoneStatusBarPolicy.updateAlarm();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 {
        public /* synthetic */ PhoneStatusBarPolicy this$0;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
        if (this.mDisplayId == i) {
            updateProfileIcon();
            registerBlockedStatusChangedCallbackForLastResumedActivityUid();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        if (this.mDisplayId == i) {
            updateProfileIcon();
            registerBlockedStatusChangedCallbackForLastResumedActivityUid();
        }
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
    public final void onBluetoothDevicesChanged() {
        updateBluetooth();
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
    public final void onBluetoothStateChange() {
        updateBluetooth();
    }

    @Override // com.android.systemui.statusbar.policy.DataSaverController$Listener
    public final void onDataSaverChanged(boolean z) {
        ((StatusBarIconControllerImpl) this.mIconController).setIconVisibility(this.mSlotDataSaver, z);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        updateProfileIcon();
        registerBlockedStatusChangedCallbackForLastResumedActivityUid();
    }

    @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
    public final void onLocationActiveChanged() {
        this.mPrivacyItemController.getLocationAvailable();
        String str = this.mSlotLocation;
        StatusBarIconController statusBarIconController = this.mIconController;
        if (((LocationControllerImpl) this.mLocationController).mAreActiveLocationRequests) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, true);
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged$1(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            PrivacyItem privacyItem = (PrivacyItem) it.next();
            if (privacyItem == null) {
                Log.e("PhoneStatusBarPolicy", "updatePrivacyItems - null item found");
                StringWriter stringWriter = new StringWriter();
                this.mPrivacyItemController.dump(new PrintWriter(stringWriter), null);
                throw new NullPointerException(stringWriter.toString());
            }
            int iOrdinal = privacyItem.privacyType.ordinal();
            if (iOrdinal == 0) {
                z = true;
            } else if (iOrdinal == 1) {
                z2 = true;
            } else if (iOrdinal == 2) {
                z3 = true;
            }
        }
        PrivacyLogger privacyLogger = this.mPrivacyLogger;
        privacyLogger.getClass();
        LogLevel logLevel = LogLevel.INFO;
        PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(9);
        LogBuffer logBuffer = privacyLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logMessageImpl.bool3 = z3;
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.statusbar.policy.RotationLockController.RotationLockControllerCallback
    public final void onRotationLockStateChanged(boolean z) {
        String str = this.mSlotRotate;
        StatusBarIconController statusBarIconController = this.mIconController;
        RotationLockController rotationLockController = this.mRotationLockController;
        Resources resources = this.mResources;
        int rotationLockOrientation = RotationPolicy.getRotationLockOrientation(((RotationLockControllerImpl) rotationLockController).mRotationPolicy.context);
        boolean z2 = rotationLockOrientation != 0 ? rotationLockOrientation != 2 : resources.getConfiguration().orientation != 2;
        if (!z) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
            return;
        }
        if (z2) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIcon(this.mResources.getString(R.string.accessibility_rotation_lock_on_portrait), str, R.drawable.stat_sys_rotate_portrait);
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setIcon(this.mResources.getString(R.string.accessibility_rotation_lock_on_landscape), str, R.drawable.stat_sys_rotate_landscape);
        }
        ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, true);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) this.mProvisionedController).isCurrentUserSetup();
        if (this.mCurrentUserSetup == zIsCurrentUserSetup) {
            return;
        }
        this.mCurrentUserSetup = zIsCurrentUserSetup;
        updateAlarm();
    }

    public final void registerBlockedStatusChangedCallbackForLastResumedActivityUid() {
        Executor executor = this.mUiBgExecutor;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda0 phoneStatusBarPolicy$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda0(0);
        phoneStatusBarPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda0);
    }

    public final void updateAlarm() {
        String string;
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(((UserTrackerImpl) this.mUserTracker).getUserId());
        boolean z = false;
        boolean z2 = nextAlarmClock != null && nextAlarmClock.getTriggerTime() > 0;
        boolean z3 = ((ZenModeControllerImpl) this.mZenController).mZenMode == 2;
        StatusBarIconController statusBarIconController = this.mIconController;
        String str = this.mSlotAlarmClock;
        int i = z3 ? R.drawable.stat_sys_alarm_dim : R.drawable.stat_sys_alarm;
        if (this.mNextAlarm == null) {
            string = this.mResources.getString(R.string.status_bar_alarm);
        } else {
            string = this.mResources.getString(R.string.accessibility_quick_settings_alarm, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), this.mDateFormatUtil.is24HourFormat() ? "EHm" : "Ehma"), this.mNextAlarm.getTriggerTime()).toString());
        }
        ((StatusBarIconControllerImpl) statusBarIconController).setIcon(string, str, i);
        StatusBarIconController statusBarIconController2 = this.mIconController;
        String str2 = this.mSlotAlarmClock;
        if (this.mCurrentUserSetup && z2) {
            z = true;
        }
        ((StatusBarIconControllerImpl) statusBarIconController2).setIconVisibility(str2, z);
    }

    public final void updateBluetooth() {
        String str = this.mSlotBluetooth;
        StatusBarIconController statusBarIconController = this.mIconController;
        String string = this.mResources.getString(R.string.accessibility_quick_settings_bluetooth_on);
        BluetoothControllerImpl bluetoothControllerImpl = this.mBluetooth;
        int i = R.drawable.stat_sys_data_bluetooth_connected;
        boolean z = false;
        if (bluetoothControllerImpl != null && bluetoothControllerImpl.mConnectionState == 2 && (bluetoothControllerImpl.mIsActive || !bluetoothControllerImpl.mAudioProfileOnly)) {
            int batteryLevel = !bluetoothControllerImpl.mConnectedDevices.isEmpty() ? ((CachedBluetoothDevice) ((ArrayList) bluetoothControllerImpl.mConnectedDevices).get(0)).mDevice.getBatteryLevel() : -1;
            if (batteryLevel == 100) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_9;
            } else if (batteryLevel >= 90) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_8;
            } else if (batteryLevel >= 80) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_7;
            } else if (batteryLevel >= 70) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_6;
            } else if (batteryLevel >= 60) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_5;
            } else if (batteryLevel >= 50) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_4;
            } else if (batteryLevel >= 40) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_3;
            } else if (batteryLevel >= 30) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_2;
            } else if (batteryLevel >= 20) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_1;
            } else if (batteryLevel >= 10) {
                i = R.drawable.stat_sys_data_bluetooth_connected_battery_0;
            }
            string = this.mResources.getString(R.string.accessibility_bluetooth_connected);
            z = bluetoothControllerImpl.mEnabled;
        }
        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
        statusBarIconControllerImpl.setIcon(string, str, i);
        statusBarIconControllerImpl.setIconVisibility(str, z);
    }

    public final void updateProfileIcon() {
        Executor executor = this.mUiBgExecutor;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda0 phoneStatusBarPolicy$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda0(1);
        phoneStatusBarPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda0);
    }

    public final void updateTTY(int i) {
        String str = this.mSlotTty;
        StatusBarIconController statusBarIconController = this.mIconController;
        if (!(i != 0)) {
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, false);
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setIcon(this.mResources.getString(R.string.accessibility_tty_enabled), str, R.drawable.stat_sys_tty_mode);
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateVolumeZen() {
        /*
            r6 = this;
            com.android.systemui.statusbar.policy.ZenModeController r0 = r6.mZenController
            com.android.systemui.statusbar.policy.ZenModeControllerImpl r0 = (com.android.systemui.statusbar.policy.ZenModeControllerImpl) r0
            int r0 = r0.mZenMode
            com.android.systemui.statusbar.phone.ui.StatusBarIconController r1 = r6.mIconController
            com.android.systemui.statusbar.policy.ZenModeController r2 = r6.mZenController
            com.android.systemui.statusbar.policy.ZenModeControllerImpl r2 = (com.android.systemui.statusbar.policy.ZenModeControllerImpl) r2
            android.app.NotificationManager$Policy r2 = r2.mConsolidatedNotificationPolicy
            boolean r0 = android.service.notification.ZenModeConfig.isZenOverridingRinger(r0, r2)
            r2 = 0
            if (r0 != 0) goto L2f
            com.android.systemui.util.RingerModeTrackerImpl r0 = r6.mRingerModeTracker
            com.android.systemui.util.RingerModeLiveData r0 = r0.ringerModeInternal
            java.lang.Integer r0 = r0.getValue()
            int r3 = r0.intValue()
            r4 = 1
            if (r3 != r4) goto L28
            r5 = r4
            r4 = r2
            r2 = r5
            goto L30
        L28:
            int r0 = r0.intValue()
            if (r0 != 0) goto L2f
            goto L30
        L2f:
            r4 = r2
        L30:
            boolean r0 = r6.mVibrateVisible
            if (r2 == r0) goto L3e
            java.lang.String r0 = r6.mSlotVibrate
            r3 = r1
            com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl r3 = (com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl) r3
            r3.setIconVisibility(r0, r2)
            r6.mVibrateVisible = r2
        L3e:
            boolean r0 = r6.mMuteVisible
            if (r4 == r0) goto L4b
            java.lang.String r0 = r6.mSlotMute
            com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl r1 = (com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl) r1
            r1.setIconVisibility(r0, r4)
            r6.mMuteVisible = r4
        L4b:
            r6.updateAlarm()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy.updateVolumeZen():void");
    }
}
