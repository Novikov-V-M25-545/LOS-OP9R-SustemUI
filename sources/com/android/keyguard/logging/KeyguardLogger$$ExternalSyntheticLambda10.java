package com.android.keyguard.logging;

import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardLogger$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ KeyguardLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardLogger keyguardLogger = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        int int1 = logMessage.getInt1();
        String str1 = logMessage.getStr1();
        keyguardLogger.getClass();
        return "keyguardSwitchIndication ".concat(int1 == 3 ? TraceContextElement$$ExternalSyntheticOutline0.m("type=", KeyguardIndicationRotateTextViewController.indicationTypeToString(int1), " message=", str1) : "type=".concat(KeyguardIndicationRotateTextViewController.indicationTypeToString(int1)));
    }
}
