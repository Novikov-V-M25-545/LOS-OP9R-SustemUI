package com.android.systemui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceScanningOverlay$faceScanningRimAnimator$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FaceScanningOverlay this$0;

    public /* synthetic */ FaceScanningOverlay$faceScanningRimAnimator$1$1(FaceScanningOverlay faceScanningOverlay, int i) {
        this.$r8$classId = i;
        this.this$0 = faceScanningOverlay;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                FaceScanningOverlay faceScanningOverlay = this.this$0;
                faceScanningOverlay.rimAnimator = null;
                if (!faceScanningOverlay.showScanningAnim) {
                    faceScanningOverlay.requestLayout();
                }
                break;
            case 1:
                FaceScanningOverlay faceScanningOverlay2 = this.this$0;
                if (!faceScanningOverlay2.showScanningAnim) {
                    faceScanningOverlay2.setVisibility(4);
                    ScreenDecorations$$ExternalSyntheticLambda5 screenDecorations$$ExternalSyntheticLambda5 = faceScanningOverlay2.hideOverlayRunnable;
                    if (screenDecorations$$ExternalSyntheticLambda5 != null) {
                        screenDecorations$$ExternalSyntheticLambda5.run();
                    }
                    faceScanningOverlay2.hideOverlayRunnable = null;
                    faceScanningOverlay2.requestLayout();
                }
                break;
            case 2:
                FaceScanningOverlay faceScanningOverlay3 = this.this$0;
                faceScanningOverlay3.rimProgress = 0.0f;
                faceScanningOverlay3.invalidate();
                break;
            default:
                this.this$0.rimPaint.setAlpha(255);
                this.this$0.invalidate();
                break;
        }
    }
}
