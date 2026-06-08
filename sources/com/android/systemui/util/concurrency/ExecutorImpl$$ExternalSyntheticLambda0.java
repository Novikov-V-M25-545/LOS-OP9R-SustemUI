package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Message;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExecutorImpl$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ ExecutorImpl f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        this.f$0.getClass();
        if (message.what == 0) {
            ((ExecutorImpl.ExecutionToken) message.obj).runnable.run();
            return true;
        }
        throw new IllegalStateException("Unrecognized message: " + message.what);
    }
}
