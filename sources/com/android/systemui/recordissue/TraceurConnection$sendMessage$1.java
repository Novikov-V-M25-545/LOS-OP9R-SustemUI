package com.android.systemui.recordissue;

import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TraceurConnection$sendMessage$1 implements Runnable {
    public /* synthetic */ Message $msg;
    public /* synthetic */ TraceurConnection this$0;

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        Messenger messenger = this.this$0.binder;
        messenger.getClass();
        messenger.send(this.$msg);
    }
}
