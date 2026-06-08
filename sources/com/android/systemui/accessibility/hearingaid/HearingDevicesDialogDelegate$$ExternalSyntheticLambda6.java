package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ View f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strFlattenToString;
        SystemUIDialog systemUIDialog;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        Intent intent = this.f$1;
        View view2 = this.f$2;
        DialogTransitionAnimator dialogTransitionAnimator = hearingDevicesDialogDelegate.mDialogTransitionAnimator;
        if (intent.getComponent() != null) {
            strFlattenToString = intent.getComponent().flattenToString();
        } else {
            strFlattenToString = intent.getPackage() + "/" + intent.getAction();
        }
        hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_RELATED_TOOL_CLICK, hearingDevicesDialogDelegate.mLaunchSourceId, strFlattenToString);
        dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, view2);
        if (anonymousClass1CreateActivityTransitionController$default == null && (systemUIDialog = hearingDevicesDialogDelegate.mDialog) != null) {
            systemUIDialog.dismiss();
        }
        hearingDevicesDialogDelegate.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, anonymousClass1CreateActivityTransitionController$default);
    }
}
