package com.android.systemui.controls.ui;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleRangeBehavior$updateRange$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ToggleRangeBehavior this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ControlViewHolder controlViewHolder = this.this$0.cvh;
        if (controlViewHolder == null) {
            controlViewHolder = null;
        }
        controlViewHolder.clipLayer.setLevel(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
