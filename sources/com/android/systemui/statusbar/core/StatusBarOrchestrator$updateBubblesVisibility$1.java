package com.android.systemui.statusbar.core;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarOrchestrator$updateBubblesVisibility$1 implements Consumer {
    public /* synthetic */ boolean $statusBarVisible;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.$statusBarVisible;
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) ((Bubbles) obj);
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1(1);
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = bubblesImpl;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
    }
}
