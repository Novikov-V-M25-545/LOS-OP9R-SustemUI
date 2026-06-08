package com.android.systemui.recordissue;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$1$2 implements View.OnClickListener {
    public /* synthetic */ TextView $this_apply;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = this.this$0;
        TextView textView = this.$this_apply;
        Context context = textView.getContext();
        CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda1 customTraceSettingsDialogDelegate$$ExternalSyntheticLambda1 = new CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda1();
        customTraceSettingsDialogDelegate$$ExternalSyntheticLambda1.f$0 = customTraceSettingsDialogDelegate;
        customTraceSettingsDialogDelegate$$ExternalSyntheticLambda1.f$1 = textView;
        VarHandle.storeStoreFence();
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_SystemUI_Dialog_Alert);
        customTraceSettingsDialogDelegate$$ExternalSyntheticLambda1.invoke(builder);
        AlertDialog alertDialogCreate = builder.create();
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        alertDialogCreate.show();
    }
}
