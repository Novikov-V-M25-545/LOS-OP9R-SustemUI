package com.android.wm.shell.bubbles;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda14 implements Consumer {
    public /* synthetic */ BubbleController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Bubble f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BubbleController bubbleController = this.f$0;
        boolean z = this.f$1;
        Bubble bubble = this.f$2;
        ShellExecutor shellExecutor = bubbleController.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda20 bubbleController$$ExternalSyntheticLambda20 = new BubbleController$$ExternalSyntheticLambda20();
        bubbleController$$ExternalSyntheticLambda20.f$0 = bubbleController;
        bubbleController$$ExternalSyntheticLambda20.f$1 = (BubbleEntry) obj;
        bubbleController$$ExternalSyntheticLambda20.f$2 = z;
        bubbleController$$ExternalSyntheticLambda20.f$3 = bubble;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda20);
    }
}
