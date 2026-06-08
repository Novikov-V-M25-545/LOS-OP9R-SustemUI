package com.android.systemui.customization.clocks;

import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TypefaceCache$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str1;
        int int1;
        String str;
        String str2;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                str1 = logMessage.getStr1();
                int1 = logMessage.getInt1();
                str = "MISS: ";
                str2 = "; Total: ";
                break;
            default:
                str1 = logMessage.getStr1();
                int1 = logMessage.getInt1();
                str = "EVICTED: ";
                str2 = "; Total: ";
                break;
        }
        return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(int1, str, str1, str2);
    }
}
