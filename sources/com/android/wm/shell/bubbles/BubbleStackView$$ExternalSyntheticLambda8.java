package com.android.wm.shell.bubbles;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        BubbleStackView bubbleStackView = this.f$0;
        switch (i) {
            case 0:
                if (bubbleStackView.mShowingManage) {
                    bubbleStackView.showManageMenu(false);
                } else if (bubbleStackView.isManageEduVisible()) {
                    bubbleStackView.mManageEduView.hide();
                } else if (bubbleStackView.isStackEduVisible()) {
                    bubbleStackView.mStackEduView.hide(false);
                } else {
                    BubbleData bubbleData = bubbleStackView.mBubbleData;
                    if (bubbleData.mExpanded) {
                        bubbleData.setExpanded(false);
                    } else {
                        bubbleStackView.maybeShowStackEdu();
                    }
                }
                bubbleStackView.mIsDraggingStack = false;
                bubbleStackView.mMagnetizedObject = null;
                break;
            case 1:
                bubbleStackView.showManageMenu(false);
                bubbleStackView.dismissBubbleIfExists(bubbleStackView.mBubbleData.mSelectedBubble);
                break;
            case 2:
                bubbleStackView.showManageMenu(false);
                bubbleStackView.mUnbubbleConversationCallback.accept(bubbleStackView.mBubbleData.mSelectedBubble.getKey());
                break;
            case 3:
                BubbleStackView.m2606$r8$lambda$ZjLLUhyp4r_AkRY0JyfFRuPR2U(bubbleStackView);
                break;
            default:
                BubbleData bubbleData2 = bubbleStackView.mBubbleData;
                bubbleData2.mShowingOverflow = true;
                bubbleData2.setSelectedBubbleInternal(bubbleStackView.mBubbleOverflow);
                bubbleData2.dispatchPendingChanges();
                bubbleStackView.mBubbleData.setExpanded(true);
                break;
        }
    }
}
