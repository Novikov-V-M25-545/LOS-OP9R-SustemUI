package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RoundedCornersSurface$release$2$1 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ SurfaceControl $currentLeash;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        transaction.remove(this.$currentLeash);
    }
}
