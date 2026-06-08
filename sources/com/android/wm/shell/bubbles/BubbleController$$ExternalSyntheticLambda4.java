package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda4 implements BubbleViewInfoTask.Callback {
    public /* synthetic */ BubbleController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ BubbleBarLocation f$3;

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public final void onBubbleViewsReady(Bubble bubble) {
        BubbleController bubbleController = this.f$0;
        bubbleController.mBubbleData.notificationEntryUpdated(bubble, this.f$1, this.f$2, this.f$3);
    }
}
