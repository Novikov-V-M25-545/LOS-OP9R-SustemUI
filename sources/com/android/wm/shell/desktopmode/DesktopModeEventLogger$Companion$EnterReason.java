package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$EnterReason {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$EnterReason[] $VALUES;
    public static final DesktopModeEventLogger$Companion$EnterReason ADB_COMMAND;
    public static final DesktopModeEventLogger$Companion$EnterReason APP_FREEFORM_INTENT;
    public static final DesktopModeEventLogger$Companion$EnterReason APP_HANDLE_DRAG;
    public static final DesktopModeEventLogger$Companion$EnterReason APP_HANDLE_MENU_BUTTON;
    public static final DesktopModeEventLogger$Companion$EnterReason APP_SELF_REPOSITION;
    public static final DesktopModeEventLogger$Companion$EnterReason CLIENT_REQUEST_EXIT_FULLSCREEN;
    public static final DesktopModeEventLogger$Companion$EnterReason DESK_REPARENT;
    public static final DesktopModeEventLogger$Companion$EnterReason DISPLAY_CONNECT;
    public static final DesktopModeEventLogger$Companion$EnterReason EXIT_PIP;
    public static final DesktopModeEventLogger$Companion$EnterReason KEYBOARD_SHORTCUT_ENTER;
    public static final DesktopModeEventLogger$Companion$EnterReason OVERVIEW;
    public static final DesktopModeEventLogger$Companion$EnterReason OVERVIEW_TASK_MENU;
    public static final DesktopModeEventLogger$Companion$EnterReason RECENTS;
    public static final DesktopModeEventLogger$Companion$EnterReason SCREEN_ON;
    public static final DesktopModeEventLogger$Companion$EnterReason TASKBAR_ICON;
    public static final DesktopModeEventLogger$Companion$EnterReason TASK_LAUNCH;
    public static final DesktopModeEventLogger$Companion$EnterReason UNKNOWN_ENTER;
    private final int reason;

    static {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = new DesktopModeEventLogger$Companion$EnterReason("UNKNOWN_ENTER", 0, 0);
        UNKNOWN_ENTER = desktopModeEventLogger$Companion$EnterReason;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason2 = new DesktopModeEventLogger$Companion$EnterReason("OVERVIEW", 1, 1);
        OVERVIEW = desktopModeEventLogger$Companion$EnterReason2;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason3 = new DesktopModeEventLogger$Companion$EnterReason("APP_HANDLE_DRAG", 2, 2);
        APP_HANDLE_DRAG = desktopModeEventLogger$Companion$EnterReason3;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason4 = new DesktopModeEventLogger$Companion$EnterReason("APP_HANDLE_MENU_BUTTON", 3, 3);
        APP_HANDLE_MENU_BUTTON = desktopModeEventLogger$Companion$EnterReason4;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason5 = new DesktopModeEventLogger$Companion$EnterReason("APP_FREEFORM_INTENT", 4, 4);
        APP_FREEFORM_INTENT = desktopModeEventLogger$Companion$EnterReason5;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason6 = new DesktopModeEventLogger$Companion$EnterReason("KEYBOARD_SHORTCUT_ENTER", 5, 5);
        KEYBOARD_SHORTCUT_ENTER = desktopModeEventLogger$Companion$EnterReason6;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason7 = new DesktopModeEventLogger$Companion$EnterReason("SCREEN_ON", 6, 6);
        SCREEN_ON = desktopModeEventLogger$Companion$EnterReason7;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason8 = new DesktopModeEventLogger$Companion$EnterReason("OVERVIEW_TASK_MENU", 7, 7);
        OVERVIEW_TASK_MENU = desktopModeEventLogger$Companion$EnterReason8;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason9 = new DesktopModeEventLogger$Companion$EnterReason("ADB_COMMAND", 8, 8);
        ADB_COMMAND = desktopModeEventLogger$Companion$EnterReason9;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason10 = new DesktopModeEventLogger$Companion$EnterReason("RECENTS", 9, 9);
        RECENTS = desktopModeEventLogger$Companion$EnterReason10;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason11 = new DesktopModeEventLogger$Companion$EnterReason("EXIT_PIP", 10, 10);
        EXIT_PIP = desktopModeEventLogger$Companion$EnterReason11;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason12 = new DesktopModeEventLogger$Companion$EnterReason("DISPLAY_CONNECT", 11, 11);
        DISPLAY_CONNECT = desktopModeEventLogger$Companion$EnterReason12;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason13 = new DesktopModeEventLogger$Companion$EnterReason("DESK_REPARENT", 12, 12);
        DESK_REPARENT = desktopModeEventLogger$Companion$EnterReason13;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason14 = new DesktopModeEventLogger$Companion$EnterReason("APP_SELF_REPOSITION", 13, 13);
        APP_SELF_REPOSITION = desktopModeEventLogger$Companion$EnterReason14;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason15 = new DesktopModeEventLogger$Companion$EnterReason("TASKBAR_ICON", 14, 14);
        TASKBAR_ICON = desktopModeEventLogger$Companion$EnterReason15;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason16 = new DesktopModeEventLogger$Companion$EnterReason("TASK_LAUNCH", 15, 15);
        TASK_LAUNCH = desktopModeEventLogger$Companion$EnterReason16;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason17 = new DesktopModeEventLogger$Companion$EnterReason("CLIENT_REQUEST_EXIT_FULLSCREEN", 16, 16);
        CLIENT_REQUEST_EXIT_FULLSCREEN = desktopModeEventLogger$Companion$EnterReason17;
        DesktopModeEventLogger$Companion$EnterReason[] desktopModeEventLogger$Companion$EnterReasonArr = {desktopModeEventLogger$Companion$EnterReason, desktopModeEventLogger$Companion$EnterReason2, desktopModeEventLogger$Companion$EnterReason3, desktopModeEventLogger$Companion$EnterReason4, desktopModeEventLogger$Companion$EnterReason5, desktopModeEventLogger$Companion$EnterReason6, desktopModeEventLogger$Companion$EnterReason7, desktopModeEventLogger$Companion$EnterReason8, desktopModeEventLogger$Companion$EnterReason9, desktopModeEventLogger$Companion$EnterReason10, desktopModeEventLogger$Companion$EnterReason11, desktopModeEventLogger$Companion$EnterReason12, desktopModeEventLogger$Companion$EnterReason13, desktopModeEventLogger$Companion$EnterReason14, desktopModeEventLogger$Companion$EnterReason15, desktopModeEventLogger$Companion$EnterReason16, desktopModeEventLogger$Companion$EnterReason17};
        $VALUES = desktopModeEventLogger$Companion$EnterReasonArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$EnterReasonArr);
    }

    public DesktopModeEventLogger$Companion$EnterReason(String str, int i, int i2) {
        this.reason = i2;
    }

    public static DesktopModeEventLogger$Companion$EnterReason valueOf(String str) {
        return (DesktopModeEventLogger$Companion$EnterReason) Enum.valueOf(DesktopModeEventLogger$Companion$EnterReason.class, str);
    }

    public static DesktopModeEventLogger$Companion$EnterReason[] values() {
        return (DesktopModeEventLogger$Companion$EnterReason[]) $VALUES.clone();
    }

    public final int getReason() {
        return this.reason;
    }
}
