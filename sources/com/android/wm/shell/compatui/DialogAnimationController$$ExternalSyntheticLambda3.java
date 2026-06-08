package com.android.wm.shell.compatui;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogAnimationController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ DialogAnimationController f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DialogAnimationController dialogAnimationController = this.f$0;
        View view = this.f$1;
        Runnable runnable = this.f$2;
        dialogAnimationController.getClass();
        view.setAlpha(0.0f);
        dialogAnimationController.mDialogAnimation = null;
        runnable.run();
    }
}
