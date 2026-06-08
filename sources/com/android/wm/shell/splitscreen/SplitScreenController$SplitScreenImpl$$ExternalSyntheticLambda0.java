package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.SplitScreenImpl f$0;
    public /* synthetic */ SplitTaskUnfoldAnimator f$1;

    public /* synthetic */ SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SplitScreenController.SplitScreenImpl splitScreenImpl = this.f$0;
                splitScreenImpl.mExecutors.remove(this.f$1);
                if (splitScreenImpl.mExecutors.size() == 0) {
                    SplitScreenController splitScreenController = splitScreenImpl.this$0;
                    splitScreenController.mStageCoordinator.mListeners.remove(splitScreenImpl.mListener);
                }
                break;
            default:
                SplitScreenController.SplitScreenImpl splitScreenImpl2 = this.f$0;
                splitScreenImpl2.this$0.mStageCoordinator.sendStatusToListener(this.f$1);
                break;
        }
    }
}
