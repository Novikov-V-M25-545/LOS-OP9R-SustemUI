package com.android.keyguard.logging;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TraceContextElement$$ExternalSyntheticOutline0.m("QuickAffordance selected with id: ", logMessage.getStr1(), ", in slot: ", logMessage.getStr2());
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("QuickAffordance updated: ", logMessage.getStr1());
            case 2:
                return TraceContextElement$$ExternalSyntheticOutline0.m("QuickAffordance tapped with id: ", logMessage.getStr1(), ", in slot: ", logMessage.getStr2());
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("QuickAffordance triggered with id: ", logMessage.getStr1(), ", in slot: ", logMessage.getStr2());
        }
    }
}
