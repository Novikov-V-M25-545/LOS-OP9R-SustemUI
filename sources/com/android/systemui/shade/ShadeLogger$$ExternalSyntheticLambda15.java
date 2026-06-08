package com.android.systemui.shade;

import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        double double1 = logMessage.getDouble1();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        StringBuilder sb = new StringBuilder();
        sb.append(str1);
        sb.append(" fraction=");
        sb.append(double1);
        sb.append(",expanded=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(",tracking=", ",dragDownPxAmount=", sb, bool1, bool2);
        sb.append(f);
        return sb.toString();
    }
}
