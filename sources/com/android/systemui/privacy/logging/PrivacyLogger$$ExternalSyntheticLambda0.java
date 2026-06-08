package com.android.systemui.privacy.logging;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PrivacyLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PrivacyLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Start privacy dashboard from dialog";
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Perm group usage: ", logMessage.getStr1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Retrieved list to process: ", logMessage.getStr1());
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Profiles changed: ", logMessage.getStr1());
            case 4:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Label not found for: ", logMessage.getStr1());
            case 5:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Start settings activity from dialog for packageName=", logMessage.getStr1(), ", userId=", " ");
            case 6:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "Location Op: ", str1, "(", ") importance=");
                sbM791m.append(int2);
                sbM791m.append(" isFg=");
                sbM791m.append(bool1);
                sbM791m.append(" isSystem=");
                sbM791m.append(bool2);
                return sbM791m.toString();
            case 7:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                int int22 = logMessage.getInt2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "App Op: ", " for ", str12, "(");
                sbM.append(int22);
                sbM.append("), active=");
                sbM.append(bool12);
                return sbM.toString();
            case 8:
                return "Trying to show an empty dialog";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                boolean bool13 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("Status bar icons visible: camera=", ", microphone=", ", location=", bool13, bool22);
                sbM2.append(bool3);
                return sbM2.toString();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "Privacy dialog dismissed";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Privacy dialog shown. Contents: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Close app from dialog for packageName=", logMessage.getStr1(), ", userId=");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Updating items scheduled for ", logMessage.getStr1());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Holding items: ", logMessage.getStr1());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Chip visible: ", logMessage.getBool1());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Privacy dialog shown. Contents: ", logMessage.getStr1());
        }
    }
}
