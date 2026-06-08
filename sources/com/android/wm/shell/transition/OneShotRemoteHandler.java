package com.android.wm.shell.transition;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneShotRemoteHandler implements Transitions.TransitionHandler {
    public final ShellExecutor mMainExecutor;
    public RemoteTransition mRemote;
    public IBinder mTransition = null;

    /* JADX INFO: renamed from: com.android.wm.shell.transition.OneShotRemoteHandler$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IRemoteTransitionFinishedCallback.Stub {
        public final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        public final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        public final /* synthetic */ TransitionInfo val$info;
        public final /* synthetic */ OneShotRemoteHandler$$ExternalSyntheticLambda0 val$remoteDied;

        public AnonymousClass2(TransitionInfo transitionInfo, OneShotRemoteHandler$$ExternalSyntheticLambda0 oneShotRemoteHandler$$ExternalSyntheticLambda0, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$info = transitionInfo;
            this.val$remoteDied = oneShotRemoteHandler$$ExternalSyntheticLambda0;
            this.val$finishTransaction = transaction;
            this.val$finishCallback = transitionFinishCallback;
        }

        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1920116838089606609L, 4, String.valueOf(OneShotRemoteHandler.this.mRemote), Long.valueOf(this.val$info.getDebugId()));
            }
            if (OneShotRemoteHandler.this.mRemote.asBinder() != null) {
                OneShotRemoteHandler.this.mRemote.asBinder().unlinkToDeath(this.val$remoteDied, 0);
            }
            SurfaceControl.Transaction transaction2 = this.val$finishTransaction;
            if (transaction2 != null && transaction != null) {
                transaction2.merge(transaction);
            }
            ShellExecutor shellExecutor = OneShotRemoteHandler.this.mMainExecutor;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            OneShotRemoteHandler$2$$ExternalSyntheticLambda0 oneShotRemoteHandler$2$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$2$$ExternalSyntheticLambda0();
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$0 = this;
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
            oneShotRemoteHandler$2$$ExternalSyntheticLambda0.f$2 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneShotRemoteHandler$2$$ExternalSyntheticLambda0);
        }
    }

    public OneShotRemoteHandler(ShellExecutor shellExecutor, RemoteTransition remoteTransition) {
        this.mMainExecutor = shellExecutor;
        this.mRemote = remoteTransition;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        RemoteTransition remoteTransition = transitionRequestInfo.getRemoteTransition();
        if ((remoteTransition != null ? remoteTransition.getRemoteTransition() : null) != this.mRemote.getRemoteTransition()) {
            return null;
        }
        this.mTransition = iBinder;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7971331547267873781L, 0, String.valueOf(iBinder), String.valueOf(remoteTransition));
        }
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, final TransitionInfo transitionInfo, final SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8058552917378778392L, 4, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        IRemoteTransitionFinishedCallback.Stub stub = new IRemoteTransitionFinishedCallback.Stub() { // from class: com.android.wm.shell.transition.OneShotRemoteHandler.1
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction3) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -705170416625176567L, 4, String.valueOf(OneShotRemoteHandler.this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
                }
                transaction.clear();
                ShellExecutor shellExecutor = OneShotRemoteHandler.this.mMainExecutor;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = transitionFinishCallback;
                OneShotRemoteHandler$1$$ExternalSyntheticLambda0 oneShotRemoteHandler$1$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$1$$ExternalSyntheticLambda0();
                oneShotRemoteHandler$1$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback2;
                oneShotRemoteHandler$1$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(oneShotRemoteHandler$1$$ExternalSyntheticLambda0);
            }
        };
        try {
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            if (transactionCopyIfLocal != transaction) {
                transitionInfo = transitionInfo.localRemoteCopy();
            }
            this.mRemote.getRemoteTransition().mergeAnimation(iBinder, transitionInfo, transactionCopyIfLocal, iBinder2, stub);
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error merging remote transition.", e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        try {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3477481236100005912L, 0, String.valueOf(this.mRemote));
            }
            this.mRemote.getRemoteTransition().onTransitionConsumed(iBinder, z);
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error calling onTransitionConsumed()", e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mTransition != iBinder) {
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4224371256409735028L, 4, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        OneShotRemoteHandler$$ExternalSyntheticLambda0 oneShotRemoteHandler$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$$ExternalSyntheticLambda0();
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$0 = this;
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(transitionInfo, oneShotRemoteHandler$$ExternalSyntheticLambda0, transaction2, transitionFinishCallback);
        Transitions.setRunningRemoteTransitionDelegate(iBinder);
        try {
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().linkToDeath(oneShotRemoteHandler$$ExternalSyntheticLambda0, 0);
            }
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            this.mRemote.getRemoteTransition().startAnimation(iBinder, transactionCopyIfLocal == transaction ? transitionInfo : transitionInfo.localRemoteCopy(), transactionCopyIfLocal, anonymousClass2);
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error running remote transition.", e);
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().unlinkToDeath(oneShotRemoteHandler$$ExternalSyntheticLambda0, 0);
            }
            transitionFinishCallback.onTransitionFinished(null);
            this.mRemote = null;
            return true;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimationState[] windowAnimationStateArr) {
        if (this.mTransition != iBinder) {
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1449980378740176196L, 4, String.valueOf(this.mRemote), Long.valueOf(transitionInfo.getDebugId()));
        }
        OneShotRemoteHandler$$ExternalSyntheticLambda0 oneShotRemoteHandler$$ExternalSyntheticLambda0 = new OneShotRemoteHandler$$ExternalSyntheticLambda0();
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$0 = this;
        oneShotRemoteHandler$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(transitionInfo, oneShotRemoteHandler$$ExternalSyntheticLambda0, null, transitionFinishCallback);
        Transitions.setRunningRemoteTransitionDelegate(iBinder);
        try {
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().linkToDeath(oneShotRemoteHandler$$ExternalSyntheticLambda0, 0);
            }
            SurfaceControl.Transaction transactionCopyIfLocal = RemoteTransitionHandler.copyIfLocal(transaction, this.mRemote.getRemoteTransition());
            this.mRemote.getRemoteTransition().takeOverAnimation(iBinder, transactionCopyIfLocal == transaction ? transitionInfo : transitionInfo.localRemoteCopy(), transactionCopyIfLocal, anonymousClass2, windowAnimationStateArr);
            transaction.clear();
            return true;
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error running remote transition takeover.", e);
            if (this.mRemote.asBinder() != null) {
                this.mRemote.asBinder().unlinkToDeath(oneShotRemoteHandler$$ExternalSyntheticLambda0, 0);
            }
            transitionFinishCallback.onTransitionFinished(null);
            this.mRemote = null;
            return false;
        }
    }

    public final String toString() {
        return "OneShotRemoteHandler:" + this.mRemote.getDebugName() + ":" + this.mRemote.getRemoteTransition();
    }
}
