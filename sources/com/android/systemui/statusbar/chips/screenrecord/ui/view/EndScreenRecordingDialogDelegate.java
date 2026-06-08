package com.android.systemui.statusbar.chips.screenrecord.ui.view;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EndScreenRecordingDialogDelegate implements SystemUIDialog.Delegate {
    public Context context;
    public EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public ActivityManager.RunningTaskInfo recordedTask;
    public Function0 stopAction;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        View decorView;
        Intent intent;
        ComponentName component;
        String packageName;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        EndMediaProjectionDialogHelper endMediaProjectionDialogHelper = this.endMediaProjectionDialogHelper;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.recordedTask;
        endMediaProjectionDialogHelper.getClass();
        CharSequence appName = (runningTaskInfo == null || (intent = runningTaskInfo.baseIntent) == null || (component = intent.getComponent()) == null || (packageName = component.getPackageName()) == null) ? null : endMediaProjectionDialogHelper.getAppName(packageName);
        String string = appName != null ? this.context.getString(R.string.screenrecord_stop_dialog_message_specific_app, appName) : this.context.getString(R.string.screenrecord_stop_dialog_message);
        string.getClass();
        DialogCuj dialogCuj = ScreenRecordChipViewModel.DIALOG_CUJ;
        systemUIDialog.setIcon(R.drawable.ic_screenrecord);
        systemUIDialog.setTitle(R.string.screenrecord_stop_dialog_title);
        systemUIDialog.setMessage(string);
        systemUIDialog.setNegativeButton(R.string.close_dialog_button, null, true);
        systemUIDialog.setPositiveButton(R.string.screenrecord_stop_dialog_button, endMediaProjectionDialogHelper.wrapStopAction(this.stopAction));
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
