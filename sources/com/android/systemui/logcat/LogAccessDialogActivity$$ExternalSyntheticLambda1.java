package com.android.systemui.logcat;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LogAccessDialogActivity$$ExternalSyntheticLambda1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ LogAccessDialogActivity f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        LogAccessDialogActivity logAccessDialogActivity = this.f$0;
        logAccessDialogActivity.mAlert = null;
        logAccessDialogActivity.finish();
    }
}
