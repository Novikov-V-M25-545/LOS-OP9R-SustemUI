package com.android.systemui.statusbar.notification.row;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorDialogController$initDialog$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ ChannelEditorDialogController this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        OnChannelEditorDialogFinishedListener onChannelEditorDialogFinishedListener = this.this$0.onFinishListener;
        if (onChannelEditorDialogFinishedListener != null) {
            onChannelEditorDialogFinishedListener.onChannelEditorDialogFinished();
        }
    }
}
