package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.IBubblesImpl f$0;

    public /* synthetic */ BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        BubbleController.IBubblesImpl iBubblesImpl = this.f$0;
        BubbleController bubbleController = (BubbleController) obj;
        switch (i) {
            case 0:
                BubbleViewProvider bubbleViewProvider = BubbleController.this.mBubbleData.mSelectedBubble;
                if (!(bubbleViewProvider instanceof Bubble) || ((Bubble) bubbleViewProvider).mPreparingTransition == null) {
                    bubbleController.collapseStack();
                }
                break;
            case 1:
                BubbleController.this.getClass();
                break;
            default:
                bubbleController.registerBubbleStateListener(iBubblesImpl.mBubbleListener);
                break;
        }
    }
}
