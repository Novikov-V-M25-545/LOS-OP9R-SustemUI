package com.android.systemui.controls.ui;

import android.R;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.service.controls.Control;
import android.view.ViewGroup;
import android.view.Window;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBehavior implements Behavior {
    public ControlViewHolder cvh;

    public static final void access$showNotFoundDialog(StatusBehavior statusBehavior, ControlViewHolder controlViewHolder, ControlWithState controlWithState) {
        PackageManager packageManager = controlViewHolder.context.getPackageManager();
        CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(controlWithState.componentName.getPackageName(), 128));
        AlertDialog.Builder builder = new AlertDialog.Builder(controlViewHolder.context, R.style.Theme.DeviceDefault.Dialog.Alert);
        Resources resources = controlViewHolder.context.getResources();
        builder.setTitle(resources.getString(com.android.wm.shell.R.string.controls_error_removed_title));
        builder.setMessage(resources.getString(com.android.wm.shell.R.string.controls_error_removed_message, controlViewHolder.title.getText(), applicationLabel));
        StatusBehavior$showNotFoundDialog$builder$1$1 statusBehavior$showNotFoundDialog$builder$1$1 = new StatusBehavior$showNotFoundDialog$builder$1$1();
        statusBehavior$showNotFoundDialog$builder$1$1.$cws = controlWithState;
        statusBehavior$showNotFoundDialog$builder$1$1.$this_apply = builder;
        statusBehavior$showNotFoundDialog$builder$1$1.$cvh = controlViewHolder;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(com.android.wm.shell.R.string.controls_open_app, statusBehavior$showNotFoundDialog$builder$1$1);
        builder.setNegativeButton(R.string.cancel, StatusBehavior$showNotFoundDialog$builder$1$2.INSTANCE);
        AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2020);
        }
        alertDialogCreate.show();
        controlViewHolder.visibleDialog = alertDialogCreate;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void bind(ControlWithState controlWithState, int i) {
        int i2;
        Control control = controlWithState.control;
        int status = control != null ? control.getStatus() : 0;
        if (status == 2) {
            ControlViewHolder controlViewHolder = this.cvh;
            if (controlViewHolder == null) {
                controlViewHolder = null;
            }
            ViewGroup viewGroup = controlViewHolder.layout;
            StatusBehavior$bind$msg$1 statusBehavior$bind$msg$1 = new StatusBehavior$bind$msg$1();
            statusBehavior$bind$msg$1.this$0 = this;
            statusBehavior$bind$msg$1.$cws = controlWithState;
            VarHandle.storeStoreFence();
            viewGroup.setOnClickListener(statusBehavior$bind$msg$1);
            ControlViewHolder controlViewHolder2 = this.cvh;
            if (controlViewHolder2 == null) {
                controlViewHolder2 = null;
            }
            ViewGroup viewGroup2 = controlViewHolder2.layout;
            StatusBehavior$bind$msg$2 statusBehavior$bind$msg$2 = new StatusBehavior$bind$msg$2();
            statusBehavior$bind$msg$2.this$0 = this;
            statusBehavior$bind$msg$2.$cws = controlWithState;
            VarHandle.storeStoreFence();
            viewGroup2.setOnLongClickListener(statusBehavior$bind$msg$2);
            i2 = com.android.wm.shell.R.string.controls_error_removed;
        } else if (status == 3) {
            i2 = com.android.wm.shell.R.string.controls_error_generic;
        } else if (status != 4) {
            ControlViewHolder controlViewHolder3 = this.cvh;
            if (controlViewHolder3 == null) {
                controlViewHolder3 = null;
            }
            controlViewHolder3.isLoading = true;
            i2 = R.string.lockscreen_access_pattern_cell_added;
        } else {
            i2 = com.android.wm.shell.R.string.controls_error_timeout;
        }
        ControlViewHolder controlViewHolder4 = this.cvh;
        ControlViewHolder controlViewHolder5 = controlViewHolder4 != null ? controlViewHolder4 : null;
        if (controlViewHolder4 == null) {
            controlViewHolder4 = null;
        }
        controlViewHolder5.setStatusText(controlViewHolder4.context.getString(i2), false);
        ControlViewHolder controlViewHolder6 = this.cvh;
        (controlViewHolder6 != null ? controlViewHolder6 : null).applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, false, true);
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void initialize(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }
}
