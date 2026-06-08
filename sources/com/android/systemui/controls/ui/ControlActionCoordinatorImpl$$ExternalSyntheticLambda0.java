package com.android.systemui.controls.ui;

import android.service.controls.actions.BooleanAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        controlViewHolder.layout.performHapticFeedback(6);
        controlViewHolder.action(new BooleanAction(str, !z));
        return Unit.INSTANCE;
    }
}
