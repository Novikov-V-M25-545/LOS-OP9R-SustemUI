package com.android.systemui.screenshot;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DraggableConstraintLayout$SwipeDismissHandler f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DraggableConstraintLayout$SwipeDismissHandler draggableConstraintLayout$SwipeDismissHandler = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        draggableConstraintLayout$SwipeDismissHandler.getClass();
        draggableConstraintLayout$SwipeDismissHandler.mView.setTranslationX(MathUtils.lerp(f, f2 + f, valueAnimator.getAnimatedFraction()));
        draggableConstraintLayout$SwipeDismissHandler.mView.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
    }
}
