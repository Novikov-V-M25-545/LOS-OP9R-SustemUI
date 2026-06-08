package com.android.wm.shell.bubbles;

import android.content.pm.UserInfo;
import com.android.systemui.wmshell.BubblesManager$$ExternalSyntheticLambda2;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zRemoveBubblesForUserWithParent;
        switch (this.$r8$classId) {
            case 0:
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.f$0;
                int i = this.f$1;
                BubbleController bubbleController = bubblesImpl.this$0;
                UserInfo profileParent = bubbleController.mUserManager.getProfileParent(i);
                int identifier = profileParent != null ? profileParent.getUserHandle().getIdentifier() : -1;
                BubbleData bubbleData = bubbleController.mBubbleData;
                bubbleData.getClass();
                ArrayList arrayList = new ArrayList();
                for (Bubble bubble : bubbleData.mPendingBubbles.values()) {
                    if (i == bubble.mUser.getIdentifier()) {
                        arrayList.add(bubble);
                    }
                }
                for (Bubble bubble2 : bubbleData.mSuppressedBubbles.values()) {
                    if (i == bubble2.mUser.getIdentifier()) {
                        arrayList.add(bubble2);
                    }
                }
                for (Bubble bubble3 : bubbleData.mBubbles) {
                    if (i == bubble3.mUser.getIdentifier()) {
                        arrayList.add(bubble3);
                    }
                }
                for (Bubble bubble4 : bubbleData.mOverflowBubbles) {
                    if (i == bubble4.mUser.getIdentifier()) {
                        arrayList.add(bubble4);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    bubbleData.doRemove(16, ((Bubble) obj).mKey);
                }
                if (!arrayList.isEmpty()) {
                    bubbleData.dispatchPendingChanges();
                }
                BubbleDataRepository bubbleDataRepository = bubbleController.mDataRepository;
                BubbleVolatileRepository bubbleVolatileRepository = bubbleDataRepository.volatileRepository;
                synchronized (bubbleVolatileRepository) {
                    if (identifier != -1) {
                        zRemoveBubblesForUserWithParent = bubbleVolatileRepository.removeBubblesForUserWithParent(i, identifier);
                    } else {
                        List list = (List) bubbleVolatileRepository.entitiesByUser.get(i);
                        bubbleVolatileRepository.entitiesByUser.remove(i);
                        zRemoveBubblesForUserWithParent = list != null;
                    }
                }
                if (zRemoveBubblesForUserWithParent) {
                    BubbleDataRepository.persistToDisk$default(bubbleDataRepository);
                    return;
                }
                return;
            case 1:
                ((BubbleController.BubblesImpl) this.f$0).this$0.onUserChanged(this.f$1);
                return;
            default:
                ((BubblesManager$$ExternalSyntheticLambda2) this.f$0).accept(this.f$1);
                return;
        }
    }
}
