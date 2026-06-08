package com.android.wm.shell.back;

import com.android.wm.shell.back.BackAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ BackAnimationController.BackAnimationImpl f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BackAnimationController.BackAnimationImpl backAnimationImpl = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        BackAnimationController backAnimationController = backAnimationImpl.this$0;
        backAnimationController.mCurrentTracker.setProgressThresholds(f, f2, f3);
        backAnimationController.mQueuedTracker.setProgressThresholds(f, f2, f3);
    }
}
