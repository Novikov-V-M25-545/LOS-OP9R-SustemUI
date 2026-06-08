package com.android.wm.shell.desktopmode;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer$showIndicator$1 implements Runnable {
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ SurfaceControl $taskSurface;
    public /* synthetic */ VisualIndicatorViewContainer this$0;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$showIndicator$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SyncTransactionQueue.TransactionRunnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SurfaceControl.Transaction $t;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
        public final void runWithTransaction(SurfaceControl.Transaction transaction) {
            switch (this.$r8$classId) {
                case 0:
                    transaction.merge(this.$t);
                    this.$t.close();
                    break;
                default:
                    transaction.merge(this.$t);
                    this.$t.close();
                    break;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.indicatorLeash = this.$leash;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.show(this.this$0.indicatorLeash);
        transaction.setRelativeLayer(this.this$0.indicatorLeash, this.$taskSurface, -1);
        SyncTransactionQueue syncTransactionQueue = this.this$0.syncQueue;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$t = transaction;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(anonymousClass1);
    }
}
