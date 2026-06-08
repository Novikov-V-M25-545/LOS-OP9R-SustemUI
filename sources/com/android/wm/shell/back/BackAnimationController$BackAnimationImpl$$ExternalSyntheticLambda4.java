package com.android.wm.shell.back;

import com.android.wm.shell.back.BackAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BackAnimationController.BackAnimationImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BackAnimationController.BackAnimationImpl backAnimationImpl = this.f$0;
                backAnimationImpl.this$0.setTriggerBack(this.f$1);
                break;
            default:
                BackAnimationController.BackAnimationImpl backAnimationImpl2 = this.f$0;
                boolean z = this.f$1;
                BackAnimationController backAnimationController = backAnimationImpl2.this$0;
                if (!backAnimationController.mPostCommitAnimationInProgress) {
                    backAnimationController.mTriggerLongSwipe = z;
                    break;
                }
                break;
        }
    }
}
