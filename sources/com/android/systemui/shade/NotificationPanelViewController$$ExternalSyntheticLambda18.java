package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.DynamicPrivacyController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda18 implements DynamicPrivacyController.Listener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // com.android.systemui.statusbar.notification.DynamicPrivacyController.Listener
    public final void onDynamicPrivacyChanged() {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        if (notificationPanelViewController.mLinearDarkAmount != 0.0f) {
            return;
        }
        notificationPanelViewController.mAnimateNextPositionUpdate = true;
    }
}
