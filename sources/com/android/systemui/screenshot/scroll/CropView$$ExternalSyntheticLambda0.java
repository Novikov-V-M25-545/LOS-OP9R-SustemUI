package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CropView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ CropView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CropView cropView = this.f$0;
        int i = CropView.$r8$clinit;
        cropView.getClass();
        cropView.mEntranceInterpolation = valueAnimator.getAnimatedFraction();
        cropView.invalidate();
    }
}
