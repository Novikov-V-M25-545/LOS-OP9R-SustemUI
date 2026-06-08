package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda30 implements Runnable {
    public /* synthetic */ QSSecurityFooterUtils f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ Expandable f$3;

    @Override // java.lang.Runnable
    public final void run() {
        QSSecurityFooterUtils qSSecurityFooterUtils = this.f$0;
        String string = this.f$1;
        View view = this.f$2;
        Expandable expandable = this.f$3;
        qSSecurityFooterUtils.getClass();
        SystemUIDialog systemUIDialog = new SystemUIDialog(0, qSSecurityFooterUtils.mShadeDialogContextInteractor.getContext(), true);
        qSSecurityFooterUtils.mDialog = systemUIDialog;
        systemUIDialog.requestWindowFeature(1);
        qSSecurityFooterUtils.mDialog.setButton(-1, qSSecurityFooterUtils.mContext.getString(R.string.ok), qSSecurityFooterUtils);
        SystemUIDialog systemUIDialog2 = qSSecurityFooterUtils.mDialog;
        if (!qSSecurityFooterUtils.mShouldUseSettingsButton.get()) {
            string = ((SecurityControllerImpl) qSSecurityFooterUtils.mSecurityController).isParentalControlsEnabled() ? qSSecurityFooterUtils.mContext.getString(R.string.monitoring_button_view_controls) : null;
        }
        systemUIDialog2.setButton(-2, string, qSSecurityFooterUtils);
        qSSecurityFooterUtils.mDialog.setView(view);
        DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "managed_device_info", expandable) : null;
        if (controllerM != null) {
            qSSecurityFooterUtils.mDialogTransitionAnimator.show(qSSecurityFooterUtils.mDialog, controllerM, false);
        } else {
            qSSecurityFooterUtils.mDialog.show();
        }
    }
}
