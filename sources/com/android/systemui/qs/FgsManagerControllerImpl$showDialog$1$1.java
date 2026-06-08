package com.android.systemui.qs;

import android.content.DialogInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$showDialog$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ RecyclerView $recyclerView;
    public /* synthetic */ FgsManagerControllerImpl this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        fgsManagerControllerImpl.newChangesSinceDialogWasDismissed = false;
        Object obj = fgsManagerControllerImpl.lock;
        RecyclerView recyclerView = this.$recyclerView;
        synchronized (obj) {
            fgsManagerControllerImpl.dialog = null;
            recyclerView.setAdapter(null);
            fgsManagerControllerImpl.updateAppItemsLocked(false);
        }
        FgsManagerControllerImpl fgsManagerControllerImpl2 = this.this$0;
        for (ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1 foregroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1 : fgsManagerControllerImpl2.onDialogDismissedListeners) {
            Executor executor = fgsManagerControllerImpl2.mainExecutor;
            FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(2);
            fgsManagerControllerImpl$updateAppItems$4.this$0 = foregroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1;
            VarHandle.storeStoreFence();
            executor.execute(fgsManagerControllerImpl$updateAppItems$4);
        }
    }
}
