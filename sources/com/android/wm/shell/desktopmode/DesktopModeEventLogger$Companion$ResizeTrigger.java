package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$ResizeTrigger {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$ResizeTrigger[] $VALUES;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger CORNER;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger DOUBLE_TAP_APP_HEADER;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger DRAG_LEFT;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger DRAG_RIGHT;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger DRAG_TO_TOP_RESIZE_TRIGGER;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger EDGE;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger MAXIMIZE_BUTTON;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger MAXIMIZE_MENU;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger SNAP_LEFT_MENU;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger SNAP_RIGHT_MENU;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger TILING_DIVIDER;
    public static final DesktopModeEventLogger$Companion$ResizeTrigger UNKNOWN_RESIZE_TRIGGER;
    private final int trigger;

    static {
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = new DesktopModeEventLogger$Companion$ResizeTrigger("UNKNOWN_RESIZE_TRIGGER", 0, 0);
        UNKNOWN_RESIZE_TRIGGER = desktopModeEventLogger$Companion$ResizeTrigger;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger2 = new DesktopModeEventLogger$Companion$ResizeTrigger("CORNER", 1, 1);
        CORNER = desktopModeEventLogger$Companion$ResizeTrigger2;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger3 = new DesktopModeEventLogger$Companion$ResizeTrigger("EDGE", 2, 2);
        EDGE = desktopModeEventLogger$Companion$ResizeTrigger3;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger4 = new DesktopModeEventLogger$Companion$ResizeTrigger("TILING_DIVIDER", 3, 3);
        TILING_DIVIDER = desktopModeEventLogger$Companion$ResizeTrigger4;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger5 = new DesktopModeEventLogger$Companion$ResizeTrigger("MAXIMIZE_BUTTON", 4, 4);
        MAXIMIZE_BUTTON = desktopModeEventLogger$Companion$ResizeTrigger5;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger6 = new DesktopModeEventLogger$Companion$ResizeTrigger("DOUBLE_TAP_APP_HEADER", 5, 5);
        DOUBLE_TAP_APP_HEADER = desktopModeEventLogger$Companion$ResizeTrigger6;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger7 = new DesktopModeEventLogger$Companion$ResizeTrigger("DRAG_LEFT", 6, 6);
        DRAG_LEFT = desktopModeEventLogger$Companion$ResizeTrigger7;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger8 = new DesktopModeEventLogger$Companion$ResizeTrigger("DRAG_RIGHT", 7, 7);
        DRAG_RIGHT = desktopModeEventLogger$Companion$ResizeTrigger8;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger9 = new DesktopModeEventLogger$Companion$ResizeTrigger("SNAP_LEFT_MENU", 8, 8);
        SNAP_LEFT_MENU = desktopModeEventLogger$Companion$ResizeTrigger9;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger10 = new DesktopModeEventLogger$Companion$ResizeTrigger("SNAP_RIGHT_MENU", 9, 9);
        SNAP_RIGHT_MENU = desktopModeEventLogger$Companion$ResizeTrigger10;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger11 = new DesktopModeEventLogger$Companion$ResizeTrigger("MAXIMIZE_MENU", 10, 10);
        MAXIMIZE_MENU = desktopModeEventLogger$Companion$ResizeTrigger11;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger12 = new DesktopModeEventLogger$Companion$ResizeTrigger("DRAG_TO_TOP_RESIZE_TRIGGER", 11, 11);
        DRAG_TO_TOP_RESIZE_TRIGGER = desktopModeEventLogger$Companion$ResizeTrigger12;
        DesktopModeEventLogger$Companion$ResizeTrigger[] desktopModeEventLogger$Companion$ResizeTriggerArr = {desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$ResizeTrigger2, desktopModeEventLogger$Companion$ResizeTrigger3, desktopModeEventLogger$Companion$ResizeTrigger4, desktopModeEventLogger$Companion$ResizeTrigger5, desktopModeEventLogger$Companion$ResizeTrigger6, desktopModeEventLogger$Companion$ResizeTrigger7, desktopModeEventLogger$Companion$ResizeTrigger8, desktopModeEventLogger$Companion$ResizeTrigger9, desktopModeEventLogger$Companion$ResizeTrigger10, desktopModeEventLogger$Companion$ResizeTrigger11, desktopModeEventLogger$Companion$ResizeTrigger12};
        $VALUES = desktopModeEventLogger$Companion$ResizeTriggerArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$ResizeTriggerArr);
    }

    public DesktopModeEventLogger$Companion$ResizeTrigger(String str, int i, int i2) {
        this.trigger = i2;
    }

    public static DesktopModeEventLogger$Companion$ResizeTrigger valueOf(String str) {
        return (DesktopModeEventLogger$Companion$ResizeTrigger) Enum.valueOf(DesktopModeEventLogger$Companion$ResizeTrigger.class, str);
    }

    public static DesktopModeEventLogger$Companion$ResizeTrigger[] values() {
        return (DesktopModeEventLogger$Companion$ResizeTrigger[]) $VALUES.clone();
    }

    public final int getTrigger() {
        return this.trigger;
    }
}
