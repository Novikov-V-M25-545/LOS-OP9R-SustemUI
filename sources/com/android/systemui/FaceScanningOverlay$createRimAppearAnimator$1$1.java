package com.android.systemui;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FaceScanningOverlay$createRimAppearAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FaceScanningOverlay $tmp0;

    public /* synthetic */ FaceScanningOverlay$createRimAppearAnimator$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                FaceScanningOverlay faceScanningOverlay = this.$tmp0;
                faceScanningOverlay.rimProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faceScanningOverlay.invalidate();
                break;
            case 1:
                FaceScanningOverlay faceScanningOverlay2 = this.$tmp0;
                faceScanningOverlay2.getClass();
                faceScanningOverlay2.cameraProtectionProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faceScanningOverlay2.invalidate();
                break;
            case 2:
                FaceScanningOverlay faceScanningOverlay3 = this.$tmp0;
                faceScanningOverlay3.rimProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faceScanningOverlay3.invalidate();
                break;
            default:
                FaceScanningOverlay faceScanningOverlay4 = this.$tmp0;
                faceScanningOverlay4.rimPaint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                faceScanningOverlay4.invalidate();
                break;
        }
    }
}
