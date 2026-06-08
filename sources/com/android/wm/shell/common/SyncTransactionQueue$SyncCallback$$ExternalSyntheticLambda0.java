package com.android.wm.shell.common;

import android.util.Slog;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SyncTransactionQueue.SyncCallback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SyncTransactionQueue.SyncCallback syncCallback = this.f$0;
        int i = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        synchronized (SyncTransactionQueue.this.mQueue) {
            try {
                if (syncCallback.mId != i) {
                    Slog.e("SyncTransactionQueue", "Got an unexpected onTransactionReady. Expected " + syncCallback.mId + " but got " + i);
                    return;
                }
                SyncTransactionQueue syncTransactionQueue = SyncTransactionQueue.this;
                syncTransactionQueue.mInFlight = null;
                ((HandlerExecutor) syncTransactionQueue.mMainExecutor).removeCallbacks(syncTransactionQueue.mOnReplyTimeout);
                SyncTransactionQueue.this.mQueue.remove(syncCallback);
                SyncTransactionQueue syncTransactionQueue2 = SyncTransactionQueue.this;
                int size = syncTransactionQueue2.mRunnables.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((SyncTransactionQueue.TransactionRunnable) syncTransactionQueue2.mRunnables.get(i2)).runWithTransaction(transaction);
                }
                syncTransactionQueue2.mRunnables.subList(0, size).clear();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL, -1043029834526673881L, 1, Long.valueOf(i));
                }
                transaction.apply();
                transaction.close();
                if (!SyncTransactionQueue.this.mQueue.isEmpty()) {
                    ((SyncTransactionQueue.SyncCallback) SyncTransactionQueue.this.mQueue.get(0)).send();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
