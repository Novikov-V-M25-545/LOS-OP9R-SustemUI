package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.VisibilityLocationProvider;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$$ExternalSyntheticLambda9;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisibilityLocationProviderDelegator implements VisibilityLocationProvider {
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda9 delegate;

    @Override // com.android.systemui.statusbar.notification.VisibilityLocationProvider
    public final boolean isInVisibleLocation(NotificationEntry notificationEntry) {
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda9 notificationStackScrollLayoutController$$ExternalSyntheticLambda9 = this.delegate;
        if (notificationStackScrollLayoutController$$ExternalSyntheticLambda9 != null) {
            return notificationStackScrollLayoutController$$ExternalSyntheticLambda9.isInVisibleLocation(notificationEntry);
        }
        throw new IllegalArgumentException("delegate not initialized");
    }
}
