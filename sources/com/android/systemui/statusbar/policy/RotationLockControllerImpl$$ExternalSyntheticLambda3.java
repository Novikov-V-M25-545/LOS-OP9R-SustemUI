package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.RotationLockController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationLockControllerImpl f$0;
    public /* synthetic */ RotationLockController.RotationLockControllerCallback f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$1.onRotationLockStateChanged(this.f$2);
                break;
            default:
                this.f$1.onRotationLockStateChanged(this.f$2);
                break;
        }
    }
}
