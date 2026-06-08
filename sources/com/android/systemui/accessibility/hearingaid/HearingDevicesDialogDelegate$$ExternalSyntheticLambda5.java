package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemUIDialog systemUIDialog;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog2 = this.f$1;
        hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_PAIR, hearingDevicesDialogDelegate.mLaunchSourceId, null);
        Intent intent = new Intent("android.settings.HEARING_DEVICES_PAIRING_SETTINGS").setPackage(hearingDevicesDialogDelegate.mQSSettingsPackageRepository.getSettingsPackageName());
        DialogTransitionAnimator dialogTransitionAnimator = hearingDevicesDialogDelegate.mDialogTransitionAnimator;
        dialogTransitionAnimator.getClass();
        DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, systemUIDialog2);
        if (anonymousClass1CreateActivityTransitionController$default == null && (systemUIDialog = hearingDevicesDialogDelegate.mDialog) != null) {
            systemUIDialog.dismiss();
        }
        hearingDevicesDialogDelegate.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, anonymousClass1CreateActivityTransitionController$default);
    }
}
