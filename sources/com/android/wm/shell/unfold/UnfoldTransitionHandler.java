package com.android.wm.shell.unfold;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionHandler implements Transitions.TransitionHandler, ShellUnfoldProgressProvider.UnfoldListener {
    static final int FINISH_ANIMATION_TIMEOUT_MILLIS = 5000;
    public boolean mAnimationFinished;
    public UnfoldTransitionHandler$$ExternalSyntheticLambda0 mAnimationPlayingTimeoutRunnable;
    public List mAnimators;
    public Optional mBubbleTaskUnfoldTransitionMerger;
    public ShellExecutor mExecutor;
    public Transitions.TransitionFinishCallback mFinishCallback;
    public Handler mHandler;
    public float mLastAnimationProgress;
    public TransactionPool mTransactionPool;
    public IBinder mTransition;
    public Transitions mTransitions;
    public ShellUnfoldProgressProvider mUnfoldProgressProvider;

    public static boolean shouldPlayUnfoldAnimation(TransitionRequestInfo transitionRequestInfo) {
        TransitionRequestInfo.DisplayChange displayChange;
        if (ValueAnimator.areAnimatorsEnabled() && transitionRequestInfo.getType() == 6 && (displayChange = transitionRequestInfo.getDisplayChange()) != null && displayChange.getDisplayId() == 0 && displayChange.isPhysicalDisplayChanged() && displayChange.getStartAbsBounds() != null && displayChange.getEndAbsBounds() != null) {
            return displayChange.getEndAbsBounds().height() * displayChange.getEndAbsBounds().width() > displayChange.getStartAbsBounds().height() * displayChange.getStartAbsBounds().width();
        }
        return false;
    }

    public final void finishTransitionIfNeeded() {
        if (this.mFinishCallback == null) {
            return;
        }
        for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
            unfoldTaskAnimator.clearTasks();
            unfoldTaskAnimator.stop();
        }
        this.mHandler.removeCallbacks(this.mAnimationPlayingTimeoutRunnable);
        this.mFinishCallback.onTransitionFinished(null);
        this.mFinishCallback = null;
        this.mTransition = null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (!shouldPlayUnfoldAnimation(transitionRequestInfo)) {
            return null;
        }
        this.mTransition = iBinder;
        return new WindowContainerTransaction();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mergeAnimation(android.os.IBinder r14, android.window.TransitionInfo r15, android.view.SurfaceControl.Transaction r16, android.view.SurfaceControl.Transaction r17, android.os.IBinder r18, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r19) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.unfold.UnfoldTransitionHandler.mergeAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.os.IBinder, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):void");
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onFoldStateChanged(boolean z) {
        if (z) {
            finishTransitionIfNeeded();
        }
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onStateChangeFinished() {
        finishTransitionIfNeeded();
        this.mAnimationFinished = !(this.mLastAnimationProgress == 0.0f);
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onStateChangeProgress(float f) {
        TransactionPool transactionPool = this.mTransactionPool;
        this.mLastAnimationProgress = f;
        if (this.mTransition == null) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = null;
        for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                if (transactionAcquire == null) {
                    transactionAcquire = transactionPool.acquire();
                }
                unfoldTaskAnimator.applyAnimationProgress(f, transactionAcquire);
            }
        }
        if (transactionAcquire != null) {
            transactionAcquire.apply();
            transactionPool.release(transactionAcquire);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        UnfoldTransitionHandler$$ExternalSyntheticLambda0 unfoldTransitionHandler$$ExternalSyntheticLambda0 = this.mAnimationPlayingTimeoutRunnable;
        Handler handler = this.mHandler;
        if (iBinder != this.mTransition) {
            return false;
        }
        for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
            unfoldTaskAnimator.clearTasks();
            List changes = transitionInfo.getChanges();
            UnfoldTransitionHandler$$ExternalSyntheticLambda2 unfoldTransitionHandler$$ExternalSyntheticLambda2 = new UnfoldTransitionHandler$$ExternalSyntheticLambda2();
            unfoldTransitionHandler$$ExternalSyntheticLambda2.f$0 = unfoldTaskAnimator;
            VarHandle.storeStoreFence();
            changes.forEach(unfoldTransitionHandler$$ExternalSyntheticLambda2);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                unfoldTaskAnimator.prepareStartTransaction(transaction);
                unfoldTaskAnimator.prepareFinishTransaction(transaction2);
                unfoldTaskAnimator.start();
            }
        }
        transaction.apply();
        this.mFinishCallback = transitionFinishCallback;
        if (this.mAnimationFinished) {
            finishTransitionIfNeeded();
            return true;
        }
        handler.removeCallbacks(unfoldTransitionHandler$$ExternalSyntheticLambda0);
        handler.postDelayed(unfoldTransitionHandler$$ExternalSyntheticLambda0, 5000L);
        return true;
    }
}
