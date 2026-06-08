package com.android.wm.shell.windowdecor;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeMenu$createMaximizeMenu$2 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ SurfaceControl.Transaction $t;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        transaction.merge(this.$t);
        this.$t.close();
    }
}
