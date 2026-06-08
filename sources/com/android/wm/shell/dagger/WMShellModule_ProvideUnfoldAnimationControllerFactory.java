package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.UnfoldAnimationController$$ExternalSyntheticLambda0;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideUnfoldAnimationControllerFactory implements Provider {
    public static UnfoldAnimationController provideUnfoldAnimationController(Optional optional, TransactionPool transactionPool, SplitTaskUnfoldAnimator splitTaskUnfoldAnimator, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Lazy lazy, ShellInit shellInit, ShellExecutor shellExecutor) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(splitTaskUnfoldAnimator);
        arrayList.add(fullscreenUnfoldTaskAnimator);
        ShellUnfoldProgressProvider shellUnfoldProgressProvider = (ShellUnfoldProgressProvider) optional.get();
        UnfoldAnimationController unfoldAnimationController = new UnfoldAnimationController();
        unfoldAnimationController.mTaskSurfaces = new SparseArray();
        unfoldAnimationController.mAnimatorsByTaskId = new SparseArray();
        unfoldAnimationController.mUnfoldProgressProvider = shellUnfoldProgressProvider;
        unfoldAnimationController.mUnfoldTransitionHandler = lazy;
        unfoldAnimationController.mTransactionPool = transactionPool;
        unfoldAnimationController.mExecutor = shellExecutor;
        unfoldAnimationController.mAnimators = arrayList;
        if (shellUnfoldProgressProvider == ShellUnfoldProgressProvider.NO_PROVIDER) {
            VarHandle.storeStoreFence();
            return unfoldAnimationController;
        }
        UnfoldAnimationController$$ExternalSyntheticLambda0 unfoldAnimationController$$ExternalSyntheticLambda0 = new UnfoldAnimationController$$ExternalSyntheticLambda0(0);
        unfoldAnimationController$$ExternalSyntheticLambda0.f$0 = unfoldAnimationController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(unfoldAnimationController$$ExternalSyntheticLambda0, unfoldAnimationController);
        VarHandle.storeStoreFence();
        return unfoldAnimationController;
    }
}
