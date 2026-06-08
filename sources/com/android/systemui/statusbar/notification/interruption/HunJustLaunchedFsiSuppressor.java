package com.android.systemui.statusbar.notification.interruption;

import android.os.SystemClock;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HunJustLaunchedFsiSuppressor extends VisualInterruptionFilter {
    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public final boolean shouldSuppress(NotificationEntry notificationEntry) {
        notificationEntry.getClass();
        return SystemClock.elapsedRealtime() < notificationEntry.lastFullScreenIntentLaunchTime + 2000;
    }
}
