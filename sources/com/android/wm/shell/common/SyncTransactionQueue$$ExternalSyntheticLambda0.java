package com.android.wm.shell.common;

import android.util.Slog;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SyncTransactionQueue$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SyncTransactionQueue f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SyncTransactionQueue syncTransactionQueue = this.f$0;
        synchronized (syncTransactionQueue.mQueue) {
            try {
                SyncTransactionQueue.SyncCallback syncCallback = syncTransactionQueue.mInFlight;
                if (syncCallback != null && syncTransactionQueue.mQueue.contains(syncCallback)) {
                    Slog.w("SyncTransactionQueue", "Sync Transaction timed-out: " + syncTransactionQueue.mInFlight.mWCT);
                    SyncTransactionQueue.SyncCallback syncCallback2 = syncTransactionQueue.mInFlight;
                    syncCallback2.onTransactionReady(syncCallback2.mId, new SurfaceControl.Transaction());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
