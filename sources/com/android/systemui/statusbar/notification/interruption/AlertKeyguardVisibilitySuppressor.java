package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlertKeyguardVisibilitySuppressor extends VisualInterruptionFilter {
    public KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProvider;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public final boolean shouldSuppress(NotificationEntry notificationEntry) {
        return this.keyguardNotificationVisibilityProvider.shouldHideNotification(notificationEntry);
    }
}
