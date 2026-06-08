package com.android.wm.shell.bubbles;

import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda1;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda20 implements Supplier {
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ BubbleEntry f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda19 f$3;

    @Override // java.util.function.Supplier
    public final Object get() {
        BubbleController.BubblesImpl bubblesImpl = this.f$0;
        BubbleEntry bubbleEntry = this.f$1;
        List list = this.f$2;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda19 bubbleController$BubblesImpl$$ExternalSyntheticLambda19 = this.f$3;
        BubbleController bubbleController = bubblesImpl.this$0;
        BubbleData bubbleData = bubbleController.mBubbleData;
        boolean z = true;
        if (bubbleController.isSummaryOfBubbles(bubbleEntry)) {
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    BubbleEntry bubbleEntry2 = (BubbleEntry) list.get(i);
                    if (bubbleData.hasAnyBubbleWithKey(bubbleEntry2.mSbn.getKey())) {
                        Bubble anyBubbleWithKey = bubbleData.getAnyBubbleWithKey(bubbleEntry2.mSbn.getKey());
                        if (anyBubbleWithKey != null) {
                            anyBubbleWithKey.setSuppressNotification(true);
                            anyBubbleWithKey.setShowDot(false);
                        }
                    } else {
                        bubbleController$BubblesImpl$$ExternalSyntheticLambda19.accept(i);
                    }
                }
            }
            bubbleController$BubblesImpl$$ExternalSyntheticLambda19.accept(-1);
            String groupKey = bubbleEntry.mSbn.getGroupKey();
            bubbleData.mSuppressedGroupKeys.put(groupKey, bubbleEntry.mSbn.getKey());
            BubbleData.Update update = bubbleData.mStateChange;
            update.suppressedSummaryChanged = true;
            update.suppressedSummaryGroup = groupKey;
            bubbleData.dispatchPendingChanges();
        } else {
            Bubble bubbleInStackWithKey = bubbleData.getBubbleInStackWithKey(bubbleEntry.mSbn.getKey());
            if (bubbleInStackWithKey == null || !bubbleEntry.isBubble()) {
                bubbleInStackWithKey = bubbleData.getOverflowBubbleWithKey(bubbleEntry.mSbn.getKey());
            }
            if (bubbleInStackWithKey == null) {
                z = false;
                return Boolean.valueOf(z);
            }
            bubbleInStackWithKey.setSuppressNotification(true);
            bubbleInStackWithKey.setShowDot(false);
        }
        BubblesManager.AnonymousClass5 anonymousClass5 = bubbleController.mSysuiProxy;
        Executor executor = anonymousClass5.val$sysuiMainExecutor;
        BubblesManager$5$$ExternalSyntheticLambda1 bubblesManager$5$$ExternalSyntheticLambda1 = new BubblesManager$5$$ExternalSyntheticLambda1(2);
        bubblesManager$5$$ExternalSyntheticLambda1.f$0 = anonymousClass5;
        bubblesManager$5$$ExternalSyntheticLambda1.f$1 = "BubbleController.handleDismissalInterception";
        VarHandle.storeStoreFence();
        executor.execute(bubblesManager$5$$ExternalSyntheticLambda1);
        return Boolean.valueOf(z);
    }
}
