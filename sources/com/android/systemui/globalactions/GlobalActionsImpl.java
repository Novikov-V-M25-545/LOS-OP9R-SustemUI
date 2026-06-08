package com.android.systemui.globalactions;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalActionsImpl implements GlobalActions, CommandQueue.Callbacks {
    public CommandQueue mCommandQueue;
    public Context mContext;
    public DeviceProvisionedController mDeviceProvisionedController;
    public boolean mDisabled;
    public GlobalActionsDialogLite mGlobalActionsDialog;
    public KeyguardStateController mKeyguardStateController;
    public ShadeController mShadeController;
    public ShutdownUi mShutdownUi;

    @Override // com.android.systemui.plugins.GlobalActions
    public final void destroy() {
        this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        this.mGlobalActionsDialog.destroy();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        boolean z2 = (i3 & 8) != 0;
        if (i != this.mContext.getDisplayId() || z2 == this.mDisabled) {
            return;
        }
        this.mDisabled = z2;
        if (z2) {
            GlobalActionsDialogLite globalActionsDialogLite = this.mGlobalActionsDialog;
            globalActionsDialogLite.mHandler.removeMessages(0);
            globalActionsDialogLite.mHandler.sendEmptyMessage(0);
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void showGlobalActions(GlobalActions.GlobalActionsManager globalActionsManager) {
        if (this.mDisabled) {
            return;
        }
        this.mGlobalActionsDialog.showOrHideDialog(((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get(), null, this.mContext.getDisplayId());
    }

    @Override // com.android.systemui.plugins.GlobalActions
    public final void showShutdownUi(boolean z, String str, boolean z2) {
        ShutdownUi shutdownUi = this.mShutdownUi;
        shutdownUi.getClass();
        ScrimDrawable scrimDrawable = new ScrimDrawable();
        Dialog dialog = new Dialog(shutdownUi.mContext, R.style.Theme_SystemUI_Dialog_GlobalActions);
        scrimDrawable.setAlpha((int) (shutdownUi.mContext.getResources().getFloat(R.dimen.shutdown_scrim_behind_alpha) * 255.0f));
        Window window = dialog.getWindow();
        window.requestFeature(1);
        window.getAttributes().systemUiVisibility |= 1792;
        window.getDecorView();
        window.getAttributes().width = -1;
        window.getAttributes().height = -1;
        window.getAttributes().layoutInDisplayCutoutMode = 3;
        window.setType(2020);
        window.getAttributes().setFitInsetsTypes(0);
        window.clearFlags(2);
        window.addFlags(17629472);
        window.setBackgroundDrawable(scrimDrawable);
        window.setWindowAnimations(R.style.Animation_ShutdownUi);
        dialog.setContentView(shutdownUi.getShutdownDialogContent(z));
        dialog.setCancelable(false);
        int color = shutdownUi.mContext.getResources().getColor(R.color.global_actions_shutdown_ui_text, shutdownUi.mContext.getTheme());
        ((ProgressBar) dialog.findViewById(android.R.id.progress)).getIndeterminateDrawable().setTint(color);
        TextView textView = (TextView) dialog.findViewById(android.R.id.text1);
        TextView textView2 = (TextView) dialog.findViewById(android.R.id.text2);
        textView.setTextColor(color);
        textView2.setTextColor(color);
        Typeface typefaceCreate = Typeface.create("variable-label-large-emphasized", 0);
        textView.setTypeface(typefaceCreate);
        textView2.setTypeface(typefaceCreate);
        textView2.setText(shutdownUi.getRebootMessage(z, str, z2));
        String reasonMessage = shutdownUi.getReasonMessage(str, z2);
        if (reasonMessage != null) {
            textView.setVisibility(0);
            textView.setText(reasonMessage);
        }
        dialog.show();
        this.mShadeController.instantCollapseShade();
    }
}
