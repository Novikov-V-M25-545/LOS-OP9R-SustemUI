package com.android.systemui.controls.management;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PanelConfirmationDialogFactory$createConfirmationDialog$1$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ ControlsProviderSelectorActivity$onAppSelected$1 $response;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.$response.accept(Boolean.FALSE);
    }
}
