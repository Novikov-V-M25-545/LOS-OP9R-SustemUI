package com.android.wm.shell.compatui;

import android.util.Log;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIWindowManagerAbstract$$ExternalSyntheticLambda2 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ CompatUIWindowManagerAbstract f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        CompatUIWindowManagerAbstract compatUIWindowManagerAbstract = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        SurfaceControl surfaceControl = compatUIWindowManagerAbstract.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            Log.w(compatUIWindowManagerAbstract.getClass().getSimpleName(), "The leash has been released.");
        } else {
            transaction.setPosition(compatUIWindowManagerAbstract.mLeash, i, i2);
        }
    }
}
