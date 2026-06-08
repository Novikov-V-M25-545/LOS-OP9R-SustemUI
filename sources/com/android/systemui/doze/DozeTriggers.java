package com.android.systemui.doze;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.Sensor;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.text.format.Formatter;
import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeSensors;
import com.android.systemui.doze.DozeSensors.PluginSensor;
import com.android.systemui.doze.DozeSensors.TriggerSensor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.SensorManagerPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.CopyOnLoopListenerSet;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.sensors.ProximityCheck;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeTriggers implements DozeMachine.Part {
    public static boolean sWakeDisplaySensorState;
    public final boolean mAllowPulseTriggers;
    public DozeTriggers$$ExternalSyntheticLambda6 mAodInterruptRunnable;
    public final AuthController mAuthController;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final TriggerReceiver mBroadcastReceiver = new TriggerReceiver();
    public final AmbientDisplayConfiguration mConfig;
    public final Context mContext;
    public final DockManager mDockManager;
    public final DozeServiceHost mDozeHost;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public final DozeSensors mDozeSensors;
    public final AnonymousClass2 mHostCallback;
    public boolean mInAod;
    public final KeyguardStateController mKeyguardStateController;
    public DozeMachine mMachine;
    public long mNotificationPulseTime;
    public final ProximityCheck mProxCheck;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WakeLock mWakeLock;
    public boolean mWantProxSensor;
    public boolean mWantSensors;
    public boolean mWantTouchScreenSensors;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeTriggers$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ DozeTriggers this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            for (DozeSensors.TriggerSensor triggerSensor : this.this$0.mDozeSensors.mTriggerSensors) {
                triggerSensor.updateListening();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeTriggers$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DozeHost$Callback {
        public /* synthetic */ DozeTriggers this$0;

        @Override // com.android.systemui.doze.DozeHost$Callback
        public final void onNotificationAlerted(DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2) {
            DozeTriggers dozeTriggers = this.this$0;
            DozeLog dozeLog = dozeTriggers.mDozeLog;
            if (DozeMachine.DEBUG) {
                Log.d("DozeTriggers", "requestNotificationPulse");
            }
            if (!DozeTriggers.sWakeDisplaySensorState) {
                Log.d("DozeTriggers", "Wake display false. Pulse denied.");
                dozeServiceHost$$ExternalSyntheticLambda2.run();
                dozeLog.tracePulseDropped("wakeDisplaySensor");
                return;
            }
            dozeTriggers.mNotificationPulseTime = SystemClock.elapsedRealtime();
            if (!dozeTriggers.mConfig.pulseOnNotificationEnabled(dozeTriggers.mSelectedUserInteractor.getSelectedUserId())) {
                dozeServiceHost$$ExternalSyntheticLambda2.run();
                dozeLog.tracePulseDropped("pulseOnNotificationsDisabled");
            } else {
                if (dozeTriggers.mDozeHost.mAlwaysOnSuppressed) {
                    dozeServiceHost$$ExternalSyntheticLambda2.run();
                    dozeLog.tracePulseDropped("dozeSuppressed");
                    return;
                }
                dozeTriggers.requestPulse(1, false, dozeServiceHost$$ExternalSyntheticLambda2);
                LogBuffer logBuffer = dozeLog.mLogger.buffer;
                logBuffer.commit(logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda3(2), null));
                dozeLog.mNotificationPulseStats.mCount++;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum DozingUpdateUiEvent implements UiEventLogger.UiEventEnum {
        DOZING_UPDATE_NOTIFICATION(433),
        DOZING_UPDATE_SIGMOTION(434),
        DOZING_UPDATE_SENSOR_PICKUP(435),
        DOZING_UPDATE_SENSOR_DOUBLE_TAP(436),
        DOZING_UPDATE_SENSOR_LONG_SQUEEZE(437),
        DOZING_UPDATE_DOCKING(438),
        DOZING_UPDATE_SENSOR_WAKEUP(439),
        DOZING_UPDATE_SENSOR_WAKE_LOCKSCREEN(440),
        DOZING_UPDATE_SENSOR_TAP(441),
        DOZING_UPDATE_AUTH_TRIGGERED(657),
        DOZING_UPDATE_QUICK_PICKUP(708),
        DOZING_UPDATE_WAKE_TIMEOUT(794),
        DOZING_UPDATE_MINMODE(2221);

        private final int mId;

        DozingUpdateUiEvent(int i) {
            this.mId = i;
        }

        public static DozingUpdateUiEvent fromReason(int i) {
            switch (i) {
                case 1:
                    return DOZING_UPDATE_NOTIFICATION;
                case 2:
                    return DOZING_UPDATE_SIGMOTION;
                case 3:
                    return DOZING_UPDATE_SENSOR_PICKUP;
                case 4:
                    return DOZING_UPDATE_SENSOR_DOUBLE_TAP;
                case 5:
                    return DOZING_UPDATE_SENSOR_LONG_SQUEEZE;
                case 6:
                    return DOZING_UPDATE_DOCKING;
                case 7:
                    return DOZING_UPDATE_SENSOR_WAKEUP;
                case 8:
                    return DOZING_UPDATE_SENSOR_WAKE_LOCKSCREEN;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    return DOZING_UPDATE_SENSOR_TAP;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    return DOZING_UPDATE_AUTH_TRIGGERED;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    return DOZING_UPDATE_QUICK_PICKUP;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                default:
                    return null;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    return DOZING_UPDATE_MINMODE;
            }
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TriggerReceiver extends BroadcastReceiver {
        public boolean mRegistered;

        public TriggerReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("com.android.systemui.doze.pulse".equals(intent.getAction())) {
                if (DozeMachine.DEBUG) {
                    Log.d("DozeTriggers", "Received pulse intent");
                }
                DozeTriggers.this.requestPulse(0, false, null);
            }
        }
    }

    static {
        boolean z = DozeService.DEBUG;
        sWakeDisplaySensorState = true;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [com.android.systemui.doze.DozeSensors$1] */
    public DozeTriggers(Context context, DozeServiceHost dozeServiceHost, AmbientDisplayConfiguration ambientDisplayConfiguration, DozeParameters dozeParameters, AsyncSensorManager asyncSensorManager, WakeLock wakeLock, DockManager dockManager, ProximitySensor proximitySensor, ProximityCheck proximityCheck, DozeLog dozeLog, BroadcastDispatcher broadcastDispatcher, SecureSettings secureSettings, AuthController authController, UiEventLogger uiEventLogger, SessionTracker sessionTracker, KeyguardStateController keyguardStateController, DevicePostureController devicePostureController, UserTracker userTracker, SelectedUserInteractor selectedUserInteractor) {
        boolean z;
        int i;
        DozeSensors.TriggerSensor triggerSensor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHostCallback = anonymousClass2;
        this.mContext = context;
        this.mDozeHost = dozeServiceHost;
        this.mConfig = ambientDisplayConfiguration;
        this.mDozeParameters = dozeParameters;
        this.mWakeLock = wakeLock;
        this.mAllowPulseTriggers = true;
        this.mSessionTracker = sessionTracker;
        Resources resources = context.getResources();
        DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = new DozeTriggers$$ExternalSyntheticLambda2();
        dozeTriggers$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        DozeTriggers$$ExternalSyntheticLambda3 dozeTriggers$$ExternalSyntheticLambda3 = new DozeTriggers$$ExternalSyntheticLambda3(0);
        dozeTriggers$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        final DozeSensors dozeSensors = new DozeSensors();
        Handler handler = new Handler();
        dozeSensors.mHandler = handler;
        dozeSensors.mSettingsObserver = new ContentObserver(handler) { // from class: com.android.systemui.doze.DozeSensors.1
            public AnonymousClass1(Handler handler2) {
                super(handler2);
            }

            public final void onChange(boolean z2, Collection collection, int i2, int i3) {
                if (i3 != DozeSensors.this.mSelectedUserInteractor.getSelectedUserId()) {
                    return;
                }
                for (TriggerSensor triggerSensor2 : DozeSensors.this.mTriggerSensors) {
                    triggerSensor2.updateListening();
                }
            }
        };
        DozeSensors$$ExternalSyntheticLambda0 dozeSensors$$ExternalSyntheticLambda0 = new DozeSensors$$ExternalSyntheticLambda0();
        dozeSensors$$ExternalSyntheticLambda0.f$0 = dozeSensors;
        VarHandle.storeStoreFence();
        dozeSensors.mDevicePostureCallback = dozeSensors$$ExternalSyntheticLambda0;
        DozeSensors.AnonymousClass2 anonymousClass22 = new DozeSensors.AnonymousClass2();
        anonymousClass22.this$0 = dozeSensors;
        VarHandle.storeStoreFence();
        dozeSensors.mAuthControllerCallback = anonymousClass22;
        dozeSensors.mSensorManager = asyncSensorManager;
        dozeSensors.mConfig = ambientDisplayConfiguration;
        dozeSensors.mWakeLock = wakeLock;
        dozeSensors.mProxCallback = dozeTriggers$$ExternalSyntheticLambda3;
        dozeSensors.mSecureSettings = secureSettings;
        dozeSensors.mSensorCallback = dozeTriggers$$ExternalSyntheticLambda2;
        dozeSensors.mDozeLog = dozeLog;
        dozeSensors.mProximitySensor = proximitySensor;
        ((ProximitySensorImpl) proximitySensor).setTag("DozeSensors");
        boolean z2 = SystemProperties.getBoolean("doze.prox.selectively_register", dozeParameters.mResources.getBoolean(R.bool.doze_selectively_register_prox));
        dozeSensors.mSelectivelyRegisterProxSensors = z2;
        dozeSensors.mListeningProxSensors = !z2;
        dozeSensors.mSelectedUserInteractor = selectedUserInteractor;
        dozeSensors.mScreenOffUdfpsEnabled = ambientDisplayConfiguration.screenOffUdfpsEnabled(selectedUserInteractor.getSelectedUserId());
        dozeSensors.mDevicePostureController = devicePostureController;
        dozeSensors.mDevicePosture = ((DevicePostureControllerImpl) devicePostureController).getDevicePosture();
        dozeSensors.mAuthController = authController;
        dozeSensors.mUdfpsEnrolled = authController.isUdfpsEnrolled(selectedUserInteractor.getSelectedUserId());
        dozeSensors.mOpticalUdfpsEnrolled = authController.isOpticalUdfpsEnrolled(selectedUserInteractor.getSelectedUserId());
        authController.addCallback(anonymousClass22);
        DozeSensors.TriggerSensor triggerSensor2 = new DozeSensors.TriggerSensor(dozeSensors, asyncSensorManager.getDefaultSensor(17), null, SystemProperties.getBoolean("doze.pulse.sigmotion", dozeParameters.mResources.getBoolean(R.bool.doze_pulse_on_significant_motion)), 2, false, false, true);
        DozeSensors.TriggerSensor triggerSensor3 = new DozeSensors.TriggerSensor(dozeSensors, asyncSensorManager.getDefaultSensor(25), "doze_pulse_on_pick_up", resources.getBoolean(android.R.bool.config_dreamsDisabledByAmbientModeSuppressionConfig), ambientDisplayConfiguration.dozePickupSensorAvailable(), 3, false, false, false, true, true);
        DozeSensors.TriggerSensor triggerSensor4 = new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(asyncSensorManager, ambientDisplayConfiguration.doubleTapSensorType(), null), "doze_pulse_on_double_tap", true, 4, dozeParameters.mResources.getBoolean(R.bool.doze_double_tap_reports_touch_coordinates), true, !dozeParameters.mResources.getBoolean(R.bool.doze_double_tap_proximity_check));
        String[] strArrTapSensorTypeMapping = ambientDisplayConfiguration.tapSensorTypeMapping();
        Sensor[] sensorArr = new Sensor[5];
        HashMap map = new HashMap();
        int i2 = 0;
        while (i2 < strArrTapSensorTypeMapping.length) {
            String str = strArrTapSensorTypeMapping[i2];
            if (map.containsKey(str)) {
                i = i2;
                triggerSensor = triggerSensor2;
            } else {
                i = i2;
                triggerSensor = triggerSensor2;
                map.put(str, DozeSensors.findSensor(dozeSensors.mSensorManager, str, null));
            }
            sensorArr[i] = (Sensor) map.get(str);
            i2 = i + 1;
            triggerSensor2 = triggerSensor;
        }
        DozeSensors.TriggerSensor triggerSensor5 = triggerSensor2;
        int i3 = dozeSensors.mDevicePosture;
        int[] intArray = dozeParameters.mResources.getIntArray(R.array.doze_single_tap_uses_prox_posture_mapping);
        boolean z3 = dozeParameters.mResources.getBoolean(R.bool.doze_single_tap_uses_prox);
        if (i3 < intArray.length) {
            z = intArray[i3] != 0;
        } else {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i3, "Unsupported doze posture ", "DozeParameters");
            z = z3;
        }
        dozeSensors.mTriggerSensors = new DozeSensors.TriggerSensor[]{triggerSensor5, triggerSensor3, triggerSensor4, dozeSensors.new TriggerSensor(sensorArr, "doze_tap_gesture", true, true, 9, true, true, z, true, false, dozeSensors.mDevicePosture), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.longPressSensorType(), null), "doze_pulse_on_long_press", false, true, 5, true, true, dozeParameters.mResources.getBoolean(R.bool.doze_long_press_uses_prox), !dozeParameters.mResources.getBoolean(R.bool.doze_long_press_proximity_check), true), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.udfpsLongPressSensorType(), null), "doze_pulse_on_auth", true, dozeSensors.mUdfpsEnrolled && (dozeSensors.mConfig.alwaysOnEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()) || dozeSensors.mScreenOffUdfpsEnabled), 10, true, true, dozeParameters.mResources.getBoolean(R.bool.doze_long_press_uses_prox), !dozeParameters.mResources.getBoolean(R.bool.doze_long_press_proximity_check), false), dozeSensors.new PluginSensor(new SensorManagerPlugin.Sensor(2), "doze_wake_display_gesture", dozeSensors.mConfig.wakeScreenGestureAvailable() && dozeSensors.mConfig.alwaysOnEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()), 7, 0L), dozeSensors.new PluginSensor(new SensorManagerPlugin.Sensor(1), "doze_wake_screen_gesture", dozeSensors.mConfig.wakeScreenGestureAvailable(), 8, dozeSensors.mConfig.getWakeLockScreenDebounce()), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.quickPickupSensorType(), null), "doze_quick_pickup_gesture", true, dozeSensors.mUdfpsEnrolled && dozeSensors.mConfig.quickPickupSensorEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()), 11, false, false, false, true, true)};
        if (resources.getBoolean(R.bool.doze_proximity_sensor_supported)) {
            dozeSensors.setProxListening(false);
            ProximitySensor proximitySensor2 = dozeSensors.mProximitySensor;
            DozeSensors$$ExternalSyntheticLambda1 dozeSensors$$ExternalSyntheticLambda1 = new DozeSensors$$ExternalSyntheticLambda1();
            dozeSensors$$ExternalSyntheticLambda1.f$0 = dozeSensors;
            VarHandle.storeStoreFence();
            proximitySensor2.register(dozeSensors$$ExternalSyntheticLambda1);
        }
        ((DevicePostureControllerImpl) dozeSensors.mDevicePostureController).addCallback(dozeSensors.mDevicePostureCallback);
        VarHandle.storeStoreFence();
        this.mDozeSensors = dozeSensors;
        this.mDockManager = dockManager;
        this.mProxCheck = proximityCheck;
        this.mDozeLog = dozeLog;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mAuthController = authController;
        this.mUiEventLogger = uiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mUserTracker = userTracker;
        this.mSelectedUserInteractor = selectedUserInteractor;
    }

    public static boolean canPulse(DozeMachine.State state, boolean z) {
        return state == DozeMachine.State.DOZE || state == DozeMachine.State.DOZE_AOD || state == DozeMachine.State.DOZE_AOD_DOCKED || state == DozeMachine.State.DOZE_AOD_MINMODE || ((state == DozeMachine.State.DOZE_AOD_PAUSED || state == DozeMachine.State.DOZE_AOD_PAUSING) && z);
    }

    public static void runIfNotNull(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void destroy() {
        DozeSensors dozeSensors = this.mDozeSensors;
        for (DozeSensors.TriggerSensor triggerSensor : dozeSensors.mTriggerSensors) {
            if (triggerSensor.mRequested) {
                triggerSensor.mRequested = false;
                triggerSensor.updateListening();
            }
        }
        dozeSensors.mProximitySensor.destroy();
        ((DevicePostureControllerImpl) dozeSensors.mDevicePostureController).removeCallback(dozeSensors.mDevicePostureCallback);
        dozeSensors.mAuthController.removeCallback(dozeSensors.mAuthControllerCallback);
        this.mProxCheck.mSensor.destroy();
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        printWriter.println(" mAodInterruptRunnable=" + this.mAodInterruptRunnable);
        printWriter.print(" notificationPulseTime=");
        printWriter.println(Formatter.formatShortElapsedTime(this.mContext, this.mNotificationPulseTime));
        printWriter.println(" DozeHost#isPulsePending=" + this.mDozeHost.mPulsePending);
        printWriter.println("DozeSensors:");
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.increaseIndent();
        StringBuilder sb = new StringBuilder("mListening=");
        DozeSensors dozeSensors = this.mDozeSensors;
        sb.append(dozeSensors.mListening);
        indentingPrintWriter.println(sb.toString());
        indentingPrintWriter.println("mDevicePosture=".concat(DevicePostureController.devicePostureToString(dozeSensors.mDevicePosture)));
        indentingPrintWriter.println("mListeningTouchScreenSensors=" + dozeSensors.mListeningTouchScreenSensors);
        indentingPrintWriter.println("mSelectivelyRegisterProxSensors=" + dozeSensors.mSelectivelyRegisterProxSensors);
        indentingPrintWriter.println("mListeningProxSensors=" + dozeSensors.mListeningProxSensors);
        indentingPrintWriter.println("mScreenOffUdfpsEnabled=" + dozeSensors.mScreenOffUdfpsEnabled);
        indentingPrintWriter.println("mUdfpsEnrolled=" + dozeSensors.mUdfpsEnrolled);
        indentingPrintWriter.println("mOpticalUdfpsEnrolled=" + dozeSensors.mOpticalUdfpsEnrolled);
        IndentingPrintWriter indentingPrintWriter2 = new IndentingPrintWriter(indentingPrintWriter);
        indentingPrintWriter2.increaseIndent();
        for (DozeSensors.TriggerSensor triggerSensor : dozeSensors.mTriggerSensors) {
            indentingPrintWriter2.println("Sensor: ".concat(triggerSensor.toString()));
        }
        indentingPrintWriter2.println("ProxSensor: " + dozeSensors.mProximitySensor.toString());
    }

    public final void gentleWakeUp(int i) {
        Optional optionalOfNullable = Optional.ofNullable(DozingUpdateUiEvent.fromReason(i));
        DozeTriggers$$ExternalSyntheticLambda3 dozeTriggers$$ExternalSyntheticLambda3 = new DozeTriggers$$ExternalSyntheticLambda3(3);
        dozeTriggers$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda3);
        if (this.mDozeParameters.getDisplayNeedsBlanking()) {
            this.mDozeHost.setAodDimmingScrim(1.0f);
        }
        this.mMachine.mDozeService.requestWakeUp(i);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void onScreenState(int i) {
        DozeSensors dozeSensors = this.mDozeSensors;
        ProximitySensorImpl proximitySensorImpl = (ProximitySensorImpl) dozeSensors.mProximitySensor;
        proximitySensorImpl.mSecondarySafe = proximitySensorImpl.mSecondaryThresholdSensor.isLoaded() && (i == 3 || i == 4 || i == 1);
        proximitySensorImpl.chooseSensor();
        boolean z = i == 3 || i == 4 || i == 1;
        dozeSensors.setProxListening(this.mWantProxSensor && z);
        boolean z2 = this.mWantSensors;
        boolean z3 = this.mWantTouchScreenSensors;
        boolean z4 = this.mInAod;
        boolean z5 = !dozeSensors.mSelectivelyRegisterProxSensors || z;
        if (dozeSensors.mListening != z2 || dozeSensors.mListeningTouchScreenSensors != z3 || dozeSensors.mListeningProxSensors != z5 || dozeSensors.mListeningAodOnlySensors != z4) {
            dozeSensors.mListening = z2;
            dozeSensors.mListeningTouchScreenSensors = z3;
            dozeSensors.mListeningProxSensors = z5;
            dozeSensors.mListeningAodOnlySensors = z4;
            dozeSensors.updateListening();
        }
        DozeTriggers$$ExternalSyntheticLambda6 dozeTriggers$$ExternalSyntheticLambda6 = this.mAodInterruptRunnable;
        if (dozeTriggers$$ExternalSyntheticLambda6 == null || i != 2) {
            return;
        }
        dozeTriggers$$ExternalSyntheticLambda6.run();
        this.mAodInterruptRunnable = null;
    }

    public void onSensor(int i, boolean z, float f, float f2, float[] fArr) {
        boolean z2 = i == 4;
        boolean z3 = i == 9;
        boolean z4 = i == 3;
        boolean z5 = i == 5;
        boolean z6 = i == 7;
        boolean z7 = i == 8;
        int i2 = 10;
        boolean z8 = i == 10;
        boolean z9 = i == 11;
        boolean z10 = z9 || ((z6 || z7) && fArr != null && fArr.length > 0 && fArr[0] != 0.0f);
        if (z6) {
            onWakeScreen(z10, this.mMachine.getState(), i);
        } else if (z5) {
            requestPulse(i, z, null);
        } else if (!z7 && !z9) {
            DozeTriggers$$ExternalSyntheticLambda1 dozeTriggers$$ExternalSyntheticLambda1 = new DozeTriggers$$ExternalSyntheticLambda1();
            dozeTriggers$$ExternalSyntheticLambda1.f$0 = this;
            dozeTriggers$$ExternalSyntheticLambda1.f$1 = i;
            dozeTriggers$$ExternalSyntheticLambda1.f$2 = z2;
            dozeTriggers$$ExternalSyntheticLambda1.f$3 = z3;
            dozeTriggers$$ExternalSyntheticLambda1.f$4 = f;
            dozeTriggers$$ExternalSyntheticLambda1.f$5 = f2;
            dozeTriggers$$ExternalSyntheticLambda1.f$6 = z4;
            dozeTriggers$$ExternalSyntheticLambda1.f$7 = z8;
            dozeTriggers$$ExternalSyntheticLambda1.f$8 = fArr;
            VarHandle.storeStoreFence();
            proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda1, z, i);
        } else if (z10) {
            requestPulse(i, z, null);
        }
        if (!z4 || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded) {
            return;
        }
        boolean z11 = SystemClock.elapsedRealtime() - this.mNotificationPulseTime < ((long) this.mDozeParameters.getInt(R.integer.doze_pickup_vibration_threshold, "doze.pickup.vibration.threshold"));
        DozeLog dozeLog = this.mDozeLog;
        LogBuffer logBuffer = dozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda0(i2), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z11;
        logBuffer.commit(logMessageObtain);
        (z11 ? dozeLog.mPickupPulseNearVibrationStats : dozeLog.mPickupPulseNotNearVibrationStats).mCount++;
    }

    public final void onWakeScreen(boolean z, DozeMachine.State state, int i) {
        LogBuffer logBuffer = this.mDozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.DEBUG, new DozeLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        sWakeDisplaySensorState = z;
        if (z) {
            DozeTriggers$$ExternalSyntheticLambda0 dozeTriggers$$ExternalSyntheticLambda0 = new DozeTriggers$$ExternalSyntheticLambda0();
            dozeTriggers$$ExternalSyntheticLambda0.f$0 = this;
            dozeTriggers$$ExternalSyntheticLambda0.f$1 = state;
            dozeTriggers$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda0, false, i);
            return;
        }
        boolean z2 = state == DozeMachine.State.DOZE_AOD_PAUSED;
        if (state == DozeMachine.State.DOZE_AOD_PAUSING || z2) {
            return;
        }
        this.mMachine.requestState(DozeMachine.State.DOZE);
        this.mUiEventLogger.log(DozingUpdateUiEvent.DOZING_UPDATE_WAKE_TIMEOUT);
    }

    public final void proximityCheckThenCall(Consumer consumer, boolean z, int i) {
        Boolean boolIsNear = ((ProximitySensorImpl) this.mDozeSensors.mProximitySensor).isNear();
        if (z) {
            consumer.accept(null);
            return;
        }
        if (boolIsNear != null) {
            consumer.accept(boolIsNear);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeTriggers$$ExternalSyntheticLambda8 dozeTriggers$$ExternalSyntheticLambda8 = new DozeTriggers$$ExternalSyntheticLambda8();
        dozeTriggers$$ExternalSyntheticLambda8.f$0 = this;
        dozeTriggers$$ExternalSyntheticLambda8.f$1 = jUptimeMillis;
        dozeTriggers$$ExternalSyntheticLambda8.f$2 = i;
        dozeTriggers$$ExternalSyntheticLambda8.f$3 = consumer;
        VarHandle.storeStoreFence();
        ProximityCheck proximityCheck = this.mProxCheck;
        if (((ProximitySensorImpl) proximityCheck.mSensor).mPrimaryThresholdSensor.isLoaded()) {
            proximityCheck.mCallbacks.add(dozeTriggers$$ExternalSyntheticLambda8);
            if (!proximityCheck.mRegistered.getAndSet(true)) {
                proximityCheck.mSensor.register(proximityCheck.mListener);
                proximityCheck.mDelayableExecutor.executeDelayed(proximityCheck, 500L);
            }
        } else {
            dozeTriggers$$ExternalSyntheticLambda8.accept(null);
        }
        this.mWakeLock.acquire("DozeTriggers");
    }

    public final void registerCallbacks$1() {
        TriggerReceiver triggerReceiver = this.mBroadcastReceiver;
        if (!triggerReceiver.mRegistered) {
            this.mBroadcastDispatcher.registerReceiver(triggerReceiver, new IntentFilter("com.android.systemui.doze.pulse"));
            triggerReceiver.mRegistered = true;
        }
        this.mDockManager.getClass();
        DozeServiceHost dozeServiceHost = this.mDozeHost;
        dozeServiceHost.getClass();
        Assert.isMainThread();
        CopyOnLoopListenerSet copyOnLoopListenerSet = dozeServiceHost.mCallbacks;
        ArrayList arrayList = copyOnLoopListenerSet.listeners;
        AnonymousClass2 anonymousClass2 = this.mHostCallback;
        if (!arrayList.contains(anonymousClass2)) {
            copyOnLoopListenerSet.listeners.add(anonymousClass2);
        }
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
    }

    public final void requestPulse(int i, boolean z, DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2) {
        Assert.isMainThread();
        DozeServiceHost dozeServiceHost = this.mDozeHost;
        dozeServiceHost.extendPulse(i);
        DozeMachine.State state = this.mMachine.getState();
        int i2 = 1;
        boolean z2 = state == DozeMachine.State.DOZE_PULSING_WITHOUT_UI || state == DozeMachine.State.DOZE_PULSING_AUTH_UI;
        DozeMachine.State state2 = DozeMachine.State.DOZE_PULSING;
        if ((state == state2 || z2) && i == 8) {
            this.mMachine.requestState(DozeMachine.State.DOZE_PULSING_BRIGHT);
            return;
        }
        if (state == state2 && i == 1) {
            return;
        }
        boolean z3 = this.mAllowPulseTriggers;
        if (!z3 || dozeServiceHost.mPulsePending || !canPulse(state, z)) {
            DozeLog dozeLog = this.mDozeLog;
            if (!z3) {
                dozeLog.tracePulseDropped("requestPulse - !mAllowPulseTriggers");
            } else if (dozeServiceHost.mPulsePending) {
                dozeLog.tracePulseDropped("requestPulse - pulsePending");
            } else if (!canPulse(state, z)) {
                dozeLog.tracePulseDropped(state, "requestPulse - dozeState cannot pulse");
            }
            runIfNotNull(dozeServiceHost$$ExternalSyntheticLambda2);
            return;
        }
        dozeServiceHost.mPulsePending = true;
        DozeTriggers$$ExternalSyntheticLambda4 dozeTriggers$$ExternalSyntheticLambda4 = new DozeTriggers$$ExternalSyntheticLambda4();
        dozeTriggers$$ExternalSyntheticLambda4.f$0 = this;
        dozeTriggers$$ExternalSyntheticLambda4.f$1 = dozeServiceHost$$ExternalSyntheticLambda2;
        dozeTriggers$$ExternalSyntheticLambda4.f$2 = state;
        dozeTriggers$$ExternalSyntheticLambda4.f$3 = z;
        dozeTriggers$$ExternalSyntheticLambda4.f$4 = i;
        VarHandle.storeStoreFence();
        proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda4, !SystemProperties.getBoolean("doze.pulse.proxcheck", this.mDozeParameters.mResources.getBoolean(R.bool.doze_proximity_check_before_pulse)) || z, i);
        Optional optionalOfNullable = Optional.ofNullable(DozingUpdateUiEvent.fromReason(i));
        DozeTriggers$$ExternalSyntheticLambda3 dozeTriggers$$ExternalSyntheticLambda3 = new DozeTriggers$$ExternalSyntheticLambda3(i2);
        dozeTriggers$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        if (state == DozeMachine.State.DOZE_SUSPEND_TRIGGERS && state2 != DozeMachine.State.FINISH && state2 != DozeMachine.State.UNINITIALIZED) {
            registerCallbacks$1();
        }
        int iOrdinal = state2.ordinal();
        DozeSensors dozeSensors = this.mDozeSensors;
        switch (iOrdinal) {
            case 1:
                this.mAodInterruptRunnable = null;
                sWakeDisplaySensorState = true;
                registerCallbacks$1();
                dozeSensors.getClass();
                dozeSensors.mDebounceFrom = SystemClock.uptimeMillis();
                break;
            case 2:
                this.mAodInterruptRunnable = null;
                this.mWantProxSensor = false;
                this.mWantSensors = true;
                this.mWantTouchScreenSensors = true;
                this.mInAod = false;
                break;
            case 3:
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                TriggerReceiver triggerReceiver = this.mBroadcastReceiver;
                if (triggerReceiver.mRegistered) {
                    this.mBroadcastDispatcher.unregisterReceiver(triggerReceiver);
                    triggerReceiver.mRegistered = false;
                }
                DozeServiceHost dozeServiceHost = this.mDozeHost;
                dozeServiceHost.getClass();
                Assert.isMainThread();
                dozeServiceHost.mCallbacks.remove(this.mHostCallback);
                this.mDockManager.getClass();
                ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mUserChangedCallback);
                if (dozeSensors.mListening || dozeSensors.mListeningTouchScreenSensors || dozeSensors.mListeningAodOnlySensors) {
                    dozeSensors.mListening = false;
                    dozeSensors.mListeningTouchScreenSensors = false;
                    dozeSensors.mListeningAodOnlySensors = false;
                    dozeSensors.updateListening();
                }
                dozeSensors.setProxListening(false);
                this.mWantSensors = false;
                this.mWantProxSensor = false;
                this.mWantTouchScreenSensors = false;
                this.mInAod = false;
                break;
            case 4:
                this.mAodInterruptRunnable = null;
                this.mWantProxSensor = true;
                this.mWantSensors = true;
                this.mWantTouchScreenSensors = true;
                this.mInAod = true;
                if (!sWakeDisplaySensorState) {
                    onWakeScreen(false, state2, 7);
                }
                break;
            case 6:
            case 7:
            case 8:
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                this.mWantProxSensor = true;
                this.mWantTouchScreenSensors = false;
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                dozeSensors.getClass();
                dozeSensors.mDebounceFrom = SystemClock.uptimeMillis();
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                this.mWantProxSensor = true;
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                this.mWantProxSensor = false;
                this.mWantTouchScreenSensors = false;
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                this.mWantProxSensor = false;
                this.mWantTouchScreenSensors = false;
                break;
        }
        boolean z = this.mWantSensors;
        boolean z2 = this.mWantTouchScreenSensors;
        boolean z3 = this.mInAod;
        if (dozeSensors.mListening == z && dozeSensors.mListeningTouchScreenSensors == z2 && dozeSensors.mListeningAodOnlySensors == z3) {
            return;
        }
        dozeSensors.mListening = z;
        dozeSensors.mListeningTouchScreenSensors = z2;
        dozeSensors.mListeningAodOnlySensors = z3;
        dozeSensors.updateListening();
    }
}
