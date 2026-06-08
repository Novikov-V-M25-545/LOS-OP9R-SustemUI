package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackbarManager {
    public static SnackbarManager snackbarManager;
    public Object lock;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.SnackbarManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Handler.Callback {
        public /* synthetic */ SnackbarManager this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager snackbarManager = this.this$0;
            if (message.obj != null) {
                throw new ClassCastException();
            }
            synchronized (snackbarManager.lock) {
                throw null;
            }
        }
    }

    public static SnackbarManager getInstance() {
        if (snackbarManager == null) {
            SnackbarManager snackbarManager2 = new SnackbarManager();
            snackbarManager2.lock = new Object();
            Looper mainLooper = Looper.getMainLooper();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = snackbarManager2;
            VarHandle.storeStoreFence();
            new Handler(mainLooper, anonymousClass1);
            VarHandle.storeStoreFence();
            snackbarManager = snackbarManager2;
        }
        return snackbarManager;
    }
}
