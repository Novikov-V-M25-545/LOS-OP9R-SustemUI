package com.android.systemui.controls.ui;

import android.content.res.ColorStateList;
import android.service.controls.Control;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlViewHolder$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ CharSequence f$2;
    public /* synthetic */ RenderInfo f$3;
    public /* synthetic */ ColorStateList f$4;
    public /* synthetic */ Control f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        boolean z = this.f$1;
        CharSequence charSequence = this.f$2;
        RenderInfo renderInfo = this.f$3;
        controlViewHolder.updateStatusRow$frameworks__base__packages__SystemUI__android_common__SystemUI_core(z, charSequence, renderInfo.icon, this.f$4, this.f$5);
        return Unit.INSTANCE;
    }
}
