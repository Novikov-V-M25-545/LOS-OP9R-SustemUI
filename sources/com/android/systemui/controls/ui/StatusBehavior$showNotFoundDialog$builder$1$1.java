package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.service.controls.Control;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBehavior$showNotFoundDialog$builder$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ControlViewHolder $cvh;
    public /* synthetic */ ControlWithState $cws;
    public /* synthetic */ AlertDialog.Builder $this_apply;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        PendingIntent appIntent;
        try {
            Bundle bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
            Control control = this.$cws.control;
            if (control != null && (appIntent = control.getAppIntent()) != null) {
                appIntent.send(bundle);
            }
            this.$this_apply.getContext().sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (PendingIntent.CanceledException unused) {
            this.$cvh.setErrorStatus();
        }
        dialogInterface.dismiss();
    }
}
