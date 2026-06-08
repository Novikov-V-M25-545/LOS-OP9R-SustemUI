package com.android.systemui.ambient.statusbar.ui;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda5 implements IndividualSensorPrivacyController.Callback {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) ambientStatusBarViewController.mSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(1);
        ambientStatusBarViewController.showIcon(3, R.string.camera_blocked_dream_overlay_content_description, individualSensorPrivacyControllerImpl.isSensorBlocked(2));
        ambientStatusBarViewController.showIcon(4, R.string.microphone_blocked_dream_overlay_content_description, zIsSensorBlocked);
    }
}
