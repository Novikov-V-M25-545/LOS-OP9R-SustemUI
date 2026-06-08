package com.android.systemui.screencapture.record.smallscreen.ui;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackbarDialogDelegate implements DialogDelegate {
    public PostRecordSnackbarDialogs$$ExternalSyntheticLambda1 onDismissed;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.SnackbarDialogDelegate$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ SnackbarDialogDelegate this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.onDismissed.invoke();
        }
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final /* bridge */ /* synthetic */ int getHeight(SystemUIDialog systemUIDialog) {
        return -2;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final /* bridge */ /* synthetic */ int getWidth(SystemUIDialog systemUIDialog) {
        return -2;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnDismissListener(anonymousClass1);
        Window window = systemUIDialog.getWindow();
        window.getClass();
        window.setGravity(49);
        window.addFlags(R.string.config_systemAutomotiveCluster);
        window.addPrivateFlags(536870912);
        window.setWindowAnimations(-1);
    }
}
