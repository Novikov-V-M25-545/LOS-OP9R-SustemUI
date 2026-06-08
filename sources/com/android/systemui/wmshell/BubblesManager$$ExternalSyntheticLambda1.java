package com.android.systemui.wmshell;

import android.os.RemoteException;
import android.util.Log;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BubblesManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDreamingOrInPreview;
        BubblesManager bubblesManager = this.f$0;
        bubblesManager.mKeyguardShowing = ((KeyguardStateControllerImpl) bubblesManager.mKeyguardStateController).mShowing;
        boolean z = false;
        try {
            zIsDreamingOrInPreview = bubblesManager.mDreamManager.isDreamingOrInPreview();
        } catch (RemoteException e) {
            Log.e("Bubbles", "Failed to query dream manager.", e);
            zIsDreamingOrInPreview = false;
        }
        bubblesManager.mDreamingOrInPreview = zIsDreamingOrInPreview;
        if (!bubblesManager.mKeyguardShowing && !zIsDreamingOrInPreview) {
            z = true;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, "handleKeyguardOrDreamChange isUnlockedShade=%b keyguardShowing=%b dreamingOrInPreview=%b", new Object[]{Boolean.valueOf(z), Boolean.valueOf(bubblesManager.mKeyguardShowing), Boolean.valueOf(bubblesManager.mDreamingOrInPreview)});
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubblesManager.mBubbles;
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1(3);
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = bubblesImpl;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
    }
}
