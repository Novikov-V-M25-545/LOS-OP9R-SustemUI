package com.android.wm.shell.bubbles;

import com.android.systemui.wmshell.BubblesManager$$ExternalSyntheticLambda2;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda19 implements IntConsumer {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ BubblesManager$$ExternalSyntheticLambda2 f$1;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        Executor executor = this.f$0;
        BubblesManager$$ExternalSyntheticLambda2 bubblesManager$$ExternalSyntheticLambda2 = this.f$1;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda16 bubbleController$BubblesImpl$$ExternalSyntheticLambda16 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda16(2);
        bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$0 = bubblesManager$$ExternalSyntheticLambda2;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda16.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda16);
    }
}
