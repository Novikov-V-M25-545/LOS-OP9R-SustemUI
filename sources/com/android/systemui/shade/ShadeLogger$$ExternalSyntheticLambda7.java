package com.android.systemui.shade;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("QS fling with type ", ((LogMessage) obj).getStr1(), ", originated from click: ", this.f$0);
    }
}
