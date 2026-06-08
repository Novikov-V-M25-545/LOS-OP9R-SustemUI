package com.android.systemui.recordissue;

import android.app.Dialog;
import android.view.Window;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCapturePermissionDialogDelegate implements SystemUIDialog.Delegate {
    public SystemUIDialog.Factory dialogFactory;
    public IssueRecordingState state;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setIcon(R.drawable.ic_screenrecord);
        systemUIDialog.setTitle(R.string.screenrecord_permission_dialog_title);
        systemUIDialog.setMessage(R.string.screenrecord_permission_dialog_warning_entire_screen);
        ScreenCapturePermissionDialogDelegate$beforeCreate$1$1 screenCapturePermissionDialogDelegate$beforeCreate$1$1 = new ScreenCapturePermissionDialogDelegate$beforeCreate$1$1();
        screenCapturePermissionDialogDelegate$beforeCreate$1$1.$this_apply = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setNegativeButton(R.string.slice_permission_deny, screenCapturePermissionDialogDelegate$beforeCreate$1$1, true);
        ScreenCapturePermissionDialogDelegate$beforeCreate$1$2 screenCapturePermissionDialogDelegate$beforeCreate$1$2 = new ScreenCapturePermissionDialogDelegate$beforeCreate$1$2();
        screenCapturePermissionDialogDelegate$beforeCreate$1$2.this$0 = this;
        screenCapturePermissionDialogDelegate$beforeCreate$1$2.$this_apply = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setPositiveButton(R.string.slice_permission_allow, screenCapturePermissionDialogDelegate$beforeCreate$1$2);
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
        }
        Window window2 = systemUIDialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.dialogFactory;
        return factory.create(factory.mContext, this);
    }
}
