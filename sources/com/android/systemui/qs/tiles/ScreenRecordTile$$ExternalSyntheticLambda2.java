package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ Dialog f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenRecordTile screenRecordTile = this.f$0;
        Expandable expandable = this.f$1;
        Dialog dialog = this.f$2;
        if (expandable == null || ((KeyguardStateControllerImpl) screenRecordTile.mKeyguardStateController).mShowing) {
            dialog.show();
            return;
        }
        DialogTransitionAnimator.Controller controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "screen_record", expandable);
        if (controllerM != null) {
            screenRecordTile.mDialogTransitionAnimator.show(dialog, controllerM, true);
        } else {
            dialog.show();
        }
    }
}
