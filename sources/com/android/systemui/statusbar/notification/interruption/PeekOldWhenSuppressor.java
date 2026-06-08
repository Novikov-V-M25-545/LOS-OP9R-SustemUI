package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekOldWhenSuppressor extends VisualInterruptionFilter {
    public SystemClock systemClock;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public final boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (notificationEntry.mSbn.getNotification().getWhen() > 0 && notificationEntry.mSbn.getNotification().fullScreenIntent == null && !notificationEntry.mSbn.getNotification().isForegroundService() && !notificationEntry.mSbn.getNotification().isUserInitiatedJob()) {
            ((SystemClockImpl) this.systemClock).getClass();
            if (System.currentTimeMillis() - notificationEntry.mSbn.getNotification().getWhen() >= 86400000) {
                return true;
            }
        }
        return false;
    }
}
