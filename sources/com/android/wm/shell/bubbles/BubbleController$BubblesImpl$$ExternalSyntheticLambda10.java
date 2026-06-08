package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ BubbleEntry f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleController.BubblesImpl bubblesImpl = this.f$0;
        bubblesImpl.this$0.onEntryUpdated(this.f$1, this.f$2, this.f$3);
    }
}
