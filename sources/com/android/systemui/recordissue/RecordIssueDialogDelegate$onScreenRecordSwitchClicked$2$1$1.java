package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.widget.Switch;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Switch r0 = this.this$0.screenRecordSwitch;
        if (r0 == null) {
            r0 = null;
        }
        r0.setChecked(false);
    }
}
