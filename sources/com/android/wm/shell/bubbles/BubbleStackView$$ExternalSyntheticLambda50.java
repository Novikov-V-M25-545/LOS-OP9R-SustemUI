package com.android.wm.shell.bubbles;

import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda50 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj) {
        BubbleStackView bubbleStackView = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        BubbleViewProvider bubbleViewProvider = bubbleStackView.mExpandedBubble;
        if (bubbleViewProvider == null || bubbleViewProvider.getIconView$1() == null) {
            return;
        }
        bubbleStackView.mExpandedViewContainerMatrix.postTranslate((z ? bubbleStackView.mExpandedBubble.getIconView$1().getTranslationY() : bubbleStackView.mExpandedBubble.getIconView$1().getTranslationX()) - f, 0.0f);
        bubbleStackView.mExpandedViewContainer.setAnimationMatrix(bubbleStackView.mExpandedViewContainerMatrix);
    }
}
