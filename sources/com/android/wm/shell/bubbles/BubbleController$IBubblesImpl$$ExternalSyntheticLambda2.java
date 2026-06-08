package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker$SessionEvent;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = this.f$0;
        long j = this.f$1;
        BubbleController bubbleController = (BubbleController) obj;
        BubbleLogger bubbleLogger = bubbleController.mLogger;
        BubbleData bubbleData = bubbleController.mBubbleData;
        String selectedBubbleKey = bubbleData.getSelectedBubbleKey();
        Bubble anyBubbleWithKey = bubbleData.getAnyBubbleWithKey(str);
        if (anyBubbleWithKey != null) {
            Bubble bubbleInStackWithKey = bubbleData.getBubbleInStackWithKey(str);
            if (bubbleInStackWithKey == null || bubbleInStackWithKey.getLastActivity() <= j) {
                bubbleData.doRemove(18, str);
                bubbleData.dispatchPendingChanges();
            }
            bubbleLogger.log(anyBubbleWithKey, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_BUBBLE);
        }
        if (bubbleData.mBubbles.isEmpty()) {
            return;
        }
        bubbleController.showExpandedViewForBubbleBar();
        if (str.equals(selectedBubbleKey)) {
            BubbleViewProvider bubbleViewProvider = bubbleData.mSelectedBubble;
            if (bubbleViewProvider instanceof Bubble) {
                bubbleLogger.log((Bubble) bubbleViewProvider, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_SWITCHED);
            }
            if (bubbleViewProvider != null) {
                bubbleController.mSessionTracker.log(new BubbleSessionTracker$SessionEvent.SwitchedBubble(BubbleSessionTrackerImpl.getBubblePackageForLogging(bubbleViewProvider), true));
            }
        }
    }
}
