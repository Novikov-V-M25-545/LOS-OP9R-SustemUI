package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.content.Context;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$startRemovingApp$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ CharSequence $appName;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        ComponentName componentName = this.$componentName;
        CharSequence charSequence = this.$appName;
        SystemUIDialog systemUIDialog = controlsUiControllerImpl.removeAppDialog;
        if (systemUIDialog != null) {
            systemUIDialog.cancel();
        }
        ControlsDialogsFactory controlsDialogsFactory = controlsUiControllerImpl.dialogsFactory;
        Context context = controlsUiControllerImpl.context;
        ControlsUiControllerImpl$showAppRemovalDialog$1 controlsUiControllerImpl$showAppRemovalDialog$1 = new ControlsUiControllerImpl$showAppRemovalDialog$1();
        controlsUiControllerImpl$showAppRemovalDialog$1.this$0 = controlsUiControllerImpl;
        controlsUiControllerImpl$showAppRemovalDialog$1.$componentName = componentName;
        VarHandle.storeStoreFence();
        ControlsDialogsFactory$createRemoveAppDialog$listener$1 controlsDialogsFactory$createRemoveAppDialog$listener$1 = new ControlsDialogsFactory$createRemoveAppDialog$listener$1();
        controlsDialogsFactory$createRemoveAppDialog$listener$1.$response = controlsUiControllerImpl$showAppRemovalDialog$1;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreate = controlsDialogsFactory.dialogFactory.create(context);
        systemUIDialogCreate.setTitle(context.getString(R.string.controls_panel_remove_app_authorization, charSequence));
        systemUIDialogCreate.setCanceledOnTouchOutside(true);
        ControlsDialogsFactory$createRemoveAppDialog$1$1 controlsDialogsFactory$createRemoveAppDialog$1$1 = new ControlsDialogsFactory$createRemoveAppDialog$1$1();
        controlsDialogsFactory$createRemoveAppDialog$1$1.$response = controlsUiControllerImpl$showAppRemovalDialog$1;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setOnCancelListener(controlsDialogsFactory$createRemoveAppDialog$1$1);
        systemUIDialogCreate.setPositiveButton(R.string.controls_dialog_remove, controlsDialogsFactory$createRemoveAppDialog$listener$1);
        systemUIDialogCreate.setNeutralButton(R.string.cancel, controlsDialogsFactory$createRemoveAppDialog$listener$1, true);
        systemUIDialogCreate.show();
        controlsUiControllerImpl.removeAppDialog = systemUIDialogCreate;
        return true;
    }
}
