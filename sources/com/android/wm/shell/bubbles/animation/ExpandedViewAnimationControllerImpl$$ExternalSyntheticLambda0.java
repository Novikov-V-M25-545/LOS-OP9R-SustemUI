package com.android.wm.shell.bubbles.animation;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean[] f$0;
    public /* synthetic */ Runnable f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean[] zArr = this.f$0;
        Runnable runnable = this.f$1;
        if (zArr[0] || valueAnimator.getAnimatedFraction() <= 0.5f) {
            return;
        }
        zArr[0] = true;
        runnable.run();
    }
}
