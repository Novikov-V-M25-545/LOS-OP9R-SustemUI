package com.android.systemui.statusbar.notification.interruption;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.NotificationInterruptStateProviderImpl;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VisualInterruptionFilter implements VisualInterruptionSuppressor {
    public final boolean isSpammy;
    public final String reason;
    public final Set types;
    public final UiEventLogger.UiEventEnum uiEventId;

    public VisualInterruptionFilter(Set set, String str, NotificationInterruptStateProviderImpl.NotificationInterruptEvent notificationInterruptEvent, int i) {
        notificationInterruptEvent = (i & 4) != 0 ? null : notificationInterruptEvent;
        boolean z = (i & 16) == 0;
        this.types = set;
        this.reason = str;
        this.uiEventId = notificationInterruptEvent;
        this.isSpammy = z;
    }

    public abstract boolean shouldSuppress(NotificationEntry notificationEntry);

    public VisualInterruptionFilter(Set set, String str) {
        this(set, str, null, 24);
    }
}
