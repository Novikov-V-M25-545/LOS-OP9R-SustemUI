package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingUserActionInteractor$showPrompt$dismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ SystemUIDialog $dialog;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ IssueRecordingUserActionInteractor this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        DialogTransitionAnimator.Controller controllerM;
        SystemUIDialog systemUIDialog = this.$dialog;
        IssueRecordingUserActionInteractor issueRecordingUserActionInteractor = this.this$0;
        Expandable expandable = this.$expandable;
        if (expandable == null || ((KeyguardStateControllerImpl) issueRecordingUserActionInteractor.keyguardStateController).mShowing || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "record_issue", expandable)) == null) {
            systemUIDialog.show();
        } else {
            DialogTransitionAnimator dialogTransitionAnimator = issueRecordingUserActionInteractor.dialogTransitionAnimator;
            TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
            dialogTransitionAnimator.show(systemUIDialog, controllerM, false);
        }
        return false;
    }
}
