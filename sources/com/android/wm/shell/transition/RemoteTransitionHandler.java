package com.android.wm.shell.transition;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteTransitionHandler implements Transitions.TransitionHandler {
    public ArrayMap mDeathHandlers;
    public ArrayList mFilters;
    public ShellExecutor mMainExecutor;
    public ArrayMap mRequestedRemotes;
    public ArrayList mTakeoverFilters;

    /* JADX INFO: renamed from: com.android.wm.shell.transition.RemoteTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
        public final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        public final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
        public final /* synthetic */ TransitionInfo val$info;
        public final /* synthetic */ RemoteTransition val$remote;
        public final /* synthetic */ IBinder val$transition;

        public AnonymousClass1(TransitionInfo transitionInfo, RemoteTransition remoteTransition, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder) {
            this.val$info = transitionInfo;
            this.val$remote = remoteTransition;
            this.val$finishCallback = transitionFinishCallback;
            this.val$finishTransaction = transaction;
            this.val$transition = iBinder;
        }

        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            int i = 0;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4805565586239179396L, 1, Long.valueOf(this.val$info.getDebugId()));
            }
            RemoteTransitionHandler.this.unhandleDeath(this.val$remote.asBinder(), this.val$finishCallback);
            if (transaction != null) {
                this.val$finishTransaction.merge(transaction);
            }
            ShellExecutor shellExecutor = RemoteTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$transition;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            RemoteTransitionHandler$1$$ExternalSyntheticLambda0 remoteTransitionHandler$1$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$1$$ExternalSyntheticLambda0(i);
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$0 = this;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$1 = iBinder;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$3 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(remoteTransitionHandler$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.transition.RemoteTransitionHandler$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IRemoteTransitionFinishedCallback.Stub {
        public final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
        public final /* synthetic */ TransitionInfo val$info;
        public final /* synthetic */ IBinder val$mergeTarget;
        public final /* synthetic */ SurfaceControl.Transaction val$startT;

        public AnonymousClass2(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.val$info = transitionInfo;
            this.val$startT = transaction;
            this.val$mergeTarget = iBinder;
            this.val$finishCallback = transitionFinishCallback;
        }

        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            int i = 1;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5670487028920104616L, 1, Long.valueOf(this.val$info.getDebugId()));
            }
            this.val$startT.clear();
            ShellExecutor shellExecutor = RemoteTransitionHandler.this.mMainExecutor;
            IBinder iBinder = this.val$mergeTarget;
            Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
            RemoteTransitionHandler$1$$ExternalSyntheticLambda0 remoteTransitionHandler$1$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$1$$ExternalSyntheticLambda0(i);
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$0 = this;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$1 = iBinder;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            remoteTransitionHandler$1$$ExternalSyntheticLambda0.f$3 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(remoteTransitionHandler$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteDeathHandler implements IBinder.DeathRecipient {
        public ArrayList mPendingFinishCallbacks;
        public IBinder mRemote;
        public int mUsers;
        public /* synthetic */ RemoteTransitionHandler this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            RemoteTransitionHandler$$ExternalSyntheticLambda0 remoteTransitionHandler$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$$ExternalSyntheticLambda0(1);
            remoteTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(remoteTransitionHandler$$ExternalSyntheticLambda0);
        }
    }

    public static SurfaceControl.Transaction copyIfLocal(SurfaceControl.Transaction transaction, IRemoteTransition iRemoteTransition) {
        if (iRemoteTransition.asBinder().queryLocalInterface("android.window.IRemoteTransition") == null) {
            return transaction;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            transaction.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (SurfaceControl.Transaction) SurfaceControl.Transaction.CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void dumpRemote(PrintWriter printWriter, String str, RemoteTransition remoteTransition) {
        printWriter.print(str);
        printWriter.print(remoteTransition.getDebugName());
        printWriter.println(" (" + Integer.toHexString(System.identityHashCode(remoteTransition)) + ")");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final Transitions.TransitionHandler getHandlerForTakeover(IBinder iBinder, TransitionInfo transitionInfo) {
        ArrayList arrayList = this.mTakeoverFilters;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            if (((TransitionFilter) pair.first).matches(transitionInfo)) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 4200872868630966360L, 1, Long.valueOf(transitionInfo.getDebugId()));
                }
                OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mMainExecutor, (RemoteTransition) pair.second);
                oneShotRemoteHandler.mTransition = iBinder;
                return oneShotRemoteHandler;
            }
        }
        if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            return null;
        }
        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 1741514098865223203L, 1, Long.valueOf(transitionInfo.getDebugId()));
        return null;
    }

    public final void handleDeath(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        synchronized (this.mDeathHandlers) {
            try {
                RemoteDeathHandler remoteDeathHandler = (RemoteDeathHandler) this.mDeathHandlers.get(iBinder);
                if (remoteDeathHandler == null) {
                    remoteDeathHandler = new RemoteDeathHandler();
                    remoteDeathHandler.this$0 = this;
                    remoteDeathHandler.mPendingFinishCallbacks = new ArrayList();
                    remoteDeathHandler.mUsers = 0;
                    remoteDeathHandler.mRemote = iBinder;
                    VarHandle.storeStoreFence();
                    try {
                        iBinder.linkToDeath(remoteDeathHandler, 0);
                        this.mDeathHandlers.put(iBinder, remoteDeathHandler);
                    } catch (RemoteException unused) {
                        Slog.e("RemoteTransitionHandler", "Failed to link to death");
                        return;
                    }
                }
                if (transitionFinishCallback != null) {
                    remoteDeathHandler.mPendingFinishCallbacks.add(transitionFinishCallback);
                }
                remoteDeathHandler.mUsers++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        RemoteTransition remoteTransition = transitionRequestInfo.getRemoteTransition();
        if (remoteTransition == null) {
            return null;
        }
        this.mRequestedRemotes.put(iBinder, remoteTransition);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4921319494350418912L, 1, Long.valueOf(transitionRequestInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(remoteTransition));
        }
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        IRemoteTransition remoteTransition;
        RemoteTransition remoteTransition2 = (RemoteTransition) this.mRequestedRemotes.get(iBinder2);
        if (remoteTransition2 == null || (remoteTransition = remoteTransition2.getRemoteTransition()) == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4492237930510497151L, 1, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(remoteTransition2));
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(transitionInfo, transaction, iBinder2, transitionFinishCallback);
        try {
            SurfaceControl.Transaction transactionCopyIfLocal = copyIfLocal(transaction, remoteTransition);
            remoteTransition.mergeAnimation(iBinder, transactionCopyIfLocal == transaction ? transitionInfo : transitionInfo.localRemoteCopy(), transactionCopyIfLocal, iBinder2, anonymousClass2);
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error attempting to merge remote transition.", e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        RemoteTransition remoteTransition = (RemoteTransition) this.mRequestedRemotes.remove(iBinder);
        if (remoteTransition == null) {
            return;
        }
        try {
            remoteTransition.getRemoteTransition().onTransitionConsumed(iBinder, z);
        } catch (RemoteException e) {
            Log.e("RemoteTransitionHandler", "Error delegating onTransitionConsumed()", e);
        }
    }

    public final void removeFiltered(RemoteTransition remoteTransition) {
        boolean z = false;
        for (ArrayList arrayList : Arrays.asList(this.mFilters, this.mTakeoverFilters)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((RemoteTransition) ((Pair) arrayList.get(size)).second).asBinder().equals(remoteTransition.asBinder())) {
                    arrayList.remove(size);
                    z = true;
                }
            }
        }
        if (z) {
            unhandleDeath(remoteTransition.asBinder(), null);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = 0;
        if (!Transitions.SHELL_TRANSITIONS_ROTATION && TransitionUtil.hasDisplayChange(transitionInfo)) {
            this.mRequestedRemotes.remove(iBinder);
            return false;
        }
        RemoteTransition remoteTransition = (RemoteTransition) this.mRequestedRemotes.get(iBinder);
        if (remoteTransition == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -9146248499991136778L, 0, String.valueOf(transitionInfo));
            }
            int size = this.mFilters.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7551344402092077994L, 0, String.valueOf(this.mFilters.get(size)));
                }
                if (((TransitionFilter) ((Pair) this.mFilters.get(size)).first).matches(transitionInfo)) {
                    Slog.d("RemoteTransitionHandler", "Found filter" + this.mFilters.get(size));
                    remoteTransition = (RemoteTransition) ((Pair) this.mFilters.get(size)).second;
                    this.mRequestedRemotes.put(iBinder, remoteTransition);
                    break;
                }
                size--;
            }
        }
        RemoteTransition remoteTransition2 = remoteTransition;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -957464960872531856L, 1, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(remoteTransition2));
        }
        if (remoteTransition2 == null) {
            return false;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(transitionInfo, remoteTransition2, transitionFinishCallback, transaction2, iBinder);
        SurfaceControl.Transaction transactionCopyIfLocal = copyIfLocal(transaction, remoteTransition2.getRemoteTransition());
        if (transactionCopyIfLocal != transaction) {
            transitionInfo = transitionInfo.localRemoteCopy();
        }
        try {
            handleDeath(remoteTransition2.asBinder(), transitionFinishCallback);
            remoteTransition2.getRemoteTransition().startAnimation(iBinder, transitionInfo, transactionCopyIfLocal, anonymousClass1);
            transaction.clear();
            Transitions.setRunningRemoteTransitionDelegate(iBinder);
            return true;
        } catch (RemoteException e) {
            Log.e("ShellTransitions", "Error running remote transition.", e);
            if (transactionCopyIfLocal != transaction) {
                transactionCopyIfLocal.close();
            }
            transaction.apply();
            unhandleDeath(remoteTransition2.asBinder(), transitionFinishCallback);
            this.mRequestedRemotes.remove(iBinder);
            ShellExecutor shellExecutor = this.mMainExecutor;
            RemoteTransitionHandler$$ExternalSyntheticLambda0 remoteTransitionHandler$$ExternalSyntheticLambda0 = new RemoteTransitionHandler$$ExternalSyntheticLambda0(i);
            remoteTransitionHandler$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(remoteTransitionHandler$$ExternalSyntheticLambda0);
            return true;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimationState[] windowAnimationStateArr) {
        Transitions.TransitionHandler handlerForTakeover = getHandlerForTakeover(iBinder, transitionInfo);
        if (handlerForTakeover != null) {
            OneShotRemoteHandler oneShotRemoteHandler = (OneShotRemoteHandler) handlerForTakeover;
            oneShotRemoteHandler.mTransition = iBinder;
            return oneShotRemoteHandler.takeOverAnimation(iBinder, transitionInfo, transaction, transitionFinishCallback, windowAnimationStateArr);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 663903325472569099L, 1, Long.valueOf(transitionInfo.getDebugId()));
        }
        return false;
    }

    public final void unhandleDeath(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        synchronized (this.mDeathHandlers) {
            try {
                RemoteDeathHandler remoteDeathHandler = (RemoteDeathHandler) this.mDeathHandlers.get(iBinder);
                if (remoteDeathHandler == null) {
                    return;
                }
                if (transitionFinishCallback != null) {
                    remoteDeathHandler.mPendingFinishCallbacks.remove(transitionFinishCallback);
                }
                int i = remoteDeathHandler.mUsers - 1;
                remoteDeathHandler.mUsers = i;
                if (i == 0) {
                    if (!remoteDeathHandler.mPendingFinishCallbacks.isEmpty()) {
                        throw new IllegalStateException("Unhandling death for binder that still has pending finishCallback(s).");
                    }
                    iBinder.unlinkToDeath(remoteDeathHandler, 0);
                    this.mDeathHandlers.remove(iBinder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
