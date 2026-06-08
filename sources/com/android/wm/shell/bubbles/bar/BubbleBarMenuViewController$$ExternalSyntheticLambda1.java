package com.android.wm.shell.bubbles.bar;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BubbleBarMenuViewController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0;
        boolean z = this.f$1;
        BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda3 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(0);
        bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$0 = bubbleBarMenuViewController;
        VarHandle.storeStoreFence();
        if (z) {
            bubbleBarMenuViewController.animateTransition(bubbleBarMenuViewController$$ExternalSyntheticLambda3, false);
        } else {
            bubbleBarMenuViewController$$ExternalSyntheticLambda3.run();
        }
    }
}
