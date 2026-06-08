package com.android.wm.shell.unfold;

import android.app.ActivityManager;
import android.util.SparseArray;
import android.view.SurfaceControl;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldAnimationController implements ShellUnfoldProgressProvider.UnfoldListener {
    public List mAnimators;
    public SparseArray mAnimatorsByTaskId;
    public ShellExecutor mExecutor;
    public boolean mIsInStageChange;
    public SparseArray mTaskSurfaces;
    public TransactionPool mTransactionPool;
    public ShellUnfoldProgressProvider mUnfoldProgressProvider;
    public Lazy mUnfoldTransitionHandler;

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onStateChangeFinished() {
        TransactionPool transactionPool = this.mTransactionPool;
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).mTransition != null) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
        for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
            unfoldTaskAnimator.resetAllSurfaces(transactionAcquire);
            unfoldTaskAnimator.prepareFinishTransaction(transactionAcquire);
        }
        transactionAcquire.apply();
        transactionPool.release(transactionAcquire);
        this.mIsInStageChange = false;
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onStateChangeProgress(float f) {
        TransactionPool transactionPool = this.mTransactionPool;
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).mTransition != null) {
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

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public final void onStateChangeStarted() {
        TransactionPool transactionPool = this.mTransactionPool;
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).mTransition != null) {
            return;
        }
        this.mIsInStageChange = true;
        SurfaceControl.Transaction transactionAcquire = null;
        for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                if (transactionAcquire == null) {
                    transactionAcquire = transactionPool.acquire();
                }
                unfoldTaskAnimator.prepareStartTransaction(transactionAcquire);
            }
        }
        if (transactionAcquire != null) {
            transactionAcquire.apply();
            transactionPool.release(transactionAcquire);
        }
    }

    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) this.mAnimatorsByTaskId.get(runningTaskInfo.taskId);
        if (unfoldTaskAnimator == null) {
            for (int i = 0; i < ((ArrayList) this.mAnimators).size(); i++) {
                UnfoldTaskAnimator unfoldTaskAnimator2 = (UnfoldTaskAnimator) ((ArrayList) this.mAnimators).get(i);
                if (unfoldTaskAnimator2.isApplicableTask(runningTaskInfo)) {
                    this.mAnimatorsByTaskId.put(runningTaskInfo.taskId, unfoldTaskAnimator2);
                    unfoldTaskAnimator2.onTaskAppeared(runningTaskInfo, (SurfaceControl) this.mTaskSurfaces.get(runningTaskInfo.taskId));
                    return;
                }
            }
            return;
        }
        if (unfoldTaskAnimator.isApplicableTask(runningTaskInfo)) {
            unfoldTaskAnimator.onTaskChanged(runningTaskInfo);
            return;
        }
        TransactionPool transactionPool = this.mTransactionPool;
        if (this.mIsInStageChange) {
            SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
            unfoldTaskAnimator.resetSurface(runningTaskInfo, transactionAcquire);
            transactionAcquire.apply();
            transactionPool.release(transactionAcquire);
        }
        unfoldTaskAnimator.onTaskVanished(runningTaskInfo);
        this.mAnimatorsByTaskId.remove(runningTaskInfo.taskId);
    }
}
