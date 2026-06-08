package com.android.systemui.notifications;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationAnimatedChipEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ NotificationAnimatedChipEvent[] $VALUES;
    public static final NotificationAnimatedChipEvent NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE;
    public static final NotificationAnimatedChipEvent NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE;
    private final int _id;

    static {
        NotificationAnimatedChipEvent notificationAnimatedChipEvent = new NotificationAnimatedChipEvent("NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE", 0, 2395);
        NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE = notificationAnimatedChipEvent;
        NotificationAnimatedChipEvent notificationAnimatedChipEvent2 = new NotificationAnimatedChipEvent("NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE", 1, 2396);
        NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE = notificationAnimatedChipEvent2;
        NotificationAnimatedChipEvent[] notificationAnimatedChipEventArr = {notificationAnimatedChipEvent, notificationAnimatedChipEvent2};
        $VALUES = notificationAnimatedChipEventArr;
        EnumEntriesKt.enumEntries(notificationAnimatedChipEventArr);
    }

    public NotificationAnimatedChipEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static NotificationAnimatedChipEvent valueOf(String str) {
        return (NotificationAnimatedChipEvent) Enum.valueOf(NotificationAnimatedChipEvent.class, str);
    }

    public static NotificationAnimatedChipEvent[] values() {
        return (NotificationAnimatedChipEvent[]) $VALUES.clone();
    }

    public final int getId() {
        return this._id;
    }
}
