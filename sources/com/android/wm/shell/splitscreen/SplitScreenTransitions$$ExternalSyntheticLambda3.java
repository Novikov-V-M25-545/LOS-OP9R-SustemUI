package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.TransactionPool;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitScreenTransitions f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SplitScreenTransitions splitScreenTransitions = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        splitScreenTransitions.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        TransactionPool transactionPool = splitScreenTransitions.mTransactionPool;
        SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
        transactionAcquire.setAlpha(surfaceControl, (f2 * animatedFraction) + ((1.0f - animatedFraction) * f));
        transactionAcquire.apply();
        transactionPool.release(transactionAcquire);
    }
}
