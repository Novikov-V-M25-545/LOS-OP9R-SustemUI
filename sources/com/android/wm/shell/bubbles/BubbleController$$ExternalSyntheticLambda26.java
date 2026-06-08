package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleViewInfoTask;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda26 implements BubbleViewInfoTask.Callback {
    public /* synthetic */ BubbleController f$0;
    public /* synthetic */ Bubble f$1;

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public final void onBubbleViewsReady(Bubble bubble) {
        BubbleController bubbleController = this.f$0;
        bubbleController.mBubbleData.doOverflow(15, this.f$1);
    }
}
