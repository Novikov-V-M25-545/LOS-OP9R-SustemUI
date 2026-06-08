package com.android.systemui.statusbar;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewTransformationHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewTransformationHelper f$0;
    public /* synthetic */ TransformableView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ViewTransformationHelper viewTransformationHelper = this.f$0;
                TransformableView transformableView = this.f$1;
                viewTransformationHelper.getClass();
                viewTransformationHelper.transformTo(valueAnimator.getAnimatedFraction(), transformableView);
                break;
            default:
                ViewTransformationHelper viewTransformationHelper2 = this.f$0;
                TransformableView transformableView2 = this.f$1;
                viewTransformationHelper2.getClass();
                viewTransformationHelper2.transformFrom(valueAnimator.getAnimatedFraction(), transformableView2);
                break;
        }
    }
}
