package com.android.systemui.shade;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DispatchTouchLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DispatchTouchLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DispatchTouchLogger dispatchTouchLogger = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        dispatchTouchLogger.getClass();
        String str = int1 != 0 ? int1 != 1 ? int1 != 2 ? int1 != 3 ? int1 != 5 ? int1 != 6 ? "OTHER" : "POINTER_UP" : "POINTER_DOWN" : "CANCEL" : "MOVE" : "UP" : "DOWN";
        long long1 = logMessage.getLong1();
        boolean bool1 = logMessage.getBool1();
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Touch: view=", str1, ", type=", str, ", downtime=");
        sbM.append(long1);
        sbM.append(", result=");
        sbM.append(bool1);
        return sbM.toString();
    }
}
