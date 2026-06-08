package com.android.wm.shell.unfold;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldAnimationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ UnfoldAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                UnfoldAnimationController unfoldAnimationController = (UnfoldAnimationController) obj;
                ShellUnfoldProgressProvider shellUnfoldProgressProvider = unfoldAnimationController.mUnfoldProgressProvider;
                ShellExecutor shellExecutor = unfoldAnimationController.mExecutor;
                shellUnfoldProgressProvider.addListener(shellExecutor, unfoldAnimationController);
                for (int i2 = 0; i2 < unfoldAnimationController.mAnimators.size(); i2++) {
                    UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) unfoldAnimationController.mAnimators.get(i2);
                    unfoldTaskAnimator.init();
                    UnfoldAnimationController$$ExternalSyntheticLambda0 unfoldAnimationController$$ExternalSyntheticLambda0 = new UnfoldAnimationController$$ExternalSyntheticLambda0(1);
                    unfoldAnimationController$$ExternalSyntheticLambda0.f$0 = unfoldTaskAnimator;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).executeDelayed(unfoldAnimationController$$ExternalSyntheticLambda0, 0L);
                }
                break;
            default:
                ((UnfoldTaskAnimator) obj).start();
                break;
        }
    }
}
