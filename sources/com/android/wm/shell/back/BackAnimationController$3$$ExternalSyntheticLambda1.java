package com.android.wm.shell.back;

import android.window.BackNavigationInfo;
import com.android.wm.shell.back.BackAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$3$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BackAnimationController.AnonymousClass3 anonymousClass3 = (BackAnimationController.AnonymousClass3) obj;
                BackAnimationController backAnimationController = anonymousClass3.this$0;
                ShellBackAnimationRegistry shellBackAnimationRegistry = backAnimationController.mShellBackAnimationRegistry;
                BackNavigationInfo backNavigationInfo = backAnimationController.mBackNavigationInfo;
                BackAnimationRunner backAnimationRunner = (BackAnimationRunner) shellBackAnimationRegistry.mAnimationDefinition.get(backNavigationInfo != null ? backNavigationInfo.getType() : backAnimationController.mPreviousNavigationType);
                if (backAnimationRunner != null) {
                    backAnimationRunner.mWaitingAnimation = false;
                    backAnimationRunner.mAnimationCancelled = true;
                    BackAnimationController backAnimationController2 = anonymousClass3.this$0;
                    if (!backAnimationController2.mBackGestureStarted) {
                        backAnimationController2.invokeOrCancelBack(backAnimationController2.mCurrentTracker);
                    }
                    break;
                }
                break;
            default:
                BackAnimationController.BackTransitionHandler backTransitionHandler = (BackAnimationController.BackTransitionHandler) obj;
                backTransitionHandler.applyFinishOpenTransition();
                backTransitionHandler.mCloseTransitionRequested = false;
                break;
        }
    }
}
