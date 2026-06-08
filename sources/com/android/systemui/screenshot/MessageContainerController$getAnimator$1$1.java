package com.android.systemui.screenshot;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageContainerController$getAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $offset;
    public /* synthetic */ MessageContainerController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Guideline guideline = this.this$0.guideline;
        if (guideline == null) {
            guideline = null;
        }
        int i = (int) (this.$offset * fFloatValue);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) guideline.getLayoutParams();
        if (!guideline.mFilterRedundantCalls || layoutParams.guideEnd != i) {
            layoutParams.guideEnd = i;
            guideline.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup = this.this$0.container;
        (viewGroup != null ? viewGroup : null).setAlpha(fFloatValue);
    }
}
