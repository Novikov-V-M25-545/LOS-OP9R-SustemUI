package com.android.wm.shell.common;

import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda20;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellExecutor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Object[] f$0;
    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda20 f$1;
    public /* synthetic */ CountDownLatch f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr = this.f$0;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda20 bubbleController$BubblesImpl$$ExternalSyntheticLambda20 = this.f$1;
        CountDownLatch countDownLatch = this.f$2;
        objArr[0] = bubbleController$BubblesImpl$$ExternalSyntheticLambda20.get();
        countDownLatch.countDown();
    }
}
