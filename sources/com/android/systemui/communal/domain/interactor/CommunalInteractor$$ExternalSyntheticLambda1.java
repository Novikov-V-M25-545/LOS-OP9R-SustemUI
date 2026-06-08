package com.android.systemui.communal.domain.interactor;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalInteractor$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "On persist scroll position (", str1, ") - index=", " offset=");
                sbM791m.append(int2);
                return sbM791m.toString();
            case 1:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("On clear scroll position (", logMessage.getStr1(), ")");
            case 2:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Communal is ", logMessage.getBool1() ? "" : "un", "available");
            default:
                return "Communal is ".concat(logMessage.getBool1() ? "showing" : "gone");
        }
    }
}
