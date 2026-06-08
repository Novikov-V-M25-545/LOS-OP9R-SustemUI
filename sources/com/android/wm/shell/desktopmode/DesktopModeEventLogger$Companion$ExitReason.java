package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$ExitReason {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$ExitReason[] $VALUES;
    public static final DesktopModeEventLogger$Companion$ExitReason ADB_COMMAND_EXIT;
    public static final DesktopModeEventLogger$Companion$ExitReason APP_HANDLE_MENU_BUTTON_EXIT;
    public static final DesktopModeEventLogger$Companion$ExitReason CLIENT_REQUEST_ENTER_FULLSCREEN;
    public static final DesktopModeEventLogger$Companion$ExitReason DISPLAY_DISCONNECTED;
    public static final DesktopModeEventLogger$Companion$ExitReason DRAG_TO_EXIT;
    public static final DesktopModeEventLogger$Companion$ExitReason ENTER_PIP;
    public static final DesktopModeEventLogger$Companion$ExitReason FULLSCREEN_LAUNCH;
    public static final DesktopModeEventLogger$Companion$ExitReason KEYBOARD_SHORTCUT_EXIT;
    public static final DesktopModeEventLogger$Companion$ExitReason RECENTS_DISMISS;
    public static final DesktopModeEventLogger$Companion$ExitReason RETURN_HOME_OR_OVERVIEW;
    public static final DesktopModeEventLogger$Companion$ExitReason SCREEN_OFF;
    public static final DesktopModeEventLogger$Companion$ExitReason TASK_FINISHED;
    public static final DesktopModeEventLogger$Companion$ExitReason TASK_MINIMIZED;
    public static final DesktopModeEventLogger$Companion$ExitReason TASK_MOVED_FROM_DESK;
    public static final DesktopModeEventLogger$Companion$ExitReason TASK_MOVED_TO_BACK;
    public static final DesktopModeEventLogger$Companion$ExitReason UNKNOWN_EXIT;
    private final int reason;

    static {
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = new DesktopModeEventLogger$Companion$ExitReason("UNKNOWN_EXIT", 0, 0);
        UNKNOWN_EXIT = desktopModeEventLogger$Companion$ExitReason;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason2 = new DesktopModeEventLogger$Companion$ExitReason("DRAG_TO_EXIT", 1, 1);
        DRAG_TO_EXIT = desktopModeEventLogger$Companion$ExitReason2;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason3 = new DesktopModeEventLogger$Companion$ExitReason("APP_HANDLE_MENU_BUTTON_EXIT", 2, 2);
        APP_HANDLE_MENU_BUTTON_EXIT = desktopModeEventLogger$Companion$ExitReason3;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason4 = new DesktopModeEventLogger$Companion$ExitReason("KEYBOARD_SHORTCUT_EXIT", 3, 3);
        KEYBOARD_SHORTCUT_EXIT = desktopModeEventLogger$Companion$ExitReason4;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason5 = new DesktopModeEventLogger$Companion$ExitReason("RETURN_HOME_OR_OVERVIEW", 4, 4);
        RETURN_HOME_OR_OVERVIEW = desktopModeEventLogger$Companion$ExitReason5;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason6 = new DesktopModeEventLogger$Companion$ExitReason("TASK_FINISHED", 5, 5);
        TASK_FINISHED = desktopModeEventLogger$Companion$ExitReason6;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason7 = new DesktopModeEventLogger$Companion$ExitReason("SCREEN_OFF", 6, 6);
        SCREEN_OFF = desktopModeEventLogger$Companion$ExitReason7;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason8 = new DesktopModeEventLogger$Companion$ExitReason("TASK_MINIMIZED", 7, 7);
        TASK_MINIMIZED = desktopModeEventLogger$Companion$ExitReason8;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason9 = new DesktopModeEventLogger$Companion$ExitReason("TASK_MOVED_TO_BACK", 8, 8);
        TASK_MOVED_TO_BACK = desktopModeEventLogger$Companion$ExitReason9;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason10 = new DesktopModeEventLogger$Companion$ExitReason("DISPLAY_DISCONNECTED", 9, 9);
        DISPLAY_DISCONNECTED = desktopModeEventLogger$Companion$ExitReason10;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason11 = new DesktopModeEventLogger$Companion$ExitReason("FULLSCREEN_LAUNCH", 10, 10);
        FULLSCREEN_LAUNCH = desktopModeEventLogger$Companion$ExitReason11;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason12 = new DesktopModeEventLogger$Companion$ExitReason("ADB_COMMAND_EXIT", 11, 11);
        ADB_COMMAND_EXIT = desktopModeEventLogger$Companion$ExitReason12;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason13 = new DesktopModeEventLogger$Companion$ExitReason("TASK_MOVED_FROM_DESK", 12, 12);
        TASK_MOVED_FROM_DESK = desktopModeEventLogger$Companion$ExitReason13;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason14 = new DesktopModeEventLogger$Companion$ExitReason("RECENTS_DISMISS", 13, 13);
        RECENTS_DISMISS = desktopModeEventLogger$Companion$ExitReason14;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason15 = new DesktopModeEventLogger$Companion$ExitReason("ENTER_PIP", 14, 14);
        ENTER_PIP = desktopModeEventLogger$Companion$ExitReason15;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason16 = new DesktopModeEventLogger$Companion$ExitReason("ENTER_BUBBLE", 15, 15);
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason17 = new DesktopModeEventLogger$Companion$ExitReason("CLIENT_REQUEST_ENTER_FULLSCREEN", 16, 16);
        CLIENT_REQUEST_ENTER_FULLSCREEN = desktopModeEventLogger$Companion$ExitReason17;
        DesktopModeEventLogger$Companion$ExitReason[] desktopModeEventLogger$Companion$ExitReasonArr = {desktopModeEventLogger$Companion$ExitReason, desktopModeEventLogger$Companion$ExitReason2, desktopModeEventLogger$Companion$ExitReason3, desktopModeEventLogger$Companion$ExitReason4, desktopModeEventLogger$Companion$ExitReason5, desktopModeEventLogger$Companion$ExitReason6, desktopModeEventLogger$Companion$ExitReason7, desktopModeEventLogger$Companion$ExitReason8, desktopModeEventLogger$Companion$ExitReason9, desktopModeEventLogger$Companion$ExitReason10, desktopModeEventLogger$Companion$ExitReason11, desktopModeEventLogger$Companion$ExitReason12, desktopModeEventLogger$Companion$ExitReason13, desktopModeEventLogger$Companion$ExitReason14, desktopModeEventLogger$Companion$ExitReason15, desktopModeEventLogger$Companion$ExitReason16, desktopModeEventLogger$Companion$ExitReason17};
        $VALUES = desktopModeEventLogger$Companion$ExitReasonArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$ExitReasonArr);
    }

    public DesktopModeEventLogger$Companion$ExitReason(String str, int i, int i2) {
        this.reason = i2;
    }

    public static DesktopModeEventLogger$Companion$ExitReason valueOf(String str) {
        return (DesktopModeEventLogger$Companion$ExitReason) Enum.valueOf(DesktopModeEventLogger$Companion$ExitReason.class, str);
    }

    public static DesktopModeEventLogger$Companion$ExitReason[] values() {
        return (DesktopModeEventLogger$Companion$ExitReason[]) $VALUES.clone();
    }

    public final int getReason() {
        return this.reason;
    }
}
