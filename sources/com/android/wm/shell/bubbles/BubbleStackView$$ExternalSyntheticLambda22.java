package com.android.wm.shell.bubbles;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda22 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleStackView bubbleStackView = this.f$0;
                if (!this.f$1) {
                    bubbleStackView.mManageMenuScrim.setVisibility(4);
                    bubbleStackView.mManageMenuScrim.setTranslationZ(0.0f);
                } else {
                    bubbleStackView.getClass();
                }
                break;
            case 1:
                BubbleStackView bubbleStackView2 = this.f$0;
                boolean z = this.f$1;
                bubbleStackView2.updatePointerPosition(false);
                bubbleStackView2.mIsExpansionAnimating = false;
                bubbleStackView2.updateExpandedView();
                bubbleStackView2.requestUpdate();
                bubbleStackView2.mExpandedViewContainer.setVisibility(0);
                bubbleStackView2.mExpandedViewAnimationController.animateForImeVisibilityChange(z);
                break;
            default:
                BubbleStackView bubbleStackView3 = this.f$0;
                boolean z2 = this.f$1;
                BubbleOverflow bubbleOverflow = bubbleStackView3.mBubbleOverflow;
                int i = z2 ? 0 : 8;
                BadgedImageView badgedImageView = bubbleOverflow.overflowBtn;
                if (badgedImageView != null) {
                    badgedImageView.setVisibility(i);
                }
                break;
        }
    }
}
