package com.android.wm.shell.bubbles;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda31 implements Runnable {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ Bubble f$1;
    public /* synthetic */ BadgedImageView f$2;
    public /* synthetic */ BubbleViewProvider f$4;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleStackView bubbleStackView = this.f$0;
        Bubble bubble = this.f$1;
        BadgedImageView badgedImageView = this.f$2;
        BubbleViewProvider bubbleViewProvider = this.f$4;
        bubbleStackView.mRemovingLastBubbleWhileExpanded = false;
        bubble.cleanupExpandedView(true);
        if (badgedImageView != null) {
            bubbleStackView.mBubbleContainer.removeView(badgedImageView);
        }
        bubble.cleanupViews(true);
        bubbleStackView.updateExpandedView();
        if (bubbleViewProvider == bubbleStackView.mExpandedBubble) {
            bubbleStackView.mExpandedBubble = null;
        }
    }
}
