package com.android.wm.shell.bubbles;

import com.android.internal.util.CollectionUtils;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$6$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleController$6$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((BubbleController.AnonymousClass6) obj).this$0.collapseStack();
                break;
            case 1:
                BubbleController bubbleController = ((BubbleController.AnonymousClass6) obj).this$0;
                BubbleData bubbleData = bubbleController.mBubbleData;
                if (bubbleData.mExpanded) {
                    BubbleLog.v$default(6, "BubbleController.showBubblesFromShortcut() stack visible, skip", null);
                } else if (bubbleData.mSelectedBubble != null) {
                    BubbleLog.v$default(6, "BubbleController.showBubblesFromShortcut() open selected bubble", null);
                    if (bubbleData.mSelectedBubble != null) {
                        bubbleData.setExpanded(true);
                    }
                } else {
                    BubbleViewProvider bubbleViewProvider = (BubbleViewProvider) CollectionUtils.firstOrNull(Collections.unmodifiableList(bubbleData.mBubbles));
                    if (bubbleViewProvider == null) {
                        BubbleLog.v$default(6, "BubbleController.showBubblesFromShortcut() no bubbles", null);
                        bubbleController.loadOverflowBubblesFromDisk();
                        bubbleViewProvider = bubbleData.mOverflow;
                    }
                    BubbleLog.v$default(4, "BubbleController.showBubblesFromShortcut() select and open %s", new Object[]{bubbleViewProvider.getKey()});
                    bubbleData.setSelectedBubbleAndExpandStack(bubbleViewProvider);
                }
                break;
            case 2:
                BubbleController bubbleController2 = ((BubbleController.BubblesImpl) obj).this$0;
                if (bubbleController2.hasBubbles()) {
                    BubbleLog.d$default(6, "BubbleController.onZenStateChanged()", null);
                }
                for (Bubble bubble : Collections.unmodifiableList(bubbleController2.mBubbleData.mBubbles)) {
                    bubble.setShowDot(bubble.showInShade());
                }
                break;
            default:
                ((SingleInstanceRemoteListener) obj).unregister();
                break;
        }
    }
}
