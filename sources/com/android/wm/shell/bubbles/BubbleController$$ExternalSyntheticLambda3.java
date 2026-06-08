package com.android.wm.shell.bubbles;

import android.graphics.Rect;
import android.util.Log;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.Bubbles;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda3 implements BubbleViewInfoTask.Callback, Bubbles.BubbleMetadataFlagListener, Bubbles.PendingIntentCanceledListener, Bubbles.BubbleExpandListener {
    public /* synthetic */ Object f$0;

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleExpandListener
    public void onBubbleExpandChanged(String str, boolean z) {
        Bubbles.BubbleExpandListener bubbleExpandListener = (Bubbles.BubbleExpandListener) this.f$0;
        if (bubbleExpandListener != null) {
            bubbleExpandListener.onBubbleExpandChanged(str, z);
        }
    }

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleMetadataFlagListener
    public void onBubbleMetadataFlagChanged(Bubble bubble) {
        ((BubbleController) this.f$0).onBubbleMetadataFlagChanged(bubble);
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public void onBubbleViewsReady(Bubble bubble) {
        BubbleController bubbleController = (BubbleController) this.f$0;
        BubbleData bubbleData = bubbleController.mBubbleData;
        BubbleStackView bubbleStackView = bubbleController.mStackView;
        if (bubbleStackView == null) {
            Log.w("Bubbles", "Tried to add a bubble to the stack but the stack is null");
            return;
        }
        bubble.mSuppressFlyout = true;
        bubbleStackView.addBubble(bubble);
        if (bubble.mKey.equals(bubbleData.getSelectedBubbleKey())) {
            bubbleController.mStackView.setSelectedBubble(bubble);
            if (bubbleData.mExpanded) {
                Rect rect = new Rect();
                bubbleController.mBubblePositioner.getTaskViewRestBounds(rect);
                bubbleController.mBubbleTransitions.mTaskViewTransitions.updateBoundsState(bubble.mBubbleTaskView.taskView.mTaskViewTaskController, rect);
                bubbleController.mStackView.setExpanded(true, false);
            }
        }
    }
}
