package com.android.systemui.qs.tiles;

import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.ProfilesTile;
import com.android.systemui.qs.tiles.ProfilesTile.ProfilesDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProfilesTile$$ExternalSyntheticLambda1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ ProfilesTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        DialogTransitionAnimator.Controller controllerM;
        ProfilesTile profilesTile = this.f$0;
        Expandable expandable = this.f$1;
        ProfilesTile.ProfilesDialog profilesDialog = profilesTile.new ProfilesDialog(profilesTile.mContext);
        if (expandable == null || ((KeyguardStateControllerImpl) profilesTile.mKeyguardStateController).mShowing || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "profiles", expandable)) == null) {
            profilesDialog.show();
        } else {
            profilesTile.mDialogTransitionAnimator.show(profilesDialog, controllerM, false);
        }
        return false;
    }
}
