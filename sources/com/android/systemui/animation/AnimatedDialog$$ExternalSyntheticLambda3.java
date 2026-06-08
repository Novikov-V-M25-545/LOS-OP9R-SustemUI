package com.android.systemui.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedDialog$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ AnimatedDialog f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimatedDialog animatedDialog = this.f$0;
        if (((Boolean) obj).booleanValue()) {
            animatedDialog.dialog.hide();
        }
        animatedDialog.dialog.setDismissOverride(null);
        animatedDialog.dialog.dismiss();
        return Unit.INSTANCE;
    }
}
