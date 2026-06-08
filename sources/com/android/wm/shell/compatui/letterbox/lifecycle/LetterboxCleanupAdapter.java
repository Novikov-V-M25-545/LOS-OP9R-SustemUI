package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxCleanupAdapter implements ShellTaskOrganizer.TaskVanishedListener {
    public final MixedLetterboxController letterboxController;
    public final TransactionSupplier transactionSupplier;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxCleanupAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellTaskOrganizer $shellTaskOrganizer;
        public /* synthetic */ LetterboxCleanupAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$shellTaskOrganizer.addTaskVanishedListener(this.this$0);
        }
    }

    public LetterboxCleanupAdapter(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TransactionSupplier transactionSupplier, MixedLetterboxController mixedLetterboxController) {
        this.transactionSupplier = transactionSupplier;
        this.letterboxController = mixedLetterboxController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$shellTaskOrganizer = shellTaskOrganizer;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.transactionSupplier.getClass();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        LetterboxKey letterboxKey = new LetterboxKey(runningTaskInfo.displayId, runningTaskInfo.taskId);
        MixedLetterboxController mixedLetterboxController = this.letterboxController;
        mixedLetterboxController.destroyLetterboxSurface(letterboxKey, transaction);
        transaction.apply();
        mixedLetterboxController.dump();
    }
}
