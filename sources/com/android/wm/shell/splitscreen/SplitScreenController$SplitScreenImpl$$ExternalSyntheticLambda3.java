package com.android.wm.shell.splitscreen;

import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.SplitScreenImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SplitScreenController.SplitScreenImpl splitScreenImpl = this.f$0;
                WMShell.AnonymousClass10 anonymousClass10 = (WMShell.AnonymousClass10) this.f$1;
                Executor executor = (Executor) this.f$2;
                StageCoordinator stageCoordinator = splitScreenImpl.this$0.mStageCoordinator;
                stageCoordinator.mSplitInvocationListener = anonymousClass10;
                stageCoordinator.mSplitInvocationListenerExecutor = executor;
                SplitScreenTransitions splitScreenTransitions = stageCoordinator.mSplitTransitions;
                splitScreenTransitions.mSplitInvocationListener = anonymousClass10;
                splitScreenTransitions.mSplitInvocationListenerExecutor = executor;
                break;
            default:
                SplitScreenController.SplitScreenImpl splitScreenImpl2 = this.f$0;
                SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = (SplitTaskUnfoldAnimator) this.f$1;
                ShellExecutor shellExecutor = (ShellExecutor) this.f$2;
                if (splitScreenImpl2.mExecutors.size() == 0) {
                    SplitScreenController splitScreenController = splitScreenImpl2.this$0;
                    SplitScreenController.SplitScreenImpl.AnonymousClass1 anonymousClass1 = splitScreenImpl2.mListener;
                    StageCoordinator stageCoordinator2 = splitScreenController.mStageCoordinator;
                    if (!stageCoordinator2.mListeners.contains(anonymousClass1)) {
                        stageCoordinator2.mListeners.add(anonymousClass1);
                        stageCoordinator2.sendStatusToListener(anonymousClass1);
                    }
                }
                splitScreenImpl2.mExecutors.put(splitTaskUnfoldAnimator, shellExecutor);
                break;
        }
    }
}
