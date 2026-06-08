package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Bubble$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Bubble f$0;
    public /* synthetic */ Bubbles.PendingIntentCanceledListener f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Bubble bubble = this.f$0;
        BubbleController bubbleController = (BubbleController) ((BubbleController$$ExternalSyntheticLambda3) this.f$1).f$0;
        if (bubble.mPendingIntent == null) {
            return;
        }
        String str = bubble.mKey;
        if (bubble.mPendingIntentActive || bubbleController.mBubbleData.hasBubbleInStackWithKey(str)) {
            bubble.mPendingIntentCanceled = true;
            return;
        }
        BubbleLog.d$default(4, "BubbleController.onInit() Removing bubble (%s) due to pending intent cancellation", new Object[]{str});
        ShellExecutor shellExecutor = bubbleController.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(0);
        bubbleController$$ExternalSyntheticLambda18.f$0 = bubbleController;
        bubbleController$$ExternalSyntheticLambda18.f$1 = str;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
    }
}
