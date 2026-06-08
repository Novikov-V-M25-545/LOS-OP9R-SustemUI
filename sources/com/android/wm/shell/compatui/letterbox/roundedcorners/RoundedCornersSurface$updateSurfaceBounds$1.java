package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RoundedCornersSurface$updateSurfaceBounds$1 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ Rect $bounds;
    public /* synthetic */ RoundedCornersSurface this$0;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.this$0.leash;
        if (surfaceControl != null) {
            if (!surfaceControl.isValid()) {
                surfaceControl = null;
            }
            if (surfaceControl == null) {
                return;
            }
            Rect rect = this.$bounds;
            transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(surfaceControl, this.$bounds.width(), this.$bounds.height());
        }
    }
}
