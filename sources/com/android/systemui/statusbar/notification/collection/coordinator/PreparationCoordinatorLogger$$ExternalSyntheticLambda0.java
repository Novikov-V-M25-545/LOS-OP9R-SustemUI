package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Infation aborted for notif ", logMessage.getStr1(), " reason=", logMessage.getStr2());
            case 1:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Group inflation took too long for ", logMessage.getStr1(), ", releasing children early");
            case 2:
                return MotionLayout$$ExternalSyntheticOutline0.m("Delaying release of group ", logMessage.getStr1(), " because child ", logMessage.getStr2(), " is still inflating");
            case 3:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Finished inflating all members of group ", logMessage.getStr1(), ", releasing group");
            case 4:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Freeing content views for notif ", logMessage.getStr1(), " reason=", logMessage.getStr2());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Inflation completed for notif ", logMessage.getStr1());
        }
    }
}
