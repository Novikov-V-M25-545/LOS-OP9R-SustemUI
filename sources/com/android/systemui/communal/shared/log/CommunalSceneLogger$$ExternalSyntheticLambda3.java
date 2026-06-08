package com.android.systemui.communal.shared.log;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalSceneLogger$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Scene change requested: " + logMessage.getStr1() + " → " + logMessage.getStr2());
        if (z) {
            sb.append(" (instant)");
        }
        sb.append(", reason: " + logMessage.getStr3());
        return sb.toString();
    }
}
