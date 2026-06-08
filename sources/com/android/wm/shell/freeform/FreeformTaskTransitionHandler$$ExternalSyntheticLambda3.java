package com.android.wm.shell.freeform;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = this.f$0;
        int i = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        SurfaceControl surfaceControl = this.f$3;
        float f = i;
        float animatedFraction = (valueAnimator.getAnimatedFraction() * f) + rect.top;
        transaction.setPosition(surfaceControl, rect.left, animatedFraction);
        if (animatedFraction > f) {
            transaction.hide(surfaceControl);
        }
        transaction.apply();
    }
}
