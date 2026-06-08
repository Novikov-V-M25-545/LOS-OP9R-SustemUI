package com.android.wm.shell.bubbles;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda12 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ BubbleStackView f$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        BubbleStackView bubbleStackView = this.f$0;
        if (bubbleStackView.mFlyoutDragDeltaX == 0.0f) {
            bubbleStackView.mFlyout.postDelayed(bubbleStackView.mHideFlyout, 5000L);
            return;
        }
        BubbleFlyoutView bubbleFlyoutView = bubbleStackView.mFlyout;
        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda5 = bubbleFlyoutView.mOnHide;
        if (bubbleStackView$$ExternalSyntheticLambda5 != null) {
            bubbleStackView$$ExternalSyntheticLambda5.run();
            bubbleFlyoutView.mOnHide = null;
        }
        bubbleFlyoutView.setVisibility(8);
    }
}
