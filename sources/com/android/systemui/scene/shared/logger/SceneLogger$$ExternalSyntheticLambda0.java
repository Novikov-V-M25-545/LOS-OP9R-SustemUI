package com.android.systemui.scene.shared.logger;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Scene changed: " + logMessage.getStr1());
        String str3 = logMessage.getStr3();
        if (str3 != null) {
            sb.append(" (sceneState=" + str3 + ")");
        }
        if (z) {
            sb.append(" (instant)");
        }
        sb.append(", reason: " + logMessage.getStr2());
        return sb.toString();
    }
}
