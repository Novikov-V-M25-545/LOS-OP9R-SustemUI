package com.android.systemui.statusbar.chips.casttootherdevice.ui.view;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EndCastScreenToOtherDeviceDialogDelegate implements SystemUIDialog.Delegate {
    public Context context;
    public EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public ProjectionChipModel.Projecting state;
    public Function0 stopAction;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        String string;
        View decorView;
        ComponentName component;
        String packageName;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        EndMediaProjectionDialogHelper endMediaProjectionDialogHelper = this.endMediaProjectionDialogHelper;
        DialogCuj dialogCuj = CastToOtherDeviceChipViewModel.DIALOG_CUJ;
        systemUIDialog.setIcon(R.drawable.ic_cast_connected);
        systemUIDialog.setTitle(R.string.cast_to_other_device_stop_dialog_title);
        ProjectionChipModel.Projecting projecting = this.state;
        String hostDeviceName = projecting.projectionState.getHostDeviceName();
        MediaProjectionState.Projecting projecting2 = projecting.projectionState;
        if (projecting2 instanceof MediaProjectionState.Projecting.SingleTask) {
            endMediaProjectionDialogHelper.getClass();
            Intent intent = ((MediaProjectionState.Projecting.SingleTask) projecting2).task.baseIntent;
            CharSequence appName = (intent == null || (component = intent.getComponent()) == null || (packageName = component.getPackageName()) == null) ? null : endMediaProjectionDialogHelper.getAppName(packageName);
            if (appName != null && hostDeviceName != null) {
                string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_specific_app_with_device, appName, hostDeviceName);
                string.getClass();
            } else if (appName != null) {
                string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_specific_app, appName);
                string.getClass();
            } else if (hostDeviceName != null) {
                string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_generic_with_device, hostDeviceName);
                string.getClass();
            } else {
                string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_generic);
                string.getClass();
            }
        } else if (hostDeviceName != null) {
            string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_entire_screen_with_device, hostDeviceName);
            string.getClass();
        } else {
            string = this.context.getString(R.string.cast_to_other_device_stop_dialog_message_entire_screen);
            string.getClass();
        }
        systemUIDialog.setMessage(string);
        systemUIDialog.setNegativeButton(R.string.close_dialog_button, null, true);
        systemUIDialog.setPositiveButton(R.string.cast_to_other_device_stop_dialog_button, endMediaProjectionDialogHelper.wrapStopAction(this.stopAction));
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
