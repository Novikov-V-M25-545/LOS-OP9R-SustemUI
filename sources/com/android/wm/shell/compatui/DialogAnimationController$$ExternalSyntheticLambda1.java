package com.android.wm.shell.compatui;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogAnimationController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DialogAnimationController f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DialogAnimationController dialogAnimationController = this.f$0;
        Runnable runnable = this.f$1;
        dialogAnimationController.mDialogAnimation = null;
        runnable.run();
    }
}
