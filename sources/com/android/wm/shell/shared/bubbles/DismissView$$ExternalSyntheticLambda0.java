package com.android.wm.shell.shared.bubbles;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DismissView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DismissView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DismissView dismissView = this.f$0;
        dismissView.setVisibility(4);
        dismissView.circle.setScaleX(1.0f);
        dismissView.circle.setScaleY(1.0f);
        return Unit.INSTANCE;
    }
}
