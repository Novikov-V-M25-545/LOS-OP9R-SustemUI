package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda0 implements NotificationLockscreenUserManager.NotificationStateChangedListener {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.NotificationStateChangedListener
    public final void onNotificationStateChanged() {
        this.f$0.updateSensitivenessWithAnimation(false);
    }
}
