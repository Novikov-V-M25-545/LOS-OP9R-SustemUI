package com.android.wm.shell.back;

import android.view.IRemoteAnimationRunner;
import android.window.IOnBackInvokedCallback;
import com.android.wm.shell.back.BackAnimationController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ BackAnimationController.IBackAnimationImpl f$0;
    public /* synthetic */ IOnBackInvokedCallback f$1;
    public /* synthetic */ IRemoteAnimationRunner f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BackAnimationController.IBackAnimationImpl iBackAnimationImpl = this.f$0;
        IOnBackInvokedCallback iOnBackInvokedCallback = this.f$1;
        IRemoteAnimationRunner iRemoteAnimationRunner = this.f$2;
        BackAnimationController backAnimationController = (BackAnimationController) obj;
        iBackAnimationImpl.getClass();
        BackAnimationRunner backAnimationRunner = new BackAnimationRunner(iOnBackInvokedCallback, iRemoteAnimationRunner, backAnimationController.mContext, 86, BackAnimationController.this.mHandler);
        ShellBackAnimationRegistry shellBackAnimationRegistry = backAnimationController.mShellBackAnimationRegistry;
        shellBackAnimationRegistry.mAnimationDefinition.set(1, backAnimationRunner);
        shellBackAnimationRegistry.updateSupportedAnimators();
    }
}
