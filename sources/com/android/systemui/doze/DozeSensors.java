package com.android.systemui.doze;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.SensorManagerPlugin;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.sensors.AsyncSensorManager$$ExternalSyntheticLambda7;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeSensors {
    public static final UiEventLogger UI_EVENT_LOGGER = new UiEventLoggerImpl();
    public AuthController mAuthController;
    public AnonymousClass2 mAuthControllerCallback;
    public AmbientDisplayConfiguration mConfig;
    public long mDebounceFrom;
    public int mDevicePosture;
    public DozeSensors$$ExternalSyntheticLambda0 mDevicePostureCallback;
    public DevicePostureController mDevicePostureController;
    public DozeLog mDozeLog;
    public Handler mHandler;
    public boolean mListening;
    public boolean mListeningAodOnlySensors;
    public boolean mListeningProxSensors;
    public boolean mListeningTouchScreenSensors;
    public boolean mOpticalUdfpsEnrolled;
    public DozeTriggers$$ExternalSyntheticLambda3 mProxCallback;
    public ProximitySensor mProximitySensor;
    public boolean mScreenOffUdfpsEnabled;
    public SecureSettings mSecureSettings;
    public SelectedUserInteractor mSelectedUserInteractor;
    public boolean mSelectivelyRegisterProxSensors;
    public DozeTriggers$$ExternalSyntheticLambda2 mSensorCallback;
    public AsyncSensorManager mSensorManager;
    public boolean mSettingRegistered;
    public AnonymousClass1 mSettingsObserver;
    protected TriggerSensor[] mTriggerSensors;
    public boolean mUdfpsEnrolled;
    public WakeLock mWakeLock;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeSensors$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements AuthController.Callback {
        public /* synthetic */ DozeSensors this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            if (i == 2) {
                updateUdfpsEnrolled();
            }
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            if (i == 2) {
                updateUdfpsEnrolled();
            }
        }

        public final void updateUdfpsEnrolled() {
            DozeSensors dozeSensors = this.this$0;
            SelectedUserInteractor selectedUserInteractor = dozeSensors.mSelectedUserInteractor;
            int selectedUserId = selectedUserInteractor.getSelectedUserId();
            AuthController authController = dozeSensors.mAuthController;
            dozeSensors.mUdfpsEnrolled = authController.isUdfpsEnrolled(selectedUserId);
            dozeSensors.mOpticalUdfpsEnrolled = authController.isOpticalUdfpsEnrolled(selectedUserId);
            for (TriggerSensor triggerSensor : dozeSensors.mTriggerSensors) {
                int i = triggerSensor.mPulseReason;
                if (11 == i) {
                    z = dozeSensors.mUdfpsEnrolled && dozeSensors.mConfig.quickPickupSensorEnabled(selectedUserInteractor.getSelectedUserId());
                    if (triggerSensor.mConfigured != z) {
                        triggerSensor.mConfigured = z;
                        triggerSensor.updateListening();
                    }
                } else if (10 == i) {
                    if (!dozeSensors.mUdfpsEnrolled || (!dozeSensors.mConfig.alwaysOnEnabled(selectedUserInteractor.getSelectedUserId()) && !dozeSensors.mScreenOffUdfpsEnabled)) {
                        z = false;
                    }
                    if (triggerSensor.mConfigured != z) {
                        triggerSensor.mConfigured = z;
                        triggerSensor.updateListening();
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DozeSensorsUiEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ DozeSensorsUiEvent[] $VALUES;
        public static final DozeSensorsUiEvent ACTION_AMBIENT_GESTURE_PICKUP;
        private int mId;

        /* JADX INFO: Fake field, exist only in values array */
        DozeSensorsUiEvent EF0;

        static {
            DozeSensorsUiEvent dozeSensorsUiEvent = new DozeSensorsUiEvent("ACTION_AMBIENT_GESTURE_PICKUP", 0);
            dozeSensorsUiEvent.mId = 459;
            VarHandle.storeStoreFence();
            ACTION_AMBIENT_GESTURE_PICKUP = dozeSensorsUiEvent;
            $VALUES = new DozeSensorsUiEvent[]{dozeSensorsUiEvent};
        }

        public static DozeSensorsUiEvent valueOf(String str) {
            return (DozeSensorsUiEvent) Enum.valueOf(DozeSensorsUiEvent.class, str);
        }

        public static DozeSensorsUiEvent[] values() {
            return (DozeSensorsUiEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class PluginSensor extends TriggerSensor implements SensorManagerPlugin.SensorEventListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final long mDebounce;
        public final SensorManagerPlugin.Sensor mPluginSensor;

        public PluginSensor(SensorManagerPlugin.Sensor sensor, String str, boolean z, int i, long j) {
            super(DozeSensors.this, null, str, z, i, false, false, true);
            this.mPluginSensor = sensor;
            this.mDebounce = j;
        }

        @Override // com.android.systemui.plugins.SensorManagerPlugin.SensorEventListener
        public final void onSensorChanged(SensorManagerPlugin.SensorEvent sensorEvent) {
            DozeLog dozeLog = DozeSensors.this.mDozeLog;
            int i = this.mPulseReason;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda3(4), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            DozeSensors dozeSensors = DozeSensors.this;
            Handler handler = dozeSensors.mHandler;
            WakeLock wakeLock = dozeSensors.mWakeLock;
            DozeSensors$PluginSensor$$ExternalSyntheticLambda0 dozeSensors$PluginSensor$$ExternalSyntheticLambda0 = new DozeSensors$PluginSensor$$ExternalSyntheticLambda0();
            dozeSensors$PluginSensor$$ExternalSyntheticLambda0.f$0 = this;
            dozeSensors$PluginSensor$$ExternalSyntheticLambda0.f$1 = sensorEvent;
            VarHandle.storeStoreFence();
            handler.post(wakeLock.wrap(dozeSensors$PluginSensor$$ExternalSyntheticLambda0));
        }

        @Override // com.android.systemui.doze.DozeSensors.TriggerSensor
        public final String toString() {
            return "{mRegistered=" + this.mRegistered + ", mRequested=" + this.mRequested + ", mDisabled=false, mConfigured=" + this.mConfigured + ", mIgnoresSetting=false, mSensor=" + this.mPluginSensor + "}";
        }

        @Override // com.android.systemui.doze.DozeSensors.TriggerSensor
        public final void updateListening() {
            if (this.mConfigured) {
                AsyncSensorManager asyncSensorManager = DozeSensors.this.mSensorManager;
                if (!this.mRequested || !enabledBySetting() || this.mRegistered) {
                    if (this.mRegistered) {
                        SensorManagerPlugin.Sensor sensor = this.mPluginSensor;
                        ExecutorImpl executorImpl = asyncSensorManager.mExecutor;
                        AsyncSensorManager$$ExternalSyntheticLambda7 asyncSensorManager$$ExternalSyntheticLambda7 = new AsyncSensorManager$$ExternalSyntheticLambda7(0);
                        asyncSensorManager$$ExternalSyntheticLambda7.f$0 = asyncSensorManager;
                        asyncSensorManager$$ExternalSyntheticLambda7.f$1 = sensor;
                        asyncSensorManager$$ExternalSyntheticLambda7.f$2 = this;
                        VarHandle.storeStoreFence();
                        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda7);
                        this.mRegistered = false;
                        DozeSensors.this.mDozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "unregister plugin sensor", null);
                        return;
                    }
                    return;
                }
                SensorManagerPlugin.Sensor sensor2 = this.mPluginSensor;
                int i = 1;
                if (asyncSensorManager.mPlugins.isEmpty()) {
                    Log.w("AsyncSensorManager", "No plugins registered");
                } else {
                    ExecutorImpl executorImpl2 = asyncSensorManager.mExecutor;
                    AsyncSensorManager$$ExternalSyntheticLambda7 asyncSensorManager$$ExternalSyntheticLambda72 = new AsyncSensorManager$$ExternalSyntheticLambda7(i);
                    asyncSensorManager$$ExternalSyntheticLambda72.f$0 = asyncSensorManager;
                    asyncSensorManager$$ExternalSyntheticLambda72.f$1 = sensor2;
                    asyncSensorManager$$ExternalSyntheticLambda72.f$2 = this;
                    VarHandle.storeStoreFence();
                    executorImpl2.execute(asyncSensorManager$$ExternalSyntheticLambda72);
                }
                this.mRegistered = true;
                DozeSensors.this.mDozeLog.mLogger.buffer.log("DozeLog", LogLevel.DEBUG, "register plugin sensor", null);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class TriggerSensor extends TriggerEventListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public boolean mConfigured;
        public final boolean mImmediatelyReRegister;
        public final boolean mPerformsProxCheck;
        public int mPosture;
        public final int mPulseReason;
        public boolean mRegistered;
        public final boolean mReportsTouchCoordinates;
        public boolean mRequested;
        public final boolean mRequiresProx;
        public final boolean mRequiresTouchscreen;
        public final Sensor[] mSensors;
        public final String mSetting;
        public final boolean mSettingDefault;

        public TriggerSensor(DozeSensors dozeSensors, Sensor sensor, String str, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this(dozeSensors, sensor, str, true, z, i, z2, z3, false, z4, true);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final boolean enabledBySetting() {
            DozeSensors dozeSensors = DozeSensors.this;
            if (!dozeSensors.mConfig.enabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId())) {
                return false;
            }
            if (TextUtils.isEmpty(this.mSetting)) {
                return true;
            }
            DozeSensors dozeSensors2 = DozeSensors.this;
            return dozeSensors2.mSecureSettings.getIntForUser(this.mSettingDefault ? 1 : 0, this.mSetting, dozeSensors2.mSelectedUserInteractor.getSelectedUserId()) != 0;
        }

        @Override // android.hardware.TriggerEventListener
        public final void onTrigger(TriggerEvent triggerEvent) {
            Sensor sensor = this.mSensors[this.mPosture];
            DozeLog dozeLog = DozeSensors.this.mDozeLog;
            int i = this.mPulseReason;
            LogBuffer logBuffer = dozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda3(4), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            DozeSensors dozeSensors = DozeSensors.this;
            Handler handler = dozeSensors.mHandler;
            WakeLock wakeLock = dozeSensors.mWakeLock;
            DozeSensors$TriggerSensor$$ExternalSyntheticLambda0 dozeSensors$TriggerSensor$$ExternalSyntheticLambda0 = new DozeSensors$TriggerSensor$$ExternalSyntheticLambda0();
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$0 = this;
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$1 = sensor;
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$2 = triggerEvent;
            VarHandle.storeStoreFence();
            handler.post(wakeLock.wrap(dozeSensors$TriggerSensor$$ExternalSyntheticLambda0));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{mRegistered=");
            sb.append(this.mRegistered);
            sb.append(", mRequested=");
            sb.append(this.mRequested);
            sb.append(", mDisabled=false, mConfigured=");
            sb.append(this.mConfigured);
            sb.append(", mIgnoresSetting=false, mSensors=");
            sb.append(Arrays.toString(this.mSensors));
            if (this.mSensors.length > 2) {
                sb.append(", mPosture=");
                sb.append(DevicePostureController.devicePostureToString(DozeSensors.this.mDevicePosture));
            }
            sb.append("}");
            return sb.toString();
        }

        public void updateListening() {
            Sensor sensor = this.mSensors[this.mPosture];
            if (!this.mConfigured || sensor == null) {
                return;
            }
            if (!this.mRequested || !enabledBySetting()) {
                if (this.mRegistered) {
                    boolean zCancelTriggerSensor = DozeSensors.this.mSensorManager.cancelTriggerSensor(this, sensor);
                    DozeLog dozeLog = DozeSensors.this.mDozeLog;
                    String string = sensor.toString();
                    LogBuffer logBuffer = dozeLog.mLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(19), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = string;
                    logMessageImpl.bool1 = zCancelTriggerSensor;
                    logBuffer.commit(logMessageObtain);
                    this.mRegistered = false;
                    return;
                }
                return;
            }
            if (this.mRegistered) {
                DozeLog dozeLog2 = DozeSensors.this.mDozeLog;
                String string2 = sensor.toString();
                LogBuffer logBuffer2 = dozeLog2.mLogger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda0(26), null);
                ((LogMessageImpl) logMessageObtain2).str1 = string2;
                logBuffer2.commit(logMessageObtain2);
                return;
            }
            this.mRegistered = DozeSensors.this.mSensorManager.requestTriggerSensor(this, sensor);
            DozeLog dozeLog3 = DozeSensors.this.mDozeLog;
            String string3 = sensor.toString();
            boolean z = this.mRegistered;
            LogBuffer logBuffer3 = dozeLog3.mLogger.buffer;
            LogMessage logMessageObtain3 = logBuffer3.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(25), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain3;
            logMessageImpl2.str1 = string3;
            logMessageImpl2.bool1 = z;
            logBuffer3.commit(logMessageObtain3);
        }

        public TriggerSensor(DozeSensors dozeSensors, Sensor sensor, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
            this(new Sensor[]{sensor}, str, z, z2, i, z3, z4, z5, z6, z7, 0);
        }

        public TriggerSensor(Sensor[] sensorArr, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2) {
            this.mSensors = sensorArr;
            this.mSetting = str;
            this.mSettingDefault = z;
            this.mConfigured = z2;
            this.mPulseReason = i;
            this.mReportsTouchCoordinates = z3;
            this.mRequiresTouchscreen = z4;
            this.mRequiresProx = z5;
            this.mPerformsProxCheck = z6;
            this.mPosture = i2;
            this.mImmediatelyReRegister = z7;
        }
    }

    public static Sensor findSensor(SensorManager sensorManager, String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        boolean zIsEmpty2 = TextUtils.isEmpty(str);
        if (zIsEmpty && zIsEmpty2) {
            return null;
        }
        for (Sensor sensor : sensorManager.getSensorList(-1)) {
            if (zIsEmpty || str2.equals(sensor.getName())) {
                if (zIsEmpty2 || str.equals(sensor.getStringType())) {
                    return sensor;
                }
            }
        }
        return null;
    }

    public final void setProxListening(boolean z) {
        ProximitySensorImpl proximitySensorImpl = (ProximitySensorImpl) this.mProximitySensor;
        if (proximitySensorImpl.mRegistered && z) {
            proximitySensorImpl.alertListeners();
        } else if (z) {
            proximitySensorImpl.resume();
        } else {
            proximitySensorImpl.pause();
        }
    }

    public final void updateListening() {
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        boolean z = false;
        for (TriggerSensor triggerSensor : this.mTriggerSensors) {
            boolean z2 = this.mListening && (!triggerSensor.mRequiresTouchscreen || this.mListeningTouchScreenSensors) && (!triggerSensor.mRequiresProx || this.mListeningProxSensors);
            if (!this.mListeningAodOnlySensors && "doze_pulse_on_auth".equals(triggerSensor.mSetting) && this.mConfig.alwaysOnEnabled(selectedUserInteractor.getSelectedUserId()) && !this.mConfig.screenOffUdfpsEnabled(selectedUserInteractor.getSelectedUserId())) {
                z2 = false;
            }
            if (triggerSensor.mRequested != z2) {
                triggerSensor.mRequested = z2;
                triggerSensor.updateListening();
            }
            if (z2) {
                z = true;
            }
        }
        if (!z) {
            this.mSecureSettings.unregisterContentObserverAsync(this.mSettingsObserver);
        } else if (!this.mSettingRegistered) {
            for (TriggerSensor triggerSensor2 : this.mTriggerSensors) {
                if (triggerSensor2.mConfigured && !TextUtils.isEmpty(triggerSensor2.mSetting)) {
                    DozeSensors dozeSensors = DozeSensors.this;
                    dozeSensors.mSecureSettings.registerContentObserverForUserAsync(triggerSensor2.mSetting, dozeSensors.mSettingsObserver);
                }
            }
        }
        this.mSettingRegistered = z;
    }
}
