package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController$$ExternalSyntheticLambda2;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.DividerView;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitScreenTransitions {
    public final ArrayList mAnimations;
    public Transitions.TransitionFinishCallback mFinishCallback;
    public SurfaceControl.Transaction mFinishTransaction;
    public final Runnable mOnFinish;
    public final SplitScreenTransitions$$ExternalSyntheticLambda1 mRemoteFinishCB;
    public WMShell.AnonymousClass10 mSplitInvocationListener;
    public Executor mSplitInvocationListenerExecutor;
    public final StageCoordinator mStageCoordinator;
    public final TransactionPool mTransactionPool;
    public final Transitions mTransitions;
    public DismissSession mPendingDismiss = null;
    public EnterSession mPendingEnter = null;
    public TransitSession mPendingResize = null;
    public TransitSession mPendingRemotePassthrough = null;
    public IBinder mAnimatingTransition = null;
    public OneShotRemoteHandler mActiveRemoteHandler = null;

    /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitScreenTransitions$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ float val$end;
        public final /* synthetic */ SurfaceControl val$leash;
        public final /* synthetic */ ValueAnimator val$va;

        public AnonymousClass1(SurfaceControl surfaceControl, float f, ValueAnimator valueAnimator) {
            this.val$leash = surfaceControl;
            this.val$end = f;
            this.val$va = valueAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SurfaceControl.Transaction transactionAcquire = SplitScreenTransitions.this.mTransactionPool.acquire();
            transactionAcquire.setAlpha(this.val$leash, this.val$end);
            transactionAcquire.apply();
            SplitScreenTransitions.this.mTransactionPool.release(transactionAcquire);
            ShellExecutor shellExecutor = SplitScreenTransitions.this.mTransitions.mMainExecutor;
            ValueAnimator valueAnimator = this.val$va;
            SplitScreenTransitions$1$$ExternalSyntheticLambda0 splitScreenTransitions$1$$ExternalSyntheticLambda0 = new SplitScreenTransitions$1$$ExternalSyntheticLambda0();
            splitScreenTransitions$1$$ExternalSyntheticLambda0.f$0 = this;
            splitScreenTransitions$1$$ExternalSyntheticLambda0.f$1 = valueAnimator;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenTransitions$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissSession extends TransitSession {
        public int mDismissTop;
        public int mReason;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EnterSession extends TransitSession {
        public int mEnteringPosition;
        public boolean mRequireRootsInTransition;
        public boolean mResizeAnim;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class TransitSession {
        public boolean mCanceled;
        public final StageCoordinator$$ExternalSyntheticLambda9 mConsumedCallback;
        public final int mExtraTransitType;
        public TransitionFinishedCallback mFinishedCallback;
        public final OneShotRemoteHandler mRemoteHandler;
        public final IBinder mTransition;

        public TransitSession(SplitScreenTransitions splitScreenTransitions, IBinder iBinder, StageCoordinator$$ExternalSyntheticLambda9 stageCoordinator$$ExternalSyntheticLambda9, StageCoordinator$$ExternalSyntheticLambda10 stageCoordinator$$ExternalSyntheticLambda10) {
            this(splitScreenTransitions, iBinder, stageCoordinator$$ExternalSyntheticLambda9, stageCoordinator$$ExternalSyntheticLambda10, null, 0);
        }

        public final void onConsumed(SurfaceControl.Transaction transaction) {
            StageCoordinator$$ExternalSyntheticLambda9 stageCoordinator$$ExternalSyntheticLambda9 = this.mConsumedCallback;
            if (stageCoordinator$$ExternalSyntheticLambda9 != null) {
                StageCoordinator stageCoordinator = stageCoordinator$$ExternalSyntheticLambda9.f$0;
                List list = stageCoordinator$$ExternalSyntheticLambda9.f$1;
                DividerView dividerView = stageCoordinator.mSplitLayout.mSplitWindowManager.mDividerView;
                if (dividerView != null) {
                    dividerView.setInteractive(true, "onSplitResizeConsumed", false);
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((SplitDecorManager) it.next()).releaseDecor(transaction);
                }
            }
        }

        public TransitSession(SplitScreenTransitions splitScreenTransitions, IBinder iBinder, StageCoordinator$$ExternalSyntheticLambda9 stageCoordinator$$ExternalSyntheticLambda9, TransitionFinishedCallback transitionFinishedCallback, RemoteTransition remoteTransition, int i) {
            this.mTransition = iBinder;
            this.mConsumedCallback = stageCoordinator$$ExternalSyntheticLambda9;
            this.mFinishedCallback = transitionFinishedCallback;
            if (remoteTransition != null) {
                OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(splitScreenTransitions.mTransitions.mMainExecutor, remoteTransition);
                this.mRemoteHandler = oneShotRemoteHandler;
                oneShotRemoteHandler.mTransition = iBinder;
            }
            this.mExtraTransitType = i;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransitionFinishedCallback {
        void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction);
    }

    public SplitScreenTransitions(TransactionPool transactionPool, Transitions transitions, Runnable runnable, StageCoordinator stageCoordinator) {
        SplitScreenTransitions$$ExternalSyntheticLambda1 splitScreenTransitions$$ExternalSyntheticLambda1 = new SplitScreenTransitions$$ExternalSyntheticLambda1();
        splitScreenTransitions$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRemoteFinishCB = splitScreenTransitions$$ExternalSyntheticLambda1;
        this.mAnimations = new ArrayList();
        this.mFinishCallback = null;
        this.mTransactionPool = transactionPool;
        this.mTransitions = transitions;
        this.mOnFinish = runnable;
        this.mStageCoordinator = stageCoordinator;
    }

    public final TransitSession getPendingTransition(IBinder iBinder) {
        if (isPendingEnter(iBinder)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3929944391949955522L, 0, null);
            }
            return this.mPendingEnter;
        }
        if (isPendingDismiss(iBinder)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1314223692559991014L, 0, null);
            }
            return this.mPendingDismiss;
        }
        if (isPendingResize(iBinder)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7711313386716908935L, 0, null);
            }
            return this.mPendingResize;
        }
        TransitSession transitSession = this.mPendingRemotePassthrough;
        if (transitSession == null || transitSession.mTransition != iBinder) {
            return null;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1627459327008717711L, 0, null);
        }
        return this.mPendingRemotePassthrough;
    }

    public final boolean isPendingDismiss(IBinder iBinder) {
        DismissSession dismissSession = this.mPendingDismiss;
        return dismissSession != null && dismissSession.mTransition == iBinder;
    }

    public final boolean isPendingEnter(IBinder iBinder) {
        EnterSession enterSession = this.mPendingEnter;
        return enterSession != null && enterSession.mTransition == iBinder;
    }

    public final boolean isPendingResize(IBinder iBinder) {
        TransitSession transitSession = this.mPendingResize;
        return transitSession != null && transitSession.mTransition == iBinder;
    }

    public final void onFinish(WindowContainerTransaction windowContainerTransaction) {
        if (this.mAnimations.isEmpty()) {
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            if (isPendingEnter(this.mAnimatingTransition)) {
                EnterSession enterSession = this.mPendingEnter;
                SurfaceControl.Transaction transaction = this.mFinishTransaction;
                TransitionFinishedCallback transitionFinishedCallback = enterSession.mFinishedCallback;
                if (transitionFinishedCallback != null) {
                    transitionFinishedCallback.onFinished(windowContainerTransaction, transaction);
                }
                this.mPendingEnter = null;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 619325938945047095L, 0, null);
                }
            } else if (isPendingDismiss(this.mAnimatingTransition)) {
                DismissSession dismissSession = this.mPendingDismiss;
                SurfaceControl.Transaction transaction2 = this.mFinishTransaction;
                TransitionFinishedCallback transitionFinishedCallback2 = dismissSession.mFinishedCallback;
                if (transitionFinishedCallback2 != null) {
                    transitionFinishedCallback2.onFinished(windowContainerTransaction, transaction2);
                }
                this.mPendingDismiss = null;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3953471079119598503L, 0, null);
                }
            } else if (isPendingResize(this.mAnimatingTransition)) {
                TransitSession transitSession = this.mPendingResize;
                SurfaceControl.Transaction transaction3 = this.mFinishTransaction;
                TransitionFinishedCallback transitionFinishedCallback3 = transitSession.mFinishedCallback;
                if (transitionFinishedCallback3 != null) {
                    transitionFinishedCallback3.onFinished(windowContainerTransaction, transaction3);
                }
                this.mPendingResize = null;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5975192824424219031L, 0, null);
                }
            } else {
                IBinder iBinder = this.mAnimatingTransition;
                TransitSession transitSession2 = this.mPendingRemotePassthrough;
                if (transitSession2 != null && transitSession2.mTransition == iBinder) {
                    SurfaceControl.Transaction transaction4 = this.mFinishTransaction;
                    TransitionFinishedCallback transitionFinishedCallback4 = transitSession2.mFinishedCallback;
                    if (transitionFinishedCallback4 != null) {
                        transitionFinishedCallback4.onFinished(windowContainerTransaction, transaction4);
                    }
                    this.mPendingRemotePassthrough = null;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6666552884816591818L, 0, null);
                    }
                }
            }
            this.mActiveRemoteHandler = null;
            this.mAnimatingTransition = null;
            this.mOnFinish.run();
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
            if (transitionFinishCallback != null) {
                this.mFinishCallback = null;
                transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            }
        }
    }

    public final void setDismissTransition(IBinder iBinder, int i, int i2) {
        DismissSession dismissSession = new DismissSession(this, iBinder, null, null);
        dismissSession.mReason = i2;
        dismissSession.mDismissTop = i;
        VarHandle.storeStoreFence();
        this.mPendingDismiss = dismissSession;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2018661040764077535L, 0, SplitScreenController.exitReasonToString(i2), SplitScreen.stageTypeToString(i));
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8087615531821482454L, 0, SplitScreenController.exitReasonToString(i2), SplitScreen.stageTypeToString(i));
        }
    }

    public final void setEnterTransition(IBinder iBinder, RemoteTransition remoteTransition, int i, boolean z, int i2) {
        EnterSession enterSession = new EnterSession(this, iBinder, null, null, remoteTransition, i);
        enterSession.mResizeAnim = z;
        enterSession.mEnteringPosition = i2;
        enterSession.mRequireRootsInTransition = remoteTransition != null;
        VarHandle.storeStoreFence();
        this.mPendingEnter = enterSession;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4934693592186106874L, 0, null);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2436541215950487753L, 13, Long.valueOf(i), Boolean.valueOf(z));
        }
    }

    public final void startDismissTransition(WindowContainerTransaction windowContainerTransaction, StageCoordinatorAbstract stageCoordinatorAbstract, int i, int i2) {
        if (this.mPendingDismiss == null) {
            setDismissTransition(this.mTransitions.startTransition(i2 == 4 ? 1006 : 1007, windowContainerTransaction, stageCoordinatorAbstract), i, i2);
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -954926772565557968L, 0, SplitScreenController.exitReasonToString(i2));
        }
    }

    public final void startEnterTransition(WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition, Transitions.TransitionHandler transitionHandler, int i, boolean z, int i2) {
        int i3 = 0;
        if (this.mPendingEnter != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -6020188994636268501L, 0, null);
                return;
            }
            return;
        }
        Executor executor = this.mSplitInvocationListenerExecutor;
        if (executor != null && this.mSplitInvocationListener != null) {
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(i3);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
        setEnterTransition(this.mTransitions.startTransition(3, windowContainerTransaction, transitionHandler), remoteTransition, i, z, i2);
    }

    public final void startFadeAnimation(SurfaceControl surfaceControl) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(133L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.ALPHA_OUT);
        SplitScreenTransitions$$ExternalSyntheticLambda3 splitScreenTransitions$$ExternalSyntheticLambda3 = new SplitScreenTransitions$$ExternalSyntheticLambda3();
        splitScreenTransitions$$ExternalSyntheticLambda3.f$0 = this;
        splitScreenTransitions$$ExternalSyntheticLambda3.f$1 = surfaceControl;
        splitScreenTransitions$$ExternalSyntheticLambda3.f$2 = 1.0f;
        splitScreenTransitions$$ExternalSyntheticLambda3.f$3 = 0.0f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitScreenTransitions$$ExternalSyntheticLambda3);
        valueAnimatorOfFloat.addListener(new AnonymousClass1(surfaceControl, 0.0f, valueAnimatorOfFloat));
        this.mAnimations.add(valueAnimatorOfFloat);
        ShellExecutor shellExecutor = this.mTransitions.mAnimExecutor;
        MenuAnimationController$$ExternalSyntheticLambda2 menuAnimationController$$ExternalSyntheticLambda2 = new MenuAnimationController$$ExternalSyntheticLambda2();
        menuAnimationController$$ExternalSyntheticLambda2.f$0 = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(menuAnimationController$$ExternalSyntheticLambda2);
    }

    public final void startFullscreenTransition(WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition) {
        Transitions transitions = this.mTransitions;
        OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(transitions.mMainExecutor, remoteTransition);
        oneShotRemoteHandler.mTransition = transitions.startTransition(1, windowContainerTransaction, oneShotRemoteHandler);
    }
}
