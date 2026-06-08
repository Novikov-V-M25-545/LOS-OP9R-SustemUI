package com.android.systemui.dreams;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.systemui.statusbar.BlurUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayAnimationsController$blurAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $view;
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.mCurrentBlurRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        BlurUtils blurUtils = this.this$0.mBlurUtils;
        ViewRootImpl viewRootImpl = this.$view.getViewRootImpl();
        int i = (int) this.this$0.mCurrentBlurRadius;
        String str = BlurUtils.PREPARE_BLUR_TRACE_NAME;
        blurUtils.applyBlur(viewRootImpl, i, false, 1.0f);
    }
}
