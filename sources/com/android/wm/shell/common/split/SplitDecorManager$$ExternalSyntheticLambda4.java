package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitDecorManager$$ExternalSyntheticLambda4 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitDecorManager f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SplitDecorManager splitDecorManager = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        splitDecorManager.getClass();
        transaction.setAlpha(splitDecorManager.mScreenshot, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        transaction.apply();
    }
}
