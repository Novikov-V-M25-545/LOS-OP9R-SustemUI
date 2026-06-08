package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.TextView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$3 implements DialogInterface.OnClickListener {
    public /* synthetic */ TextView $root;
    public /* synthetic */ AlertDialog.Builder $this_showDialog;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.$root.setText(this.$this_showDialog.getContext().getString(R.string.categories) + "\n" + this.$this_showDialog.getContext().getString(R.string.notification_alert_title));
        this.this$0.builder.tags = null;
    }
}
