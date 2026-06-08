package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DetailDialog$1$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DetailDialog this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dismiss();
                break;
            case 1:
                this.this$0.dismiss();
                break;
            default:
                this.this$0.dismiss();
                DetailDialog detailDialog = this.this$0;
                DetailDialog$4$1$action$1 detailDialog$4$1$action$1 = new DetailDialog$4$1$action$1();
                detailDialog$4$1$action$1.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                if (!detailDialog.keyguardStateController.isUnlocked()) {
                    this.this$0.activityStarter.dismissKeyguardThenExecute(detailDialog$4$1$action$1, null, true);
                } else {
                    detailDialog$4$1$action$1.onDismiss();
                }
                break;
        }
    }
}
