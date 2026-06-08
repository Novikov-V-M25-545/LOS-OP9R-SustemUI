package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VisualStabilityCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        logMessage.getBool1();
        logMessage.getBool2();
        logMessage.getBool3();
        logMessage.getBool4();
        logMessage.getStr1();
        logMessage.getStr2();
        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(" async=", logMessage.getStr3());
    }
}
