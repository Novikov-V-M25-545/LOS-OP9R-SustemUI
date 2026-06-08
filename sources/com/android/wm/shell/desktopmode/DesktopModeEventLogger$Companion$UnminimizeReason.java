package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$UnminimizeReason {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$UnminimizeReason[] $VALUES;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason ALT_TAB;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason APP_HANDLE_MENU_BUTTON;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason TASKBAR_MANAGE_WINDOW;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason TASKBAR_TAP;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason TASK_LAUNCH;
    public static final DesktopModeEventLogger$Companion$UnminimizeReason UNKNOWN;
    private final int reason;

    static {
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason = new DesktopModeEventLogger$Companion$UnminimizeReason("UNKNOWN", 0, 1);
        UNKNOWN = desktopModeEventLogger$Companion$UnminimizeReason;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason2 = new DesktopModeEventLogger$Companion$UnminimizeReason("TASKBAR_TAP", 1, 2);
        TASKBAR_TAP = desktopModeEventLogger$Companion$UnminimizeReason2;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason3 = new DesktopModeEventLogger$Companion$UnminimizeReason("ALT_TAB", 2, 3);
        ALT_TAB = desktopModeEventLogger$Companion$UnminimizeReason3;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason4 = new DesktopModeEventLogger$Companion$UnminimizeReason("TASK_LAUNCH", 3, 4);
        TASK_LAUNCH = desktopModeEventLogger$Companion$UnminimizeReason4;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason5 = new DesktopModeEventLogger$Companion$UnminimizeReason("APP_HANDLE_MENU_BUTTON", 4, 5);
        APP_HANDLE_MENU_BUTTON = desktopModeEventLogger$Companion$UnminimizeReason5;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason6 = new DesktopModeEventLogger$Companion$UnminimizeReason("TASKBAR_MANAGE_WINDOW", 5, 6);
        TASKBAR_MANAGE_WINDOW = desktopModeEventLogger$Companion$UnminimizeReason6;
        DesktopModeEventLogger$Companion$UnminimizeReason[] desktopModeEventLogger$Companion$UnminimizeReasonArr = {desktopModeEventLogger$Companion$UnminimizeReason, desktopModeEventLogger$Companion$UnminimizeReason2, desktopModeEventLogger$Companion$UnminimizeReason3, desktopModeEventLogger$Companion$UnminimizeReason4, desktopModeEventLogger$Companion$UnminimizeReason5, desktopModeEventLogger$Companion$UnminimizeReason6};
        $VALUES = desktopModeEventLogger$Companion$UnminimizeReasonArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$UnminimizeReasonArr);
    }

    public DesktopModeEventLogger$Companion$UnminimizeReason(String str, int i, int i2) {
        this.reason = i2;
    }

    public static DesktopModeEventLogger$Companion$UnminimizeReason valueOf(String str) {
        return (DesktopModeEventLogger$Companion$UnminimizeReason) Enum.valueOf(DesktopModeEventLogger$Companion$UnminimizeReason.class, str);
    }

    public static DesktopModeEventLogger$Companion$UnminimizeReason[] values() {
        return (DesktopModeEventLogger$Companion$UnminimizeReason[]) $VALUES.clone();
    }

    public final int getReason() {
        return this.reason;
    }
}
