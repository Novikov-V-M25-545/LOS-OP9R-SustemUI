package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleViewInfoTask;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleViewInfoTask$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BubbleViewInfoTask f$0;
    public /* synthetic */ BubbleViewInfoTask.BubbleViewInfo f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleViewInfoTask bubbleViewInfoTask = this.f$0;
        BubbleViewInfoTask.BubbleViewInfo bubbleViewInfo = this.f$1;
        if (!bubbleViewInfoTask.mCancelled.get()) {
            bubbleViewInfoTask.updateViewInfo(bubbleViewInfo);
        }
        bubbleViewInfoTask.mFinished.set(true);
    }
}
