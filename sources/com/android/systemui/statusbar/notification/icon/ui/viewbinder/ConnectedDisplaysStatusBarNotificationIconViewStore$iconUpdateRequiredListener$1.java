package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.app.Notification;
import android.os.Trace;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.notification.NotificationContentDescription;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.icon.IconManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 {
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

    public final void onIconUpdateRequired(NotificationEntry notificationEntry) {
        ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore = this.this$0;
        StatusBarIconView statusBarIconViewIconView = connectedDisplaysStatusBarNotificationIconViewStore.iconView(notificationEntry.key);
        if (statusBarIconViewIconView == null) {
            return;
        }
        IconManager iconManager = connectedDisplaysStatusBarNotificationIconViewStore.iconManager;
        iconManager.getClass();
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "IconManager.updateSbIcon");
        }
        try {
            if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
            }
            StatusBarIcon statusBarIcon = (StatusBarIcon) iconManager.getIconDescriptors(notificationEntry).component1();
            Notification notification = notificationEntry.mSbn.getNotification();
            statusBarIconViewIconView.setNotification(notificationEntry.mSbn, notification != null ? NotificationContentDescription.contentDescForNotification(iconManager.iconBuilder.context, notification) : null);
            iconManager.setIcon(notificationEntry, statusBarIcon, statusBarIconViewIconView);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
