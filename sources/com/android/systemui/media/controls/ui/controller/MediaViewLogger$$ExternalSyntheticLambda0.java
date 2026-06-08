package com.android.systemui.media.controls.ui.controller;

import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaViewLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "location (", str1, "): ", " -> ");
                sbM791m.append(int2);
                return sbM791m.toString();
            case 1:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Host (updateHostAttachment): ", " visible ", logMessage.getStr1());
            case 2:
                String str12 = logMessage.getStr1();
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                StringBuilder sbM791m2 = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int12, "size (", str12, "): ", " x ");
                sbM791m2.append(int22);
                return sbM791m2.toString();
            default:
                return "User visibility shade: " + logMessage.getBool1() + " media: " + logMessage.getBool2();
        }
    }
}
