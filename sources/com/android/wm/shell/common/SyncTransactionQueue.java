package com.android.wm.shell.common;

import android.util.Slog;
import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import android.window.WindowContainerTransactionCallback;
import android.window.WindowOrganizer;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SyncTransactionQueue {
    public SyncCallback mInFlight;
    public ShellExecutor mMainExecutor;
    public SyncTransactionQueue$$ExternalSyntheticLambda0 mOnReplyTimeout;
    public ArrayList mQueue;
    public ArrayList mRunnables;
    public TransactionPool mTransactionPool;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SyncCallback extends WindowContainerTransactionCallback {
        public int mId = -1;
        public final WindowContainerTransaction mWCT;

        public SyncCallback(WindowContainerTransaction windowContainerTransaction) {
            this.mWCT = windowContainerTransaction;
        }

        public final void onTransactionReady(int i, SurfaceControl.Transaction transaction) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL, -2814372736326485080L, 1, Long.valueOf(i));
            }
            ShellExecutor shellExecutor = SyncTransactionQueue.this.mMainExecutor;
            SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 = new SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0();
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$0 = this;
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$1 = i;
            syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0.f$2 = transaction;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(syncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0);
        }

        public final void send() {
            SyncCallback syncCallback = SyncTransactionQueue.this.mInFlight;
            if (syncCallback == this) {
                return;
            }
            if (syncCallback != null) {
                throw new IllegalStateException("Sync Transactions must be serialized. In Flight: " + SyncTransactionQueue.this.mInFlight.mId + " - " + SyncTransactionQueue.this.mInFlight.mWCT);
            }
            try {
                this.mId = new WindowOrganizer().applySyncTransaction(this.mWCT, this);
                SyncTransactionQueue syncTransactionQueue = SyncTransactionQueue.this;
                syncTransactionQueue.mInFlight = this;
                ((HandlerExecutor) syncTransactionQueue.mMainExecutor).executeDelayed(syncTransactionQueue.mOnReplyTimeout, 5300L);
            } catch (RuntimeException e) {
                Slog.e("SyncTransactionQueue", "Send failed", e);
                onTransactionReady(this.mId, new SurfaceControl.Transaction());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TransactionRunnable {
        void runWithTransaction(SurfaceControl.Transaction transaction);
    }

    public final void queue(WindowContainerTransaction windowContainerTransaction) {
        if (windowContainerTransaction.isEmpty()) {
            return;
        }
        SyncCallback syncCallback = new SyncCallback(windowContainerTransaction);
        synchronized (this.mQueue) {
            try {
                this.mQueue.add(syncCallback);
                if (this.mQueue.size() == 1) {
                    syncCallback.send();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void runInSync(TransactionRunnable transactionRunnable) {
        synchronized (this.mQueue) {
            try {
                if (this.mInFlight != null) {
                    this.mRunnables.add(transactionRunnable);
                    return;
                }
                SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
                transactionRunnable.runWithTransaction(transactionAcquire);
                transactionAcquire.apply();
                this.mTransactionPool.release(transactionAcquire);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
