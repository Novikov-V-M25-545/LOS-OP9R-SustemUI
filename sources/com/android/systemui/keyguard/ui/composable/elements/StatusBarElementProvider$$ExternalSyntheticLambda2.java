package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.systemui.util.Utils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(Utils.getStatusBarHeaderHeightKeyguard(this.f$0));
    }
}
