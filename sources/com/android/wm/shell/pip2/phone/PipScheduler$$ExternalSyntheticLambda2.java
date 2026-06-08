package com.android.wm.shell.pip2.phone;

import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipScheduler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipScheduler f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ PipScheduler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowContainerTransaction windowContainerTransaction;
        int i;
        WindowContainerTransaction exitPipViaExpandTransaction;
        switch (this.$r8$classId) {
            case 0:
                PipScheduler pipScheduler = this.f$0;
                boolean z = this.f$1;
                PipTransitionState pipTransitionState = pipScheduler.mPipTransitionState;
                if (pipTransitionState.isInPip()) {
                    PipTransition pipTransition = pipScheduler.mPipTransitionController;
                    WindowContainerToken pipTaskToken = pipTransitionState.getPipTaskToken();
                    if (pipTaskToken == null) {
                        windowContainerTransaction = null;
                    } else {
                        windowContainerTransaction = new WindowContainerTransaction();
                        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
                        windowContainerTransaction.setWindowingMode(pipTaskToken, 0);
                        windowContainerTransaction.reorder(pipTaskToken, false);
                        TaskInfo taskInfo = pipTransitionState.mPipTaskInfo;
                        if (taskInfo != null && (i = taskInfo.launchIntoPipHostTaskId) != -1) {
                            windowContainerTransaction.startTask(i, (Bundle) null);
                        }
                    }
                    if (windowContainerTransaction != null) {
                        pipTransition.mPipTransitionState.setState(8, null);
                        pipTransition.mPendingRemoveWithFadeout = z;
                        pipTransition.mTransitions.startTransition(1003, windowContainerTransaction, pipTransition);
                    } else {
                        pipTransition.getClass();
                    }
                    break;
                }
                break;
            default:
                PipScheduler pipScheduler2 = this.f$0;
                boolean z2 = this.f$1;
                if (pipScheduler2.mPipTransitionState.isInPip() && (exitPipViaExpandTransaction = pipScheduler2.getExitPipViaExpandTransaction()) != null) {
                    WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                    Optional optional = pipScheduler2.mSplitScreenControllerOptional;
                    PipScheduler$$ExternalSyntheticLambda0 pipScheduler$$ExternalSyntheticLambda0 = new PipScheduler$$ExternalSyntheticLambda0(1);
                    pipScheduler$$ExternalSyntheticLambda0.f$1 = pipScheduler2;
                    pipScheduler$$ExternalSyntheticLambda0.f$0 = windowContainerTransaction2;
                    VarHandle.storeStoreFence();
                    optional.ifPresent(pipScheduler$$ExternalSyntheticLambda0);
                    boolean zIsEmpty = windowContainerTransaction2.isEmpty();
                    windowContainerTransaction2.merge(exitPipViaExpandTransaction, true);
                    PipTransition pipTransition2 = pipScheduler2.mPipTransitionController;
                    pipTransition2.mPipTransitionState.setState(8, null);
                    pipTransition2.mExitViaExpandTransition = pipTransition2.mTransitions.startTransition(!zIsEmpty ? 1002 : 1001, windowContainerTransaction2, z2 ? pipTransition2 : null);
                }
                break;
        }
    }
}
