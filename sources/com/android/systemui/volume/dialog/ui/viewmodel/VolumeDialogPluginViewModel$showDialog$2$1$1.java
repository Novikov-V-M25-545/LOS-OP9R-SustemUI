package com.android.systemui.volume.dialog.ui.viewmodel;

import android.content.DialogInterface;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogPluginViewModel$showDialog$2$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ SafeContinuation $continuation;
    public /* synthetic */ VolumeDialogPluginViewModel this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.dialogVisibilityInteractor.dismissDialog(0);
        this.$continuation.resumeWith(Unit.INSTANCE);
    }
}
