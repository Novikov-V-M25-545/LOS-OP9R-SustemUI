package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorDialogController$initDialog$1$4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChannelEditorDialogController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.apply();
                this.this$0.done();
                break;
            default:
                ChannelEditorDialogController channelEditorDialogController = this.this$0;
                view.getClass();
                channelEditorDialogController.launchSettings(view);
                this.this$0.done();
                break;
        }
    }
}
