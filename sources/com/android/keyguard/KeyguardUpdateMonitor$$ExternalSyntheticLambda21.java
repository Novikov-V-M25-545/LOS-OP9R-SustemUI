package com.android.keyguard;

import android.telephony.SubscriptionInfo;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.SimLogger;
import com.android.keyguard.logging.SimLogger$$ExternalSyntheticLambda0;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.util.Assert;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda21 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
                BatteryStatus batteryStatus = (BatteryStatus) this.f$1;
                if (keyguardUpdateMonitor.mBatteryStatus == null) {
                    keyguardUpdateMonitor.handleBatteryUpdate(batteryStatus);
                    return;
                }
                return;
            case 1:
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.f$0;
                List<SubscriptionInfo> list = (List) this.f$1;
                int i = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                if (list.isEmpty()) {
                    SimLogger simLogger = keyguardUpdateMonitor2.mSimLogger;
                    simLogger.getClass();
                    simLogger.logBuffer.log("SimLog", LogLevel.VERBOSE, "onSubscriptionInfoChanged: list is null", null);
                } else {
                    for (SubscriptionInfo subscriptionInfo : list) {
                        LogBuffer logBuffer = keyguardUpdateMonitor2.mSimLogger.logBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("SimLog", LogLevel.DEBUG, new SimLogger$$ExternalSyntheticLambda0(5), null);
                        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(subscriptionInfo);
                        logBuffer.commit(logMessageObtain);
                    }
                }
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) list;
                    if (i2 >= arrayList2.size()) {
                        synchronized (keyguardUpdateMonitor2.mSimDataLockObject) {
                            try {
                                Iterator it = keyguardUpdateMonitor2.mSimDatasBySlotId.entrySet().iterator();
                                while (it.hasNext()) {
                                    KeyguardUpdateMonitor.SimData simData = (KeyguardUpdateMonitor.SimData) ((Map.Entry) it.next()).getValue();
                                    if (!hashSet.contains(Integer.valueOf(simData.subId))) {
                                        SimLogger simLogger2 = keyguardUpdateMonitor2.mSimLogger;
                                        int i3 = simData.subId;
                                        int i4 = simData.slotId;
                                        LogBuffer logBuffer2 = simLogger2.logBuffer;
                                        LogMessage logMessageObtain2 = logBuffer2.obtain("SimLog", LogLevel.INFO, new SimLogger$$ExternalSyntheticLambda0(6), null);
                                        ((LogMessageImpl) logMessageObtain2).int1 = i3;
                                        ((LogMessageImpl) logMessageObtain2).int2 = i4;
                                        logBuffer2.commit(logMessageObtain2);
                                        it.remove();
                                        for (int i5 = 0; i5 < keyguardUpdateMonitor2.mCallbacks.size(); i5++) {
                                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor2.mCallbacks.get(i5)).get();
                                            if (keyguardUpdateMonitorCallback != null) {
                                                keyguardUpdateMonitorCallback.onSimStateChanged(simData.subId, simData.slotId, simData.simState);
                                            }
                                        }
                                    }
                                }
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    KeyguardUpdateMonitor.SimData simData2 = (KeyguardUpdateMonitor.SimData) keyguardUpdateMonitor2.mSimDatasBySlotId.get(Integer.valueOf(((SubscriptionInfo) arrayList.get(i6)).getSimSlotIndex()));
                                    if (simData2 == null) {
                                        Log.w("KeyguardUpdateMonitor", "Null SimData for subscription: " + arrayList.get(i6));
                                    } else {
                                        for (int i7 = 0; i7 < keyguardUpdateMonitor2.mCallbacks.size(); i7++) {
                                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor2.mCallbacks.get(i7)).get();
                                            if (keyguardUpdateMonitorCallback2 != null) {
                                                keyguardUpdateMonitorCallback2.onSimStateChanged(simData2.subId, simData2.slotId, simData2.simState);
                                            }
                                        }
                                    }
                                }
                                keyguardUpdateMonitor2.callbacksRefreshCarrierInfo();
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return;
                    }
                    SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) arrayList2.get(i2);
                    hashSet.add(Integer.valueOf(subscriptionInfo2.getSubscriptionId()));
                    if (keyguardUpdateMonitor2.refreshSimState(subscriptionInfo2.getSubscriptionId(), subscriptionInfo2.getSimSlotIndex())) {
                        arrayList.add(subscriptionInfo2);
                    }
                    i2++;
                }
                break;
            default:
                KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.f$0;
                WeatherData weatherData = (WeatherData) this.f$1;
                int i8 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor3.getClass();
                Assert.isMainThread();
                for (int i9 = 0; i9 < keyguardUpdateMonitor3.mCallbacks.size(); i9++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback3 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor3.mCallbacks.get(i9)).get();
                    if (keyguardUpdateMonitorCallback3 != null) {
                        keyguardUpdateMonitorCallback3.onWeatherDataChanged(weatherData);
                    }
                }
                return;
        }
    }
}
