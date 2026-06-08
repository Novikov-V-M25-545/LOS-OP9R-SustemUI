package com.android.wm.shell.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Slog;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleInstanceRemoteListener {
    public final RemoteCallable mCallableController;
    public IInterface mListener;
    public final AnonymousClass1 mListenerDeathRecipient;
    public final Consumer mOnRegisterCallback;
    public final Consumer mOnUnregisterCallback;

    /* JADX INFO: renamed from: com.android.wm.shell.common.SingleInstanceRemoteListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements IBinder.DeathRecipient {
        public /* synthetic */ SingleInstanceRemoteListener this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            RemoteCallable remoteCallable = this.this$0.mCallableController;
            ShellExecutor remoteCallExecutor = remoteCallable.getRemoteCallExecutor();
            SingleInstanceRemoteListener$1$$ExternalSyntheticLambda0 singleInstanceRemoteListener$1$$ExternalSyntheticLambda0 = new SingleInstanceRemoteListener$1$$ExternalSyntheticLambda0();
            singleInstanceRemoteListener$1$$ExternalSyntheticLambda0.f$0 = this;
            singleInstanceRemoteListener$1$$ExternalSyntheticLambda0.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) remoteCallExecutor).execute(singleInstanceRemoteListener$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface RemoteCall {
        void accept(Object obj);
    }

    public SingleInstanceRemoteListener(RemoteCallable remoteCallable, Consumer consumer, Consumer consumer2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListenerDeathRecipient = anonymousClass1;
        this.mCallableController = remoteCallable;
        this.mOnRegisterCallback = consumer;
        this.mOnUnregisterCallback = consumer2;
    }

    public final void call(RemoteCall remoteCall) {
        IInterface iInterface = this.mListener;
        if (iInterface == null) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
            return;
        }
        try {
            remoteCall.accept(iInterface);
        } catch (RemoteException e) {
            Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
        }
    }

    public final void register(IInterface iInterface) {
        IInterface iInterface2 = this.mListener;
        AnonymousClass1 anonymousClass1 = this.mListenerDeathRecipient;
        if (iInterface2 != null) {
            iInterface2.asBinder().unlinkToDeath(anonymousClass1, 0);
        }
        if (iInterface != null) {
            try {
                iInterface.asBinder().linkToDeath(anonymousClass1, 0);
            } catch (RemoteException unused) {
                Slog.e("SingleInstanceRemoteListener", "Failed to link to death");
                return;
            }
        }
        this.mListener = iInterface;
        this.mOnRegisterCallback.accept(this.mCallableController);
    }

    public final void unregister() {
        IInterface iInterface = this.mListener;
        if (iInterface != null) {
            iInterface.asBinder().unlinkToDeath(this.mListenerDeathRecipient, 0);
        }
        this.mListener = null;
        this.mOnUnregisterCallback.accept(this.mCallableController);
    }
}
