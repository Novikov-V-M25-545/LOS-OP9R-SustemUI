package com.android.systemui.statusbar.notification.row;

import com.android.internal.logging.UiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
enum NotificationFeedbackEvent implements UiEventLogger.UiEventEnum {
    NOTIFICATION_FEEDBACK_BUNDLE(2280),
    NOTIFICATION_FEEDBACK_CONVERSATION(2281);

    private final int mId;

    NotificationFeedbackEvent(int i) {
        this.mId = i;
    }

    public final int getId() {
        return this.mId;
    }
}
