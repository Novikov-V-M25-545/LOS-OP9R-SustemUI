package com.android.systemui.statusbar;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenShadeTransitionController$goToLockedShadeInternal$cancelHandler$1 implements Runnable {
    public /* synthetic */ Runnable $cancelAction;
    public /* synthetic */ LockscreenShadeTransitionController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.statusBarStateController.mLeaveOpenOnKeyguardHide = false;
        Runnable runnable = this.$cancelAction;
        if (runnable != null) {
            runnable.run();
        }
    }
}
