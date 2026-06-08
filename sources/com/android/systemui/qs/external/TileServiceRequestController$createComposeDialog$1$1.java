package com.android.systemui.qs.external;

import android.content.DialogInterface;
import com.android.systemui.qs.external.TileServiceRequestController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController$createComposeDialog$1$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ TileServiceRequestController.SingleShotConsumer $responseHandler;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.$responseHandler.accept(3);
    }
}
