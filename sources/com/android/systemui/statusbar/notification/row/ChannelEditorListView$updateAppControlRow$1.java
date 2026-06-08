package com.android.systemui.statusbar.notification.row;

import android.widget.CompoundButton;
import android.widget.TextView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorListView$updateAppControlRow$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ ChannelEditorListView this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        ChannelEditorDialogController channelEditorDialogController = this.this$0.controller;
        if (channelEditorDialogController == null) {
            channelEditorDialogController = null;
        }
        channelEditorDialogController.appNotificationsEnabled = z;
        ChannelEditorDialog channelEditorDialog = channelEditorDialogController.dialog;
        ChannelEditorDialog channelEditorDialog2 = channelEditorDialog != null ? channelEditorDialog : null;
        boolean z2 = (channelEditorDialogController.edits.isEmpty() && Boolean.valueOf(channelEditorDialogController.appNotificationsEnabled).equals(channelEditorDialogController.appNotificationsCurrentlyEnabled)) ? false : true;
        TextView textView = (TextView) channelEditorDialog2.findViewById(R.id.done_button);
        if (textView != null) {
            textView.setText(z2 ? R.string.inline_ok_button : R.string.inline_done_button);
        }
        this.this$0.updateRows();
    }
}
