package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.unfold.UnfoldTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideUnfoldTransitionHandlerFactory implements Provider {
    public static UnfoldTransitionHandler provideUnfoldTransitionHandler(Optional optional, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, SplitTaskUnfoldAnimator splitTaskUnfoldAnimator, TransactionPool transactionPool, Transitions transitions, ShellExecutor shellExecutor, Handler handler, ShellInit shellInit, Optional optional2) {
        ShellUnfoldProgressProvider shellUnfoldProgressProvider = (ShellUnfoldProgressProvider) optional.get();
        UnfoldTransitionHandler unfoldTransitionHandler = new UnfoldTransitionHandler();
        unfoldTransitionHandler.mAnimationFinished = false;
        unfoldTransitionHandler.mLastAnimationProgress = 0.0f;
        ArrayList arrayList = new ArrayList();
        unfoldTransitionHandler.mAnimators = arrayList;
        UnfoldTransitionHandler$$ExternalSyntheticLambda0 unfoldTransitionHandler$$ExternalSyntheticLambda0 = new UnfoldTransitionHandler$$ExternalSyntheticLambda0(0);
        unfoldTransitionHandler$$ExternalSyntheticLambda0.f$0 = unfoldTransitionHandler;
        VarHandle.storeStoreFence();
        unfoldTransitionHandler.mAnimationPlayingTimeoutRunnable = unfoldTransitionHandler$$ExternalSyntheticLambda0;
        unfoldTransitionHandler.mUnfoldProgressProvider = shellUnfoldProgressProvider;
        unfoldTransitionHandler.mTransitions = transitions;
        unfoldTransitionHandler.mTransactionPool = transactionPool;
        unfoldTransitionHandler.mExecutor = shellExecutor;
        unfoldTransitionHandler.mHandler = handler;
        unfoldTransitionHandler.mBubbleTaskUnfoldTransitionMerger = optional2;
        arrayList.add(splitTaskUnfoldAnimator);
        arrayList.add(fullscreenUnfoldTaskAnimator);
        if (shellUnfoldProgressProvider == ShellUnfoldProgressProvider.NO_PROVIDER) {
            VarHandle.storeStoreFence();
            return unfoldTransitionHandler;
        }
        UnfoldTransitionHandler$$ExternalSyntheticLambda0 unfoldTransitionHandler$$ExternalSyntheticLambda02 = new UnfoldTransitionHandler$$ExternalSyntheticLambda0(1);
        unfoldTransitionHandler$$ExternalSyntheticLambda02.f$0 = unfoldTransitionHandler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(unfoldTransitionHandler$$ExternalSyntheticLambda02, unfoldTransitionHandler);
        VarHandle.storeStoreFence();
        return unfoldTransitionHandler;
    }
}
