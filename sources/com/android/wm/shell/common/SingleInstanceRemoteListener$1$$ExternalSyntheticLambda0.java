package com.android.wm.shell.common;

import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SingleInstanceRemoteListener$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SingleInstanceRemoteListener.AnonymousClass1 f$0;
    public /* synthetic */ RemoteCallable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SingleInstanceRemoteListener.AnonymousClass1 anonymousClass1 = this.f$0;
        RemoteCallable remoteCallable = this.f$1;
        SingleInstanceRemoteListener singleInstanceRemoteListener = anonymousClass1.this$0;
        singleInstanceRemoteListener.mListener = null;
        singleInstanceRemoteListener.mOnUnregisterCallback.accept(remoteCallable);
    }
}
