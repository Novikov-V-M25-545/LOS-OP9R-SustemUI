package com.android.wm.shell.bubbles;

import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleEntry {
    public boolean mIsDismissable;
    public NotificationListenerService.Ranking mRanking;
    public StatusBarNotification mSbn;
    public boolean mShouldSuppressNotificationDot;
    public boolean mShouldSuppressNotificationList;
    public boolean mShouldSuppressPeek;

    public final Notification.BubbleMetadata getBubbleMetadata() {
        return this.mSbn.getNotification().getBubbleMetadata();
    }

    public final boolean isBubble() {
        return (this.mSbn.getNotification().flags & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0;
    }

    public final void setFlagBubble(boolean z) {
        isBubble();
        if (!z) {
            this.mSbn.getNotification().flags &= -4097;
        } else if (getBubbleMetadata() != null && this.mRanking.canBubble()) {
            this.mSbn.getNotification().flags |= LineageHardwareManager.FEATURE_AUTO_CONTRAST;
        }
        isBubble();
    }
}
