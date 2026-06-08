package com.android.wm.shell.bubbles;

import android.os.RemoteException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda20 implements Runnable {
    public /* synthetic */ BubbleController f$0;
    public /* synthetic */ BubbleEntry f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Bubble f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleController bubbleController = this.f$0;
        BubbleEntry bubbleEntry = this.f$1;
        boolean z = this.f$2;
        Bubble bubble = this.f$3;
        if (bubbleEntry != null) {
            boolean zIsEnabled = bubble.isEnabled(1);
            bubbleEntry.setFlagBubble(z);
            try {
                bubbleController.mBarService.onNotificationBubbleChanged(bubbleEntry.mSbn.getKey(), z, zIsEnabled ? 3 : 0);
                return;
            } catch (RemoteException unused) {
                return;
            }
        }
        if (z) {
            Bubble orCreateBubble = bubbleController.mBubbleData.getOrCreateBubble(null, bubble);
            bubbleController.inflateAndAdd(orCreateBubble, orCreateBubble.isEnabled(1), !orCreateBubble.isEnabled(1));
        }
    }
}
