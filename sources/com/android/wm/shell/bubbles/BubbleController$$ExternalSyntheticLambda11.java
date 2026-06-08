package com.android.wm.shell.bubbles;

import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda1;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.onehanded.OneHandedController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda11 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BubbleController.AnonymousClass2 anonymousClass2 = new BubbleController.AnonymousClass2();
                anonymousClass2.this$0 = (BubbleController) obj2;
                VarHandle.storeStoreFence();
                ((OneHandedController) obj).mDisplayAreaOrganizer.mTransitionCallbacks.add(anonymousClass2);
                break;
            case 1:
                BubbleController bubbleController = (BubbleController) obj2;
                Bubble bubble = (Bubble) obj;
                if (!bubbleController.mBubbleData.hasAnyBubbleWithKey(bubble.mKey)) {
                    BubbleController$$ExternalSyntheticLambda26 bubbleController$$ExternalSyntheticLambda26 = new BubbleController$$ExternalSyntheticLambda26();
                    bubbleController$$ExternalSyntheticLambda26.f$0 = bubbleController;
                    bubbleController$$ExternalSyntheticLambda26.f$1 = bubble;
                    VarHandle.storeStoreFence();
                    bubble.inflate(bubbleController$$ExternalSyntheticLambda26, bubbleController.mContext, bubbleController.mExpandedViewManager, bubbleController.mBubbleTaskViewFactory, bubbleController.mBubblePositioner, bubbleController.mStackView, bubbleController.mBubbleIconFactory, bubbleController.mAppInfoProvider, true);
                    break;
                }
                break;
            default:
                BubblesManager.AnonymousClass5 anonymousClass5 = (BubblesManager.AnonymousClass5) obj2;
                Executor executor = anonymousClass5.val$sysuiMainExecutor;
                BubblesManager$5$$ExternalSyntheticLambda1 bubblesManager$5$$ExternalSyntheticLambda1 = new BubblesManager$5$$ExternalSyntheticLambda1(4);
                bubblesManager$5$$ExternalSyntheticLambda1.f$0 = anonymousClass5;
                bubblesManager$5$$ExternalSyntheticLambda1.f$1 = (String) obj;
                VarHandle.storeStoreFence();
                executor.execute(bubblesManager$5$$ExternalSyntheticLambda1);
                break;
        }
    }
}
