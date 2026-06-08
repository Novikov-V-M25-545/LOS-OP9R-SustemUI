package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ BubbleEntry f$1;

    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleController.BubblesImpl bubblesImpl = this.f$0;
                bubblesImpl.this$0.expandStackAndSelectBubble(this.f$1);
                break;
            case 1:
                BubbleController.BubblesImpl bubblesImpl2 = this.f$0;
                BubbleEntry bubbleEntry = this.f$1;
                BubbleController bubbleController = bubblesImpl2.this$0;
                if (bubbleController.canLaunchInTaskView(bubbleController.mContext, bubbleEntry)) {
                    bubbleController.mLogger.logEntryPoint(EntryPoint.NOTIFICATION, bubbleEntry.mSbn.getPackageName());
                    bubbleController.updateBubble(bubbleEntry);
                }
                break;
            default:
                BubbleController.BubblesImpl bubblesImpl3 = this.f$0;
                BubbleEntry bubbleEntry2 = this.f$1;
                BubbleController bubbleController2 = bubblesImpl3.this$0;
                if (bubbleController2.isSummaryOfBubbles(bubbleEntry2)) {
                    String groupKey = bubbleEntry2.mSbn.getGroupKey();
                    BubbleData bubbleData = bubbleController2.mBubbleData;
                    bubbleData.mSuppressedGroupKeys.remove(groupKey);
                    BubbleData.Update update = bubbleData.mStateChange;
                    update.suppressedSummaryChanged = true;
                    update.suppressedSummaryGroup = groupKey;
                    bubbleData.dispatchPendingChanges();
                    ArrayList bubblesInGroup = bubbleController2.getBubblesInGroup(groupKey);
                    for (int i = 0; i < bubblesInGroup.size(); i++) {
                        bubbleController2.removeBubble(9, ((Bubble) bubblesInGroup.get(i)).mKey);
                    }
                } else {
                    bubbleController2.removeBubble(5, bubbleEntry2.mSbn.getKey());
                }
                break;
        }
    }
}
