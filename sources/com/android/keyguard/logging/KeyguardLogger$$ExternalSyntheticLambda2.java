package com.android.keyguard.logging;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardLogger$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardLogger$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(int1, int2, "Showing unlock ripple with center (x, y): (", ", ", "), context: ");
                sbM.append(str1);
                return sbM.toString();
            case 1:
                return logMessage.getStr1() + " msgId: " + logMessage.getStr2() + " msg: " + logMessage.getStr3();
            case 2:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                int int12 = logMessage.getInt1();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("refreshBatteryInfo isChargingOrFull:", " powerPluggedIn:", " batteryOverheated:", bool1, bool2);
                sbM2.append(bool3);
                sbM2.append(" batteryLevel:");
                sbM2.append(int12);
                return sbM2.toString();
            case 3:
                return TraceContextElement$$ExternalSyntheticOutline0.m("droppingFaceMessage message=", logMessage.getStr1(), " followUpMessage:", logMessage.getStr2());
            case 4:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Delay showing trustAgentError:", logMessage.getStr1(), ". fpEngaged:", logMessage.getBool1(), " faceRunning:"), logMessage.getBool2(), " ");
            case 5:
                return "Not showing unlock ripple: keyguardNotShowing: " + logMessage.getBool1() + ", unlockNotAllowed: " + logMessage.getBool2();
            case 6:
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                StringBuilder sbM3 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("updateDeviceEntryIndication animate:", " visible:", " dozing ", bool12, bool22);
                sbM3.append(bool32);
                return sbM3.toString();
            case 7:
                int int13 = logMessage.getInt1();
                boolean bool13 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                StringBuilder sbM4 = KeyguardLogger$$ExternalSyntheticOutline0.m("updateLockScreenUserLockedMsg userId=", int13, " userStorageUnlocked:", bool13, " encryptedOrLockdown:");
                sbM4.append(bool23);
                return sbM4.toString();
            case 8:
                return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": ", logMessage.getStr2());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updateBatteryIndication powerIndication:", logMessage.getStr1(), " pluggedIn:", logMessage.getBool1());
        }
    }
}
