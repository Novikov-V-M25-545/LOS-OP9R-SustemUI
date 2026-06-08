package com.android.systemui.statusbar.notification.logging;

import com.android.internal.logging.UiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public enum NotificationPanelLogger$NotificationPanelEvent implements UiEventLogger.UiEventEnum {
    NOTIFICATION_PANEL_OPEN_STATUS_BAR(200),
    NOTIFICATION_PANEL_OPEN_LOCKSCREEN(201),
    NOTIFICATION_DRAG(1226);

    private final int mId;

    NotificationPanelLogger$NotificationPanelEvent(int i) {
        this.mId = i;
    }

    public final int getId() {
        return this.mId;
    }
}
