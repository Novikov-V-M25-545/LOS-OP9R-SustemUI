package com.android.systemui.accessibility;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FullscreenMagnificationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenMagnificationController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenMagnificationController fullscreenMagnificationController = this.f$0;
        switch (i) {
            case 0:
                ValueAnimator valueAnimator = fullscreenMagnificationController.mShowHideBorderAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                fullscreenMagnificationController.mFullscreenBorder.setAlpha(0.0f);
                break;
            case 1:
                ValueAnimator valueAnimatorCreateShowTargetAnimator = fullscreenMagnificationController.createShowTargetAnimator(fullscreenMagnificationController.mFullscreenBorder);
                fullscreenMagnificationController.mShowHideBorderAnimator = valueAnimatorCreateShowTargetAnimator;
                valueAnimatorCreateShowTargetAnimator.start();
                break;
            default:
                fullscreenMagnificationController.applyCornerRadiusToBorder();
                break;
        }
    }
}
