package com.android.systemui.statusbar.notification.collection;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifInflaterLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("aborted task to abort inflation for ", logMessage.getStr1());
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("aborting inflation for ", logMessage.getStr1());
            case 2:
                return TraceContextElement$$ExternalSyntheticOutline0.m("exception inflating views for ", logMessage.getStr1(), ": ", logMessage.getStr2());
            case 3:
                return TraceContextElement$$ExternalSyntheticOutline0.m("inflating views for ", logMessage.getStr1(), ": ", logMessage.getStr2());
            case 4:
                return TraceContextElement$$ExternalSyntheticOutline0.m("rebinding views for ", logMessage.getStr1(), ": ", logMessage.getStr2());
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("rebound views for ", logMessage.getStr1());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("inflated views for ", logMessage.getStr1());
        }
    }
}
