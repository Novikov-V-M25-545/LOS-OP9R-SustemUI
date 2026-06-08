package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragToInteractAnimationController$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DragToInteractAnimationController f$0;
    public /* synthetic */ DismissCircleView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DragToInteractAnimationController dragToInteractAnimationController = this.f$0;
        DismissCircleView dismissCircleView = this.f$1;
        dragToInteractAnimationController.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float fMax = Math.max(fFloatValue, dragToInteractAnimationController.mSizePercent);
        dismissCircleView.setScaleX(fMax);
        dismissCircleView.setScaleY(fMax);
        dragToInteractAnimationController.mMenuView.setAlpha(Math.max(fFloatValue, 0.7f));
    }
}
