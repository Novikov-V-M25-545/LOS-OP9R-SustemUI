package com.android.systemui.statusbar.gesture;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SwipeUpGestureLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int1 = logMessage.getInt1();
                str = "Gesture finished; no swipe up gesture detected. Final y=";
                break;
            case 1:
                int1 = logMessage.getInt1();
                str = "Beginning gesture detection. y=";
                break;
            case 2:
                return "Input listening stopped ";
            case 3:
                int1 = logMessage.getInt1();
                str = "Gesture detected; notifying callbacks. y=";
                break;
            default:
                return "Input listening started ";
        }
        return SubMenuBuilder$$ExternalSyntheticOutline0.m(int1, str);
    }
}
