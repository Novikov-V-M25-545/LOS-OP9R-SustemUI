package com.android.systemui.reardisplay;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RearDisplayDialogController$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RearDisplayDialogController f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        RearDisplayDialogController rearDisplayDialogController = this.f$0;
        switch (i2) {
            case 0:
                rearDisplayDialogController.closeOverlayAndNotifyService(false);
                break;
            default:
                rearDisplayDialogController.closeOverlayAndNotifyService(true);
                break;
        }
    }
}
