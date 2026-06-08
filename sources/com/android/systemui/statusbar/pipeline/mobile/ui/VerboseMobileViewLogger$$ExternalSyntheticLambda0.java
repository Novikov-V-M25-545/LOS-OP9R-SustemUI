package com.android.systemui.statusbar.pipeline.mobile.ui;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VerboseMobileViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                boolean bool1 = logMessage.getBool1();
                long long2 = logMessage.getLong2();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int1, "Binder[subId=", ", viewId=", str1, "] received new signal icon (cellular): level=");
                sbM.append(int2);
                sbM.append(" numLevels=");
                sbM.append(long1);
                sbM.append(" showExclamation=");
                sbM.append(bool1);
                sbM.append(" packedDrawableLevel=");
                sbM.append(long2);
                sbM.append(" shouldRequestLayout=");
                sbM.append(bool2);
                return sbM.toString();
            case 1:
                return FixedIntInsets$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Binder[subId=", ", viewId=", logMessage.getStr1(), "] SignalDrawable used "), logMessage.getInt2(), " for drawable level");
            case 2:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "Binder[subId=", ", viewId=", str12, "] received visibility: ");
                sbM2.append(bool12);
                return sbM2.toString();
            case 3:
                int int13 = logMessage.getInt1();
                String str13 = logMessage.getStr1();
                String strM = logMessage.getBool1() ? SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt2(), "resId=") : "null";
                StringBuilder sbM3 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int13, "Binder[subId=", ", viewId=", str13, "] received new network type icon: ");
                sbM3.append(strM);
                return sbM3.toString();
            default:
                int int14 = logMessage.getInt1();
                String str14 = logMessage.getStr1();
                int int22 = logMessage.getInt2();
                StringBuilder sbM4 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int14, "Binder[subId=", ", viewId=", str14, "] received new signal icon (satellite): level=");
                sbM4.append(int22);
                return sbM4.toString();
        }
    }
}
