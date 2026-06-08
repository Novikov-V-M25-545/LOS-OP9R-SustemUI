package com.android.systemui.reardisplay;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RearDisplayDialogController$$ExternalSyntheticLambda2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ RearDisplayDialogController f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        RearDisplayDialogController rearDisplayDialogController = this.f$0;
        if (rearDisplayDialogController.mServiceNotified) {
            return;
        }
        rearDisplayDialogController.closeOverlayAndNotifyService(true);
    }
}
