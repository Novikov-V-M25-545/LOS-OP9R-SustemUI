package com.android.systemui.wmshell;

import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$$ExternalSyntheticLambda0 implements StatusBarWindowCallback {
    public /* synthetic */ BubblesManager f$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarWindowCallback
    public final void onStateChanged(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        BubblesManager bubblesManager = this.f$0;
        if (z6 != bubblesManager.mPanelExpanded) {
            bubblesManager.mPanelExpanded = z6;
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubblesManager.mBubbles;
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1(0);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = bubblesImpl;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = z6;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
        }
        if (bubblesManager.mKeyguardShowing || !bubblesManager.mDreamingOrInPreview || z7) {
            return;
        }
        Executor executor = bubblesManager.mSysuiUiBgExecutor;
        BubblesManager$$ExternalSyntheticLambda1 bubblesManager$$ExternalSyntheticLambda1 = new BubblesManager$$ExternalSyntheticLambda1();
        bubblesManager$$ExternalSyntheticLambda1.f$0 = bubblesManager;
        VarHandle.storeStoreFence();
        executor.execute(bubblesManager$$ExternalSyntheticLambda1);
    }
}
