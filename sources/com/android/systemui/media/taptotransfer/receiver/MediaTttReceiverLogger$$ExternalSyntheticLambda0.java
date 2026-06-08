package com.android.systemui.media.taptotransfer.receiver;

import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaTttReceiverLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str1;
        String str;
        String str2;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int1 = logMessage.getInt1();
                str1 = logMessage.getStr1();
                str = "ripple animation for view with id=";
                str2 = " is started, animation type=";
                break;
            default:
                int1 = logMessage.getInt1();
                str1 = logMessage.getStr1();
                str = "ripple animation for view with id=";
                str2 = " is ended, animation type=";
                break;
        }
        return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(int1, str, str2, str1);
    }
}
