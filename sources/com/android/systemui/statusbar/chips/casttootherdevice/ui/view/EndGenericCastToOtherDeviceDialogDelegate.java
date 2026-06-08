package com.android.systemui.statusbar.chips.casttootherdevice.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EndGenericCastToOtherDeviceDialogDelegate implements SystemUIDialog.Delegate {
    public Context context;
    public String deviceName;
    public EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public Function0 stopAction;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        View decorView;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        String str = this.deviceName;
        String string = str != null ? this.context.getString(R.string.cast_to_other_device_stop_dialog_message_generic_with_device, str) : this.context.getString(R.string.cast_to_other_device_stop_dialog_message_generic);
        string.getClass();
        DialogCuj dialogCuj = CastToOtherDeviceChipViewModel.DIALOG_CUJ;
        systemUIDialog.setIcon(R.drawable.ic_cast_connected);
        systemUIDialog.setTitle(R.string.cast_to_other_device_stop_dialog_title);
        systemUIDialog.setMessage(string);
        systemUIDialog.setNegativeButton(R.string.close_dialog_button, null, true);
        systemUIDialog.setPositiveButton(R.string.cast_to_other_device_stop_dialog_button, this.endMediaProjectionDialogHelper.wrapStopAction(this.stopAction));
        Window window = systemUIDialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setAccessibilityDataSensitive(1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        return this.endMediaProjectionDialogHelper.createDialog(this.context, this);
    }
}
