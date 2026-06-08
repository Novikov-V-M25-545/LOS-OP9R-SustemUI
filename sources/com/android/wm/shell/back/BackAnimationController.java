package com.android.wm.shell.back;

import android.app.ActivityManager;
import android.app.IActivityTaskManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.IRemoteAnimationRunner;
import android.view.KeyEvent;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.BackAnimationAdapter;
import android.window.BackMotionEvent;
import android.window.BackNavigationInfo;
import android.window.BackTouchTracker;
import android.window.DesktopExperienceFlags;
import android.window.IBackAnimationFinishedCallback;
import android.window.IBackAnimationHandoffHandler;
import android.window.IBackAnimationRunner;
import android.window.IOnBackInvokedCallback;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.LatencyTracker;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda16;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda17;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda20;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BackAnimationController implements RemoteCallable, ConfigurationChangeListener {
    public IOnBackInvokedCallback mActiveCallback;
    public final IActivityTaskManager mActivityTaskManager;
    public final BackAnimationBackground mAnimationBackground;
    public final BackAnimationController$$ExternalSyntheticLambda4 mAnimationScaleChangeListener;
    public final BackAnimationController$$ExternalSyntheticLambda3 mAnimationTimeoutRunnable;
    RemoteAnimationTarget[] mApps;
    public final BackAnimationImpl mBackAnimation;
    BackAnimationAdapter mBackAnimationAdapter;
    public IBackAnimationFinishedCallback mBackAnimationFinishedCallback;
    public BackNavigationInfo mBackNavigationInfo;
    final BackTransitionHandler mBackTransitionHandler;
    public final BackTransitionObserver mBackTransitionObserver;
    public final Context mContext;
    public BackTouchTracker mCurrentTracker;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda17 mCustomizer;
    public final Handler mHandler;
    public final AnonymousClass2 mHandoffHandler;
    public final InputManager mInputManager;
    public final LatencyTracker mLatencyTracker;
    final RemoteCallback mNavigationObserver;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda16 mPilferPointerCallback;
    public int mPreviousNavigationType;
    public BackTouchTracker mQueuedTracker;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda17 mRequestTopUiCallback;
    public final boolean mRequirePointerPilfer;
    public final ShellBackAnimationRegistry mShellBackAnimationRegistry;
    public final ShellCommandHandler mShellCommandHandler;
    public final ShellController mShellController;
    public final ShellExecutor mShellExecutor;
    final Rect mTouchableArea;
    public boolean mTrackingLatency;
    public final TransitionIdleRunner mTransitionIdleRunner;
    public final Transitions mTransitions;
    public boolean mTriggerLongSwipe;
    public final WindowManager mWindowManager;
    public long mMaxAnimationDuration = 2000;
    public boolean mBackGestureStarted = false;
    public boolean mPostCommitAnimationInProgress = false;
    public boolean mRealCallbackInvoked = false;
    public boolean mShouldStartOnNextMoveEvent = false;
    public boolean mOnBackStartDispatched = false;
    public boolean mThresholdCrossed = false;
    public boolean mPointersPilfered = false;
    public boolean mBackAnimationTriggered = false;
    public boolean mReceivedNullNavigationInfo = false;

    /* JADX INFO: renamed from: com.android.wm.shell.back.BackAnimationController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements RemoteCallback.OnResultListener {
        public /* synthetic */ BackAnimationController this$0;

        public final void onResult(Bundle bundle) {
            ShellExecutor shellExecutor = this.this$0.mShellExecutor;
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda0 = new BackAnimationController$1$$ExternalSyntheticLambda0(0);
            backAnimationController$1$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$1$$ExternalSyntheticLambda0.f$1 = bundle;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.back.BackAnimationController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends IBackAnimationRunner.Stub {
        public AnonymousClass3() {
        }

        public final void onAnimationCancelled() {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$3$$ExternalSyntheticLambda1 backAnimationController$3$$ExternalSyntheticLambda1 = new BackAnimationController$3$$ExternalSyntheticLambda1(0);
            backAnimationController$3$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$3$$ExternalSyntheticLambda1);
        }

        public final void onAnimationStart(RemoteAnimationTarget[] remoteAnimationTargetArr, IBinder iBinder, IBackAnimationFinishedCallback iBackAnimationFinishedCallback) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$3$$ExternalSyntheticLambda0 backAnimationController$3$$ExternalSyntheticLambda0 = new BackAnimationController$3$$ExternalSyntheticLambda0();
            backAnimationController$3$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$3$$ExternalSyntheticLambda0.f$1 = remoteAnimationTargetArr;
            backAnimationController$3$$ExternalSyntheticLambda0.f$2 = iBackAnimationFinishedCallback;
            backAnimationController$3$$ExternalSyntheticLambda0.f$3 = iBinder;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$3$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BackAnimationImpl {
        public /* synthetic */ BackAnimationController this$0;

        public final void onBackMotion(float f, float f2, int i, int i2, int i3) {
            ShellExecutor shellExecutor = this.this$0.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2();
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$1 = f;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$2 = f2;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$3 = i;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$4 = i2;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2.f$5 = i3;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda2);
        }

        public final void setTriggerBack(boolean z) {
            ShellExecutor shellExecutor = this.this$0.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4(0);
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$1 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BackTransitionHandler implements Transitions.TransitionHandler {
        public IBinder mClosePrepareTransition;
        public boolean mCloseTransitionRequested;
        public SurfaceControl.Transaction mFinishOpenTransaction;
        public Transitions.TransitionFinishCallback mFinishOpenTransitionCallback;
        public Runnable mOnAnimationFinishCallback;
        public TransitionInfo mOpenTransitionInfo;
        public IBinder mPrepareOpenTransition;
        public Transitions.TransitionHandler mTakeoverHandler;
        public Transitions mTransitions;
        public /* synthetic */ BackAnimationController this$0;

        public final void applyAndFinish(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            applyFinishOpenTransition();
            transaction.apply();
            transaction2.apply();
            transitionFinishCallback.onTransitionFinished(null);
            this.mCloseTransitionRequested = false;
        }

        public final void applyFinishOpenTransition() {
            SurfaceControl.Transaction transaction = this.mFinishOpenTransaction;
            if (transaction != null) {
                transaction.apply();
            }
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishOpenTransitionCallback;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(null);
            }
            this.mOpenTransitionInfo = null;
            this.mPrepareOpenTransition = null;
            this.mFinishOpenTransaction = null;
            this.mFinishOpenTransitionCallback = null;
            this.mTakeoverHandler = null;
        }

        public final void createClosePrepareTransition() {
            if (this.mClosePrepareTransition != null) {
                Log.e("ShellBackPreview", "Re-create close prepare transition");
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.restoreBackNavi();
            this.mClosePrepareTransition = this.mTransitions.startTransition(14, windowContainerTransaction, this.this$0.mBackTransitionHandler);
        }

        public boolean handleCloseTransition(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BackAnimationController backAnimationController = this.this$0;
            if (!this.mCloseTransitionRequested || !BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda11(1))) {
                return false;
            }
            RemoteAnimationTarget[] remoteAnimationTargetArr = backAnimationController.mApps;
            if (remoteAnimationTargetArr == null) {
                applyAndFinish(transaction, transaction2, transitionFinishCallback);
                return true;
            }
            SurfaceControl surfaceControl = null;
            SurfaceControl surfaceControl2 = null;
            for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                RemoteAnimationTarget remoteAnimationTarget = backAnimationController.mApps[length];
                int i = remoteAnimationTarget.mode;
                if (i == 0) {
                    surfaceControl = remoteAnimationTarget.leash;
                }
                if (i == 1) {
                    surfaceControl2 = remoteAnimationTarget.leash;
                }
            }
            if (surfaceControl != null && surfaceControl2 != null) {
                for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if (change.hasFlags(2)) {
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    } else if (TransitionUtil.isOpeningMode(change.getMode())) {
                        Point endRelOffset = change.getEndRelOffset();
                        transaction.setPosition(change.getLeash(), endRelOffset.x, endRelOffset.y);
                        transaction.reparent(change.getLeash(), surfaceControl);
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    } else if (TransitionUtil.isClosingMode(change.getMode())) {
                        transaction.reparent(change.getLeash(), surfaceControl2);
                    }
                }
            }
            transaction.apply();
            BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 = new BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3();
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$0 = this;
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$1 = transaction2;
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$2 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            this.mOnAnimationFinishCallback = backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3;
            return true;
        }

        public boolean handlePrepareTransition(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            SurfaceControl surfaceControl;
            BackAnimationController backAnimationController = this.this$0;
            boolean z = false;
            if (transitionInfo.getType() != 13) {
                return false;
            }
            if (!BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda11(1)) && BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda11(2))) {
                RemoteAnimationTarget[] remoteAnimationTargetArr = backAnimationController.mApps;
                SurfaceControl surfaceControl2 = null;
                z = true;
                if (remoteAnimationTargetArr != null) {
                    surfaceControl = null;
                    for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                        RemoteAnimationTarget remoteAnimationTarget = backAnimationController.mApps[length];
                        int i = remoteAnimationTarget.mode;
                        if (i == 0) {
                            surfaceControl2 = remoteAnimationTarget.leash;
                        } else if (i == 1) {
                            surfaceControl = remoteAnimationTarget.leash;
                        }
                    }
                } else {
                    surfaceControl = null;
                }
                if (surfaceControl2 != null && surfaceControl != null) {
                    int iRootIndexFor = -1;
                    for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                        TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                        if (TransitionUtil.isOpeningMode(change.getMode())) {
                            Point endRelOffset = change.getEndRelOffset();
                            transaction.setPosition(change.getLeash(), endRelOffset.x, endRelOffset.y);
                            transaction.reparent(change.getLeash(), surfaceControl2);
                            transaction.setAlpha(change.getLeash(), 1.0f);
                            iRootIndexFor = TransitionUtil.rootIndexFor(change, transitionInfo);
                        } else if (change.hasFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE) && change.getMode() == 6) {
                            transaction.reparent(change.getLeash(), surfaceControl);
                        }
                    }
                    if (iRootIndexFor >= 0 && transitionInfo.getRootCount() > 0) {
                        transaction.setLayer(transitionInfo.getRoot(iRootIndexFor).getLeash(), -1);
                    }
                }
                transaction.apply();
                this.mPrepareOpenTransition = iBinder;
                this.mFinishOpenTransaction = transaction2;
                this.mFinishOpenTransitionCallback = transitionFinishCallback;
                this.mOpenTransitionInfo = transitionInfo;
            }
            return z;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            int type = transitionRequestInfo.getType();
            if (type == 13) {
                this.mPrepareOpenTransition = iBinder;
                return new WindowContainerTransaction();
            }
            if (type == 14) {
                return new WindowContainerTransaction();
            }
            if (TransitionUtil.isClosingType(transitionRequestInfo.getType()) && this.mCloseTransitionRequested) {
                return new WindowContainerTransaction();
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x01ec  */
        /* JADX WARN: Removed duplicated region for block: B:197:0x01fa A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x019d  */
        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mergeAnimation(android.os.IBinder r18, android.window.TransitionInfo r19, android.view.SurfaceControl.Transaction r20, android.view.SurfaceControl.Transaction r21, android.os.IBinder r22, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r23) {
            /*
                Method dump skipped, instruction units count: 698
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.back.BackAnimationController.BackTransitionHandler.mergeAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.os.IBinder, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):void");
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            SurfaceControl.Transaction transaction2;
            if (iBinder == this.mClosePrepareTransition && z) {
                this.mClosePrepareTransition = null;
                applyFinishOpenTransition();
            } else {
                if (z || (transaction2 = this.mFinishOpenTransaction) == null || transaction == null) {
                    return;
                }
                transaction2.merge(transaction);
            }
        }

        public final boolean shouldCancelAnimation(TransitionInfo transitionInfo) {
            boolean zHasFlags = false;
            boolean z = !this.mCloseTransitionRequested && transitionInfo.getType() == 13;
            boolean z2 = false;
            boolean z3 = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                boolean zHasFlags2 = change.hasFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE);
                if (!zHasFlags2 && !change.hasFlags(2)) {
                    z2 = true;
                    z3 = true;
                } else if (z && zHasFlags2 && TransitionUtil.isClosingMode(change.getMode())) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
            if (z3 && (TransitionUtil.isOpeningType(transitionInfo.getType()) || TransitionUtil.isClosingType(transitionInfo.getType()))) {
                for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM2 >= 0; iM2--) {
                    TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                    if (change2.hasFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE) && TransitionUtil.isOpeningMode(change2.getMode())) {
                        transitionInfo.getChanges().remove(iM2);
                        zHasFlags |= change2.hasFlags(1);
                    }
                }
                if (zHasFlags) {
                    for (int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM3 >= 0; iM3--) {
                        if (((TransitionInfo.Change) transitionInfo.getChanges().get(iM3)).hasFlags(2)) {
                            transitionInfo.getChanges().remove(iM3);
                        }
                    }
                }
            }
            return true;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BackAnimationController backAnimationController = this.this$0;
            Transitions.TransitionHandler transitionHandler = null;
            int i = 0;
            if (transitionInfo.getType() == 14) {
                if (this.mClosePrepareTransition != null) {
                    this.mClosePrepareTransition = null;
                    applyAndFinish(transaction, transaction2, transitionFinishCallback);
                    return true;
                }
            } else if (transitionInfo.getType() == 13 || BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda11(0))) {
                if (shouldCancelAnimation(transitionInfo)) {
                    this.mPrepareOpenTransition = null;
                    return false;
                }
                RemoteAnimationTarget[] remoteAnimationTargetArr = backAnimationController.mApps;
                if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
                    if (this.mCloseTransitionRequested) {
                        applyAndFinish(transaction, transaction2, transitionFinishCallback);
                        return true;
                    }
                    if (this.mClosePrepareTransition == null && transitionInfo.getType() == 13) {
                        createClosePrepareTransition();
                    }
                }
                if (!handlePrepareTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback)) {
                    return handleCloseTransition(transitionInfo, transaction, transaction2, transitionFinishCallback);
                }
                ArrayList arrayList = this.mTransitions.mHandlers;
                int size = arrayList.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    Transitions.TransitionHandler handlerForTakeover = ((Transitions.TransitionHandler) obj).getHandlerForTakeover(iBinder, transitionInfo);
                    if (handlerForTakeover != null) {
                        transitionHandler = handlerForTakeover;
                        break;
                    }
                }
                this.mTakeoverHandler = transitionHandler;
                backAnimationController.startSystemAnimation();
                backAnimationController.dispatchOnBackProgressed(backAnimationController.mActiveCallback, backAnimationController.mCurrentTracker.createProgressEvent());
                if (backAnimationController.mCurrentTracker.isFinished()) {
                    backAnimationController.startPostCommitAnimation();
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BackTransitionObserver implements Transitions.TransitionObserver {
        public BackTransitionHandler mBackTransitionHandler;
        public IBinder mFocusTaskMonitorToken;
        public int mFocusedTaskId;

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionFinished(IBinder iBinder, boolean z) {
            if (this.mFocusTaskMonitorToken == iBinder) {
                this.mFocusedTaskId = -1;
            }
            BackTransitionHandler backTransitionHandler = this.mBackTransitionHandler;
            if (backTransitionHandler.mClosePrepareTransition == iBinder) {
                backTransitionHandler.mClosePrepareTransition = null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
            if (this.mFocusTaskMonitorToken == iBinder) {
                this.mFocusTaskMonitorToken = iBinder2;
            }
            BackTransitionHandler backTransitionHandler = this.mBackTransitionHandler;
            if (backTransitionHandler.mClosePrepareTransition == iBinder) {
                backTransitionHandler.mClosePrepareTransition = null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            if (this.mFocusedTaskId == -1) {
                return;
            }
            int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
            while (true) {
                if (iM < 0) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getTaskInfo() != null && change.getTaskInfo().taskId == this.mFocusedTaskId) {
                    this.mFocusTaskMonitorToken = iBinder;
                    break;
                }
                iM--;
            }
            if (this.mFocusTaskMonitorToken == null) {
                this.mFocusedTaskId = -1;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionIdleRunner implements Runnable {
        public int mRequestCount;
        public /* synthetic */ BackAnimationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.mRequestCount == 0 || !this.this$0.mCurrentTracker.isActive()) {
                return;
            }
            if (this.mRequestCount > 2) {
                this.mRequestCount = 0;
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 8976027606002646254L, 0, null);
            }
            this.mRequestCount = 0;
            BackAnimationController backAnimationController = this.this$0;
            backAnimationController.startBackNavigation(backAnimationController.mCurrentTracker);
            this.this$0.startPredictiveBackAnimationIfNeeded();
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.android.wm.shell.back.BackAnimationController$2] */
    public BackAnimationController(ShellInit shellInit, ShellController shellController, ShellExecutor shellExecutor, IActivityTaskManager iActivityTaskManager, Context context, BackAnimationBackground backAnimationBackground, ShellBackAnimationRegistry shellBackAnimationRegistry, ShellCommandHandler shellCommandHandler, Transitions transitions, Handler handler) {
        Rect rect = new Rect();
        this.mTouchableArea = rect;
        this.mCurrentTracker = new BackTouchTracker();
        this.mQueuedTracker = new BackTouchTracker();
        TransitionIdleRunner transitionIdleRunner = new TransitionIdleRunner();
        transitionIdleRunner.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTransitionIdleRunner = transitionIdleRunner;
        BackTransitionObserver backTransitionObserver = new BackTransitionObserver();
        backTransitionObserver.mFocusedTaskId = -1;
        this.mBackTransitionObserver = backTransitionObserver;
        BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(5);
        backAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationTimeoutRunnable = backAnimationController$$ExternalSyntheticLambda3;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavigationObserver = new RemoteCallback(anonymousClass1);
        this.mHandoffHandler = new IBackAnimationHandoffHandler.Stub() { // from class: com.android.wm.shell.back.BackAnimationController.2
            public final void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
                BackTransitionHandler backTransitionHandler = BackAnimationController.this.mBackTransitionHandler;
                if (backTransitionHandler.mTakeoverHandler == null) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                        ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8708076958855907050L, 0, null);
                        return;
                    }
                    return;
                }
                if (remoteAnimationTargetArr.length != windowAnimationStateArr.length) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                        ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -9134176282565263384L, 0, null);
                        return;
                    }
                    return;
                }
                WindowAnimationState[] windowAnimationStateArr2 = new WindowAnimationState[backTransitionHandler.mOpenTransitionInfo.getChanges().size()];
                for (int i = 0; i < backTransitionHandler.mOpenTransitionInfo.getChanges().size(); i++) {
                    ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) backTransitionHandler.mOpenTransitionInfo.getChanges().get(i)).getTaskInfo();
                    if (taskInfo != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= remoteAnimationTargetArr.length) {
                                break;
                            }
                            if (taskInfo.taskId == remoteAnimationTargetArr[i2].taskId) {
                                windowAnimationStateArr2[i] = windowAnimationStateArr[i2];
                                break;
                            }
                            i2++;
                        }
                    }
                }
                backTransitionHandler.mTakeoverHandler.takeOverAnimation(backTransitionHandler.mPrepareOpenTransition, backTransitionHandler.mOpenTransitionInfo, new SurfaceControl.Transaction(), backTransitionHandler.mFinishOpenTransitionCallback, windowAnimationStateArr2);
                backTransitionHandler.mOpenTransitionInfo = null;
                backTransitionHandler.mPrepareOpenTransition = null;
                backTransitionHandler.mFinishOpenTransaction = null;
                backTransitionHandler.mFinishOpenTransitionCallback = null;
                backTransitionHandler.mTakeoverHandler = null;
            }
        };
        BackAnimationImpl backAnimationImpl = new BackAnimationImpl();
        backAnimationImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackAnimation = backAnimationImpl;
        this.mShellController = shellController;
        this.mShellExecutor = shellExecutor;
        this.mActivityTaskManager = iActivityTaskManager;
        this.mContext = context;
        this.mRequirePointerPilfer = context.getResources().getBoolean(R.bool.config_backAnimationRequiresPointerPilfer);
        BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda32 = new BackAnimationController$$ExternalSyntheticLambda3(0);
        backAnimationController$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(backAnimationController$$ExternalSyntheticLambda32, this);
        this.mAnimationBackground = backAnimationBackground;
        this.mShellBackAnimationRegistry = shellBackAnimationRegistry;
        this.mLatencyTracker = LatencyTracker.getInstance(context);
        this.mShellCommandHandler = shellCommandHandler;
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        this.mWindowManager = windowManager;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mTransitions = transitions;
        BackTransitionHandler backTransitionHandler = new BackTransitionHandler();
        backTransitionHandler.this$0 = this;
        backTransitionHandler.mTransitions = transitions;
        VarHandle.storeStoreFence();
        this.mBackTransitionHandler = backTransitionHandler;
        transitions.addHandler(backTransitionHandler);
        this.mHandler = handler;
        transitions.registerObserver(backTransitionObserver);
        backTransitionObserver.mBackTransitionHandler = backTransitionHandler;
        rect.set(windowManager.getCurrentWindowMetrics().getBounds());
        BackAnimationController$$ExternalSyntheticLambda4 backAnimationController$$ExternalSyntheticLambda4 = new BackAnimationController$$ExternalSyntheticLambda4();
        backAnimationController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationScaleChangeListener = backAnimationController$$ExternalSyntheticLambda4;
    }

    public static boolean hasAnimationInMode(TransitionInfo transitionInfo, Predicate predicate) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.hasFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE) && predicate.test(Integer.valueOf(change.getMode()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isOpenSurfaceMatched(ArrayList arrayList, TransitionInfo.Change change) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((SurfaceControl) arrayList.get(size)).isSameSurface(change.getLeash())) {
                return true;
            }
        }
        return false;
    }

    public static boolean validateAnimationTargets(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
            return false;
        }
        for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
            if (!remoteAnimationTargetArr[length].leash.isValid()) {
                return false;
            }
        }
        return true;
    }

    public final void cancelLatencyTracking() {
        if (this.mTrackingLatency) {
            this.mLatencyTracker.onActionCancel(25);
            this.mTrackingLatency = false;
        }
    }

    public final void dispatchOnBackProgressed(IOnBackInvokedCallback iOnBackInvokedCallback, BackMotionEvent backMotionEvent) {
        if (iOnBackInvokedCallback != null) {
            if (shouldDispatchToAnimator() || this.mBackNavigationInfo == null || !isAppProgressGenerationAllowed()) {
                try {
                    iOnBackInvokedCallback.onBackProgressed(backMotionEvent);
                } catch (RemoteException e) {
                    Log.e("ShellBackPreview", "dispatchOnBackProgressed error: ", e);
                }
            }
        }
    }

    public final void dispatchOnBackStarted(IOnBackInvokedCallback iOnBackInvokedCallback, BackMotionEvent backMotionEvent) {
        if (iOnBackInvokedCallback == null) {
            return;
        }
        try {
            iOnBackInvokedCallback.onBackStarted(backMotionEvent);
            if (this.mBackTransitionHandler.mTakeoverHandler != null) {
                iOnBackInvokedCallback.setHandoffHandler(this.mHandoffHandler);
            } else {
                iOnBackInvokedCallback.setHandoffHandler((IBackAnimationHandoffHandler) null);
            }
            this.mOnBackStartDispatched = true;
        } catch (RemoteException e) {
            Log.e("ShellBackPreview", "dispatchOnBackStarted error: ", e);
        }
    }

    public final void finishBackAnimation() {
        ((HandlerExecutor) this.mShellExecutor).removeCallbacks(this.mAnimationTimeoutRunnable);
        this.mPostCommitAnimationInProgress = false;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8055404622877214646L, 0, null);
        }
        if (this.mCurrentTracker.isActive() || this.mCurrentTracker.isFinished()) {
            invokeOrCancelBack(this.mCurrentTracker);
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4972748429022513286L, 0, null);
        }
        resetTouchTracker();
        BackTransitionHandler backTransitionHandler = this.mBackTransitionHandler;
        if (!backTransitionHandler.mCloseTransitionRequested && backTransitionHandler.mPrepareOpenTransition != null) {
            backTransitionHandler.createClosePrepareTransition();
        }
        Runnable runnable = backTransitionHandler.mOnAnimationFinishCallback;
        if (runnable != null) {
            runnable.run();
            backTransitionHandler.mOnAnimationFinishCallback = null;
        }
    }

    public void finishBackNavigation(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2915969425923977423L, 0, null);
        }
        this.mActiveCallback = null;
        this.mApps = null;
        this.mOnBackStartDispatched = false;
        this.mThresholdCrossed = false;
        this.mPointersPilfered = false;
        ShellBackAnimationRegistry shellBackAnimationRegistry = this.mShellBackAnimationRegistry;
        if (shellBackAnimationRegistry.mDefaultCrossActivityAnimation != null && shellBackAnimationRegistry.mAnimationDefinition.contains(2)) {
            shellBackAnimationRegistry.mAnimationDefinition.set(2, shellBackAnimationRegistry.mDefaultCrossActivityAnimation.backAnimationRunner);
        }
        cancelLatencyTracking();
        this.mReceivedNullNavigationInfo = false;
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        if (backNavigationInfo != null) {
            this.mPreviousNavigationType = backNavigationInfo.getType();
            this.mBackNavigationInfo.onBackNavigationFinished(z);
            this.mBackNavigationInfo = null;
            requestTopUi(this.mPreviousNavigationType, false);
        }
        this.mTriggerLongSwipe = false;
    }

    public final BackTouchTracker getActiveTracker() {
        if (this.mCurrentTracker.isActive()) {
            return this.mCurrentTracker;
        }
        if (this.mQueuedTracker.isActive()) {
            return this.mQueuedTracker;
        }
        return null;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mShellExecutor;
    }

    public final void invokeOrCancelBack(BackTouchTracker backTouchTracker) {
        IBackAnimationFinishedCallback iBackAnimationFinishedCallback = this.mBackAnimationFinishedCallback;
        if (iBackAnimationFinishedCallback != null) {
            try {
                iBackAnimationFinishedCallback.onAnimationFinished(backTouchTracker.getTriggerBack());
            } catch (RemoteException e) {
                Log.e("ShellBackPreview", "Failed call IBackAnimationFinishedCallback", e);
            }
            this.mBackAnimationFinishedCallback = null;
        }
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        if (backNavigationInfo != null && !this.mRealCallbackInvoked) {
            IOnBackInvokedCallback onBackInvokedCallback = backNavigationInfo.getOnBackInvokedCallback();
            if (!backTouchTracker.getTriggerBack()) {
                tryDispatchOnBackCancelled(onBackInvokedCallback);
                if (this.mTriggerLongSwipe) {
                    sendEvent(0);
                    sendEvent(1);
                }
            } else if (onBackInvokedCallback != null) {
                try {
                    onBackInvokedCallback.onBackInvoked();
                } catch (RemoteException e2) {
                    Log.e("ShellBackPreview", "dispatchOnBackInvoked error: ", e2);
                }
            }
        }
        this.mRealCallbackInvoked = false;
        finishBackNavigation(backTouchTracker.getTriggerBack());
    }

    public final boolean isAppProgressGenerationAllowed() {
        return this.mBackNavigationInfo.isAppProgressGenerationAllowed() && this.mBackNavigationInfo.getTouchableRegion().equals(this.mTouchableArea);
    }

    public void onBackAnimationFinished() {
        if (this.mPostCommitAnimationInProgress) {
            finishBackAnimation();
        }
    }

    public final void onBackNavigationInfoReceived(BackNavigationInfo backNavigationInfo, BackTouchTracker backTouchTracker) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -2720921649798499212L, 0, String.valueOf(backNavigationInfo));
        }
        if (backNavigationInfo == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -5836110555656668314L, 0, null);
            }
            this.mReceivedNullNavigationInfo = true;
            cancelLatencyTracking();
            tryPilferPointers();
            return;
        }
        if (backNavigationInfo.getType() == 5) {
            this.mBackNavigationInfo = null;
            tryPilferPointers();
            this.mTransitionIdleRunner.mRequestCount++;
            BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(7);
            backAnimationController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTransitions.runOnIdle(backAnimationController$$ExternalSyntheticLambda3);
            return;
        }
        if (shouldDispatchToAnimator()) {
            tryPilferPointers();
            return;
        }
        this.mActiveCallback = this.mBackNavigationInfo.getOnBackInvokedCallback();
        cancelLatencyTracking();
        IOnBackInvokedCallback iOnBackInvokedCallback = this.mActiveCallback;
        BackMotionEvent backMotionEventCreateStartEvent = backTouchTracker.createStartEvent();
        if (!this.mOnBackStartDispatched && iOnBackInvokedCallback != null && (this.mThresholdCrossed || !this.mRequirePointerPilfer)) {
            dispatchOnBackStarted(iOnBackInvokedCallback, backMotionEventCreateStartEvent);
        }
        if (isAppProgressGenerationAllowed()) {
            return;
        }
        tryPilferPointers();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        ShellBackAnimationRegistry shellBackAnimationRegistry = this.mShellBackAnimationRegistry;
        CustomCrossActivityBackAnimation customCrossActivityBackAnimation = shellBackAnimationRegistry.mCustomizeActivityAnimation;
        if (customCrossActivityBackAnimation != null) {
            customCrossActivityBackAnimation.onConfigurationChanged();
        }
        DefaultCrossActivityBackAnimation defaultCrossActivityBackAnimation = shellBackAnimationRegistry.mDefaultCrossActivityAnimation;
        if (defaultCrossActivityBackAnimation != null) {
            defaultCrossActivityBackAnimation.onConfigurationChanged();
        }
        CrossTaskBackAnimation crossTaskBackAnimation = shellBackAnimationRegistry.mCrossTaskAnimation;
        if (crossTaskBackAnimation != null) {
            crossTaskBackAnimation.mCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(crossTaskBackAnimation.mContext);
            crossTaskBackAnimation.mStatusbarHeight = SystemBarUtils.getStatusBarHeight(crossTaskBackAnimation.mContext);
        }
        this.mTouchableArea.set(this.mWindowManager.getCurrentWindowMetrics().getBounds());
    }

    public final void onGestureStarted(int i, float f, float f2) {
        BackTouchTracker backTouchTracker;
        boolean z = this.mPostCommitAnimationInProgress && this.mCurrentTracker.isFinished() && !this.mCurrentTracker.getTriggerBack() && this.mQueuedTracker.isInInitialState();
        if (z) {
            resetTouchTracker();
        }
        if (this.mCurrentTracker.isInInitialState()) {
            backTouchTracker = this.mCurrentTracker;
        } else {
            if (!this.mQueuedTracker.isInInitialState()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4950819966474305888L, 0, null);
                    return;
                }
                return;
            }
            backTouchTracker = this.mQueuedTracker;
        }
        backTouchTracker.setGestureStartLocation(f, f2, i);
        backTouchTracker.setState(BackTouchTracker.TouchTrackerState.ACTIVE);
        this.mBackGestureStarted = true;
        if (!z) {
            startBackNavigation(backTouchTracker);
            startPredictiveBackAnimationIfNeeded();
        } else {
            this.mPostCommitAnimationInProgress = false;
            ((HandlerExecutor) this.mShellExecutor).removeCallbacks(this.mAnimationTimeoutRunnable);
            startSystemAnimation();
        }
    }

    public final void onMotionEvent(float f, float f2, int i, int i2, int i3) {
        if (DesktopExperienceFlags.ENABLE_INDEPENDENT_BACK_IN_PROJECTED.isTrue()) {
            this.mBackAnimationAdapter.mOriginDisplayId = i3;
        }
        BackTouchTracker activeTracker = getActiveTracker();
        if (activeTracker != null) {
            activeTracker.update(f, f2);
        }
        if (this.mCurrentTracker.isFinished() && this.mQueuedTracker.isFinished()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -2731934872007265096L, 0, null);
                return;
            }
            return;
        }
        if (this.mBackGestureStarted && this.mCurrentTracker.isInInitialState() && this.mQueuedTracker.isInInitialState()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 5984358004837069330L, 0, null);
            }
            this.mBackGestureStarted = false;
        }
        if (i == 0) {
            if (this.mBackGestureStarted) {
                return;
            }
            if (i2 != 2) {
                this.mShouldStartOnNextMoveEvent = true;
                return;
            }
            this.mPointersPilfered = true;
            onGestureStarted(i2, f, f2);
            onThresholdCrossed();
            this.mShouldStartOnNextMoveEvent = false;
            return;
        }
        if (i == 2) {
            if (!this.mBackGestureStarted && this.mShouldStartOnNextMoveEvent) {
                onGestureStarted(i2, f, f2);
                this.mShouldStartOnNextMoveEvent = false;
            }
            if (this.mCurrentTracker.isActive()) {
                this.mCurrentTracker.updateSwipeEdge(i2);
            }
            if (!this.mBackGestureStarted || this.mBackNavigationInfo == null || this.mActiveCallback == null || !this.mOnBackStartDispatched || this.mQueuedTracker.isActive()) {
                return;
            }
            dispatchOnBackProgressed(this.mActiveCallback, this.mCurrentTracker.createProgressEvent());
            return;
        }
        if (i == 1 || i == 3) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 8967565580839694775L, 1, Long.valueOf(i));
            }
            if (i == 3) {
                setTriggerBack(false);
            }
            BackTouchTracker activeTracker2 = getActiveTracker();
            if (!this.mBackGestureStarted || activeTracker2 == null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -250489720305009514L, 0, null);
                    return;
                }
                return;
            }
            if (this.mTriggerLongSwipe) {
                this.mCurrentTracker.setTriggerBack(false);
            }
            boolean triggerBack = activeTracker2.getTriggerBack();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 1940238233150763812L, 0, String.valueOf(triggerBack));
            }
            if (triggerBack) {
                BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
                this.mBackTransitionObserver.mFocusedTaskId = backNavigationInfo != null ? backNavigationInfo.getFocusedTaskId() : -1;
            }
            boolean z = this.mThresholdCrossed;
            this.mThresholdCrossed = false;
            this.mPointersPilfered = false;
            this.mBackAnimationTriggered = false;
            this.mBackGestureStarted = false;
            activeTracker2.setState(BackTouchTracker.TouchTrackerState.FINISHED);
            this.mTransitionIdleRunner.mRequestCount = 0;
            if (this.mPostCommitAnimationInProgress) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 6833772699392816046L, 0, null);
                    return;
                }
                return;
            }
            BackNavigationInfo backNavigationInfo2 = this.mBackNavigationInfo;
            if (backNavigationInfo2 == null) {
                if (!this.mQueuedTracker.isInInitialState() && ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 5250769310321425521L, 0, null);
                }
                this.mCurrentTracker.reset();
                if (triggerBack) {
                    int i4 = this.mBackAnimationAdapter.mOriginDisplayId;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -1127091700925973460L, 0, null);
                    }
                    sendBackEvent(0, i4);
                    sendBackEvent(1, i4);
                }
                finishBackNavigation(triggerBack);
                return;
            }
            int type = backNavigationInfo2.getType();
            if (shouldDispatchToAnimator() && z) {
                ShellBackAnimationRegistry shellBackAnimationRegistry = this.mShellBackAnimationRegistry;
                BackAnimationRunner backAnimationRunner = (BackAnimationRunner) shellBackAnimationRegistry.mAnimationDefinition.get(type);
                if (!(backAnimationRunner == null ? true : backAnimationRunner.mAnimationCancelled)) {
                    BackAnimationRunner backAnimationRunner2 = (BackAnimationRunner) shellBackAnimationRegistry.mAnimationDefinition.get(type);
                    if (!(backAnimationRunner2 == null ? false : backAnimationRunner2.mWaitingAnimation)) {
                        startPostCommitAnimation();
                        return;
                    }
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                        ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8669768627275025840L, 0, null);
                    }
                    ((HandlerExecutor) this.mShellExecutor).executeDelayed(this.mAnimationTimeoutRunnable, this.mMaxAnimationDuration);
                    return;
                }
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 7659773614139456476L, 0, null);
            }
            invokeOrCancelBack(this.mCurrentTracker);
            this.mCurrentTracker.reset();
        }
    }

    public void onThresholdCrossed() {
        this.mThresholdCrossed = true;
        if (this.mBackNavigationInfo == null && this.mReceivedNullNavigationInfo) {
            tryPilferPointers();
            return;
        }
        boolean zShouldDispatchToAnimator = shouldDispatchToAnimator();
        if (!zShouldDispatchToAnimator && this.mActiveCallback != null) {
            this.mCurrentTracker.updateStartLocation();
            IOnBackInvokedCallback iOnBackInvokedCallback = this.mActiveCallback;
            BackMotionEvent backMotionEventCreateStartEvent = this.mCurrentTracker.createStartEvent();
            if (!this.mOnBackStartDispatched && iOnBackInvokedCallback != null && (this.mThresholdCrossed || !this.mRequirePointerPilfer)) {
                dispatchOnBackStarted(iOnBackInvokedCallback, backMotionEventCreateStartEvent);
            }
            if (this.mBackNavigationInfo != null && !isAppProgressGenerationAllowed()) {
                tryPilferPointers();
            }
        } else if (zShouldDispatchToAnimator) {
            tryPilferPointers();
        }
        startPredictiveBackAnimationIfNeeded();
    }

    public final void requestTopUi(int i, boolean z) {
        EdgeBackGestureHandler$$ExternalSyntheticLambda17 edgeBackGestureHandler$$ExternalSyntheticLambda17 = this.mRequestTopUiCallback;
        if (edgeBackGestureHandler$$ExternalSyntheticLambda17 != null) {
            if (i == 3 || i == 2) {
                EdgeBackGestureHandler edgeBackGestureHandler = edgeBackGestureHandler$$ExternalSyntheticLambda17.f$0;
                Executor executor = edgeBackGestureHandler$$ExternalSyntheticLambda17.f$1;
                edgeBackGestureHandler.getClass();
                EdgeBackGestureHandler$$ExternalSyntheticLambda20 edgeBackGestureHandler$$ExternalSyntheticLambda20 = new EdgeBackGestureHandler$$ExternalSyntheticLambda20();
                edgeBackGestureHandler$$ExternalSyntheticLambda20.f$0 = edgeBackGestureHandler;
                edgeBackGestureHandler$$ExternalSyntheticLambda20.f$1 = z;
                VarHandle.storeStoreFence();
                executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda20);
            }
        }
    }

    public final void resetTouchTracker() {
        BackTouchTracker backTouchTracker = this.mCurrentTracker;
        this.mCurrentTracker = this.mQueuedTracker;
        backTouchTracker.reset();
        this.mQueuedTracker = backTouchTracker;
        if (this.mCurrentTracker.isInInitialState()) {
            if (!this.mBackGestureStarted) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8000539581969842372L, 0, null);
                    return;
                }
                return;
            } else {
                this.mBackGestureStarted = false;
                tryDispatchOnBackCancelled(this.mActiveCallback);
                finishBackNavigation(false);
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2388634208657817241L, 0, null);
                    return;
                }
                return;
            }
        }
        if (!this.mCurrentTracker.isFinished() || !this.mCurrentTracker.getTriggerBack()) {
            if (this.mCurrentTracker.isFinished()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 3253074859835012044L, 0, null);
                }
                this.mCurrentTracker.reset();
                return;
            } else {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -1010179004277836389L, 0, null);
                    return;
                }
                return;
            }
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 3664543358694404916L, 0, null);
        }
        int i = this.mBackAnimationAdapter.mOriginDisplayId;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -1127091700925973460L, 0, null);
        }
        sendBackEvent(0, i);
        sendBackEvent(1, i);
        finishBackNavigation(true);
        this.mCurrentTracker.reset();
    }

    public final void sendBackEvent(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
        if (DesktopExperienceFlags.ENABLE_INDEPENDENT_BACK_IN_PROJECTED.isTrue()) {
            keyEvent.setDisplayId(i2);
        }
        if (((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0) || !ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
            return;
        }
        ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 351589376826358494L, 0, null);
    }

    public final void sendEvent(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 2120, 257);
        keyEvent.setDisplayId(this.mContext.getDisplay().getDisplayId());
        ((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0);
    }

    public final void setTriggerBack(boolean z) {
        IOnBackInvokedCallback iOnBackInvokedCallback = this.mActiveCallback;
        if (iOnBackInvokedCallback != null) {
            try {
                iOnBackInvokedCallback.setTriggerBack(z);
            } catch (RemoteException e) {
                Log.e("ShellBackPreview", "remote setTriggerBack error: ", e);
            }
        }
        BackTouchTracker activeTracker = getActiveTracker();
        if (activeTracker != null) {
            activeTracker.setTriggerBack(z);
        }
    }

    public final boolean shouldDispatchToAnimator() {
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        return backNavigationInfo != null && backNavigationInfo.isPrepareRemoteAnimation();
    }

    public final void startBackNavigation(BackTouchTracker backTouchTracker) {
        if (backTouchTracker != this.mCurrentTracker) {
            return;
        }
        try {
            if (this.mTrackingLatency) {
                cancelLatencyTracking();
            }
            this.mLatencyTracker.onActionStart(25);
            this.mTrackingLatency = true;
            BackAnimationAdapter backAnimationAdapter = this.mBackAnimationAdapter;
            if (backAnimationAdapter != null) {
                ShellBackAnimationRegistry shellBackAnimationRegistry = this.mShellBackAnimationRegistry;
                if (shellBackAnimationRegistry.mSupportedAnimatorsChanged) {
                    shellBackAnimationRegistry.mSupportedAnimatorsChanged = false;
                    backAnimationAdapter.updateSupportedAnimators(shellBackAnimationRegistry.mSupportedAnimators);
                }
            }
            BackNavigationInfo backNavigationInfoStartBackNavigation = this.mActivityTaskManager.startBackNavigation(this.mNavigationObserver, this.mBackAnimationAdapter);
            this.mBackNavigationInfo = backNavigationInfoStartBackNavigation;
            onBackNavigationInfoReceived(backNavigationInfoStartBackNavigation, backTouchTracker);
        } catch (RemoteException e) {
            Log.e("ShellBackPreview", "Failed to initAnimation", e);
            finishBackNavigation(backTouchTracker.getTriggerBack());
        }
    }

    public final void startPostCommitAnimation() {
        int type;
        if (this.mPostCommitAnimationInProgress) {
            return;
        }
        HandlerExecutor handlerExecutor = (HandlerExecutor) this.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = this.mAnimationTimeoutRunnable;
        handlerExecutor.removeCallbacks(backAnimationController$$ExternalSyntheticLambda3);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 1780102699045957800L, 0, null);
        }
        this.mPostCommitAnimationInProgress = true;
        handlerExecutor.executeDelayed(backAnimationController$$ExternalSyntheticLambda3, this.mMaxAnimationDuration);
        if (!this.mCurrentTracker.getTriggerBack()) {
            tryDispatchOnBackCancelled(this.mActiveCallback);
            return;
        }
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        if (backNavigationInfo != null && ((type = backNavigationInfo.getType()) == 1 || type == 3 || type == 2)) {
            this.mBackTransitionHandler.mCloseTransitionRequested = true;
            IOnBackInvokedCallback onBackInvokedCallback = this.mBackNavigationInfo.getOnBackInvokedCallback();
            if (onBackInvokedCallback != null) {
                try {
                    onBackInvokedCallback.onBackInvoked();
                } catch (RemoteException e) {
                    Log.e("ShellBackPreview", "dispatchOnBackInvoked error: ", e);
                }
            }
            this.mRealCallbackInvoked = true;
        }
        IOnBackInvokedCallback iOnBackInvokedCallback = this.mActiveCallback;
        if (iOnBackInvokedCallback == null) {
            return;
        }
        try {
            iOnBackInvokedCallback.onBackInvoked();
        } catch (RemoteException e2) {
            Log.e("ShellBackPreview", "dispatchOnBackInvoked error: ", e2);
        }
    }

    public final void startPredictiveBackAnimationIfNeeded() {
        if (this.mThresholdCrossed) {
            BackAnimationController$$ExternalSyntheticLambda3 backAnimationController$$ExternalSyntheticLambda3 = new BackAnimationController$$ExternalSyntheticLambda3(4);
            backAnimationController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) this.mShellExecutor).execute(backAnimationController$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startSystemAnimation() {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.back.BackAnimationController.startSystemAnimation():void");
    }

    public final void tryDispatchOnBackCancelled(IOnBackInvokedCallback iOnBackInvokedCallback) {
        if (!this.mOnBackStartDispatched) {
            Log.d("ShellBackPreview", "Skipping dispatching onBackCancelled. Start was never dispatched.");
        } else {
            if (iOnBackInvokedCallback == null) {
                return;
            }
            try {
                iOnBackInvokedCallback.onBackCancelled();
            } catch (RemoteException e) {
                Log.e("ShellBackPreview", "dispatchOnBackCancelled error: ", e);
            }
        }
    }

    public final void tryPilferPointers() {
        if (this.mPointersPilfered || !this.mThresholdCrossed) {
            return;
        }
        EdgeBackGestureHandler$$ExternalSyntheticLambda16 edgeBackGestureHandler$$ExternalSyntheticLambda16 = this.mPilferPointerCallback;
        if (edgeBackGestureHandler$$ExternalSyntheticLambda16 != null) {
            edgeBackGestureHandler$$ExternalSyntheticLambda16.run();
        }
        this.mPointersPilfered = true;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IBackAnimationImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public BackAnimationController mController;

        public IBackAnimationImpl(BackAnimationController backAnimationController) {
            attachInterface(this, "com.android.wm.shell.back.IBackAnimation");
            this.mController = backAnimationController;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.back.IBackAnimation");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.back.IBackAnimation");
                return true;
            }
            if (i == 1) {
                IOnBackInvokedCallback iOnBackInvokedCallbackAsInterface = IOnBackInvokedCallback.Stub.asInterface(parcel.readStrongBinder());
                IRemoteAnimationRunner iRemoteAnimationRunnerAsInterface = IRemoteAnimationRunner.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                BackAnimationController backAnimationController = this.mController;
                BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 = new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0();
                backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$0 = this;
                backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$1 = iOnBackInvokedCallbackAsInterface;
                backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$2 = iRemoteAnimationRunnerAsInterface;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(backAnimationController, "setBackToLauncherCallback", backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0, false);
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "clearBackToLauncherCallback", new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1(), false);
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            AppearanceRegion appearanceRegion = (AppearanceRegion) parcel.readTypedObject(AppearanceRegion.CREATOR);
            parcel.enforceNoDataAvail();
            BackAnimationController backAnimationController2 = this.mController;
            BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2 backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2 = new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2();
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2.f$0 = appearanceRegion;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(backAnimationController2, "useLauncherSysBarFlags", backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2, false);
            parcel2.writeNoException();
            return true;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
