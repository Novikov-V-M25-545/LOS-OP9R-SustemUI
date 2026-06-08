package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleViewInfoTask$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BubbleViewInfoTask f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleViewInfoTask bubbleViewInfoTask = this.f$0;
        if (bubbleViewInfoTask.mCancelled.get()) {
            bubbleViewInfoTask.mFinished.set(true);
            return;
        }
        BubbleViewInfoTask.BubbleViewInfo bubbleViewInfoLoadViewInfo = bubbleViewInfoTask.loadViewInfo();
        if (bubbleViewInfoTask.mCancelled.get()) {
            bubbleViewInfoTask.mFinished.set(true);
            return;
        }
        Executor executor = bubbleViewInfoTask.mMainExecutor;
        BubbleViewInfoTask$$ExternalSyntheticLambda1 bubbleViewInfoTask$$ExternalSyntheticLambda1 = new BubbleViewInfoTask$$ExternalSyntheticLambda1();
        bubbleViewInfoTask$$ExternalSyntheticLambda1.f$0 = bubbleViewInfoTask;
        bubbleViewInfoTask$$ExternalSyntheticLambda1.f$1 = bubbleViewInfoLoadViewInfo;
        VarHandle.storeStoreFence();
        executor.execute(bubbleViewInfoTask$$ExternalSyntheticLambda1);
    }
}
