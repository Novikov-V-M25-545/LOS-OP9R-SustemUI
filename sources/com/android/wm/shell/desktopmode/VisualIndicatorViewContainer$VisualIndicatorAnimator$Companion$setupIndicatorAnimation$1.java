package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType $animType;
    public /* synthetic */ VisualIndicatorViewContainer.VisualIndicatorAnimator $animator;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable background;
        VisualIndicatorViewContainer.VisualIndicatorAnimator visualIndicatorAnimator = this.$animator;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        View view = this.$animator.indicatorView;
        if (!Intrinsics.areEqual(visualIndicatorAnimator.indicatorStartBounds, visualIndicatorAnimator.indicatorEndBounds)) {
            Rect rectEvaluate = visualIndicatorAnimator.mRectEvaluator.evaluate(animatedFraction, visualIndicatorAnimator.indicatorStartBounds, visualIndicatorAnimator.indicatorEndBounds);
            if (view != null && (background = view.getBackground()) != null) {
                background.setBounds(rectEvaluate);
            }
        }
        VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType alphaAnimType = this.$animType;
        if (alphaAnimType == VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_IN_ANIM) {
            VisualIndicatorViewContainer.VisualIndicatorAnimator.access$updateIndicatorAlpha(this.$animator, valueAnimator.getAnimatedFraction(), this.$animator.indicatorView);
        } else if (alphaAnimType == VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_OUT_ANIM) {
            VisualIndicatorViewContainer.VisualIndicatorAnimator.access$updateIndicatorAlpha(this.$animator, 1 - valueAnimator.getAnimatedFraction(), this.$animator.indicatorView);
        }
    }
}
