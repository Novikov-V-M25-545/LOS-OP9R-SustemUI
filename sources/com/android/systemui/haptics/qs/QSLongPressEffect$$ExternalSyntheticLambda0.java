package com.android.systemui.haptics.qs;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class QSLongPressEffect$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        String str2 = logMessage.getStr2();
        String str3 = logMessage.getStr3();
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("[long-press effect on ", str1, " tile] ", str2, " on state: ");
        sbM.append(str3);
        return sbM.toString();
    }
}
