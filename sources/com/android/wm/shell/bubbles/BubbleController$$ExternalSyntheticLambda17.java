package com.android.wm.shell.bubbles;

import android.service.notification.NotificationListenerService;
import com.android.wm.shell.bubbles.BubbleController;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda17 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda17(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleController bubbleController = (BubbleController) this.f$0;
                List<BubbleEntry> list = (List) this.f$1;
                BubbleController.UserBubbleData userBubbleData = (BubbleController.UserBubbleData) this.f$2;
                bubbleController.getClass();
                for (BubbleEntry bubbleEntry : list) {
                    if (bubbleController.canLaunchInTaskView(bubbleController.mContext, bubbleEntry)) {
                        bubbleController.updateBubble(bubbleEntry, true, ((Boolean) userBubbleData.mKeyToShownInShadeMap.get(bubbleEntry.mSbn.getKey())).booleanValue());
                    }
                }
                break;
            default:
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.f$0;
                bubblesImpl.this$0.onRankingUpdated((NotificationListenerService.RankingMap) this.f$1, (HashMap) this.f$2);
                break;
        }
    }
}
