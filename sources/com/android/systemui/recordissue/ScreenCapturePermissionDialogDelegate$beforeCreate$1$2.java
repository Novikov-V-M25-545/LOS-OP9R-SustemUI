package com.android.systemui.recordissue;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCapturePermissionDialogDelegate$beforeCreate$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ SystemUIDialog $this_apply;
    public /* synthetic */ ScreenCapturePermissionDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.state.getPrefs().edit().putBoolean("HasApprovedScreenRecord", true).apply();
        this.$this_apply.dismiss();
    }
}
