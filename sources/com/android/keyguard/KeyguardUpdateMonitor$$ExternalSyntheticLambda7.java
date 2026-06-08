package com.android.keyguard;

import android.os.BatteryManager;
import android.os.Trace;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.log.core.LogLevel;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor f$0;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int intProperty;
        int i = this.$r8$classId;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        switch (i) {
            case 0:
                KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = keyguardUpdateMonitor.mLogger;
                keyguardUpdateMonitorLogger.getClass();
                keyguardUpdateMonitorLogger.logBuffer.log("KeyguardUpdateMonitorLog", LogLevel.ERROR, "Fp cancellation not received, transitioning to STOPPED", null);
                boolean z = keyguardUpdateMonitor.mFingerprintRunningState == 3;
                keyguardUpdateMonitor.mFingerprintRunningState = 0;
                keyguardUpdateMonitor.mFingerprintDetectRunning = false;
                if (!z) {
                    keyguardUpdateMonitor.updateFingerprintListeningState(1);
                } else {
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                }
                break;
            case 1:
                BatteryManager batteryManager = (BatteryManager) keyguardUpdateMonitor.mContext.getSystemService(BatteryManager.class);
                if (batteryManager == null || (intProperty = batteryManager.getIntProperty(4)) < 0 || intProperty > 100) {
                    intProperty = -1;
                }
                BatteryStatus batteryStatus = new BatteryStatus();
                batteryStatus.status = 1;
                batteryStatus.level = intProperty;
                batteryStatus.plugged = 0;
                batteryStatus.chargingStatus = 1;
                batteryStatus.maxChargingWattage = 0;
                batteryStatus.present = true;
                batteryStatus.incompatibleCharger = Optional.empty();
                batteryStatus.health = 1;
                VarHandle.storeStoreFence();
                Executor executor = keyguardUpdateMonitor.mMainExecutor;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda21 keyguardUpdateMonitor$$ExternalSyntheticLambda21 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda21(0);
                keyguardUpdateMonitor$$ExternalSyntheticLambda21.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda21.f$1 = batteryStatus;
                VarHandle.storeStoreFence();
                executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda21);
                break;
            case 2:
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                int defaultSubscriptionId = SubscriptionManager.getDefaultSubscriptionId();
                ServiceState serviceStateForSubscriber = keyguardUpdateMonitor.mTelephonyManager.getServiceStateForSubscriber(defaultSubscriptionId);
                KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                anonymousClass13.sendMessage(anonymousClass13.obtainMessage(330, defaultSubscriptionId, 0, serviceStateForSubscriber));
                break;
            case 3:
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.getSubscriptionInfo(true);
                break;
            case 4:
                keyguardUpdateMonitor.mLogger.d("Retrying fingerprint listening after power pressed error.");
                keyguardUpdateMonitor.updateFingerprintListeningState(0);
                break;
            case 5:
                int i4 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                List subscriptionInfo = keyguardUpdateMonitor.getSubscriptionInfo(true);
                Executor executor2 = keyguardUpdateMonitor.mMainExecutor;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda21 keyguardUpdateMonitor$$ExternalSyntheticLambda212 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda21(1);
                keyguardUpdateMonitor$$ExternalSyntheticLambda212.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda212.f$1 = subscriptionInfo;
                VarHandle.storeStoreFence();
                executor2.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda212);
                break;
            case 6:
                int i5 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.getClass();
                Trace.beginSection("#startBiometricWatchdog");
                if (keyguardUpdateMonitor.mFpm != null) {
                    keyguardUpdateMonitor.mLogger.logBuffer.log("KeyguardUpdateMonitorLog", LogLevel.DEBUG, "Scheduling biometric watchdog for fingerprint", null);
                    keyguardUpdateMonitor.mFpm.scheduleWatchdog();
                }
                Trace.endSection();
                break;
            case 7:
                int i6 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            default:
                int i7 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
        }
    }
}
