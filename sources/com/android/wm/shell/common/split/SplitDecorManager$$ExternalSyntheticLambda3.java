package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitDecorManager$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitDecorManager f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ boolean f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SplitDecorManager splitDecorManager = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        boolean z = this.f$2;
        splitDecorManager.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SurfaceControl surfaceControl = splitDecorManager.mBackgroundLeash;
        if (surfaceControl != null) {
            transaction.setAlpha(surfaceControl, z ? fFloatValue : 1.0f - fFloatValue);
        }
        SurfaceControl surfaceControl2 = splitDecorManager.mIconLeash;
        if (surfaceControl2 != null) {
            if (!z) {
                fFloatValue = 1.0f - fFloatValue;
            }
            transaction.setAlpha(surfaceControl2, fFloatValue);
        }
        transaction.apply();
    }
}
