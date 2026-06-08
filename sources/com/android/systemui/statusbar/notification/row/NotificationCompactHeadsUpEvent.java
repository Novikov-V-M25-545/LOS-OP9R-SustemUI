package com.android.systemui.statusbar.notification.row;

import com.android.internal.logging.UiEventLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationCompactHeadsUpEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ NotificationCompactHeadsUpEvent[] $VALUES;
    public static final NotificationCompactHeadsUpEvent NOTIFICATION_COMPACT_HUN_SHOWN;
    private int eventId;

    static {
        NotificationCompactHeadsUpEvent notificationCompactHeadsUpEvent = new NotificationCompactHeadsUpEvent("NOTIFICATION_COMPACT_HUN_SHOWN", 0);
        notificationCompactHeadsUpEvent.eventId = 1857;
        VarHandle.storeStoreFence();
        NOTIFICATION_COMPACT_HUN_SHOWN = notificationCompactHeadsUpEvent;
        NotificationCompactHeadsUpEvent[] notificationCompactHeadsUpEventArr = {notificationCompactHeadsUpEvent};
        $VALUES = notificationCompactHeadsUpEventArr;
        EnumEntriesKt.enumEntries(notificationCompactHeadsUpEventArr);
    }

    public static NotificationCompactHeadsUpEvent valueOf(String str) {
        return (NotificationCompactHeadsUpEvent) Enum.valueOf(NotificationCompactHeadsUpEvent.class, str);
    }

    public static NotificationCompactHeadsUpEvent[] values() {
        return (NotificationCompactHeadsUpEvent[]) $VALUES.clone();
    }

    public final int getId() {
        return this.eventId;
    }
}
