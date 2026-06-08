package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$MinimizeReason {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$MinimizeReason[] $VALUES;
    public static final DesktopModeEventLogger$Companion$MinimizeReason KEY_GESTURE;
    public static final DesktopModeEventLogger$Companion$MinimizeReason MINIMIZE_BUTTON;
    public static final DesktopModeEventLogger$Companion$MinimizeReason MULTI_ACTIVITY_PIP;
    public static final DesktopModeEventLogger$Companion$MinimizeReason TASK_LIMIT;
    private final int reason;

    static {
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = new DesktopModeEventLogger$Companion$MinimizeReason("TASK_LIMIT", 0, 1);
        TASK_LIMIT = desktopModeEventLogger$Companion$MinimizeReason;
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason2 = new DesktopModeEventLogger$Companion$MinimizeReason("MINIMIZE_BUTTON", 1, 2);
        MINIMIZE_BUTTON = desktopModeEventLogger$Companion$MinimizeReason2;
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason3 = new DesktopModeEventLogger$Companion$MinimizeReason("KEY_GESTURE", 2, 3);
        KEY_GESTURE = desktopModeEventLogger$Companion$MinimizeReason3;
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason4 = new DesktopModeEventLogger$Companion$MinimizeReason("MULTI_ACTIVITY_PIP", 3, 4);
        MULTI_ACTIVITY_PIP = desktopModeEventLogger$Companion$MinimizeReason4;
        DesktopModeEventLogger$Companion$MinimizeReason[] desktopModeEventLogger$Companion$MinimizeReasonArr = {desktopModeEventLogger$Companion$MinimizeReason, desktopModeEventLogger$Companion$MinimizeReason2, desktopModeEventLogger$Companion$MinimizeReason3, desktopModeEventLogger$Companion$MinimizeReason4};
        $VALUES = desktopModeEventLogger$Companion$MinimizeReasonArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$MinimizeReasonArr);
    }

    public DesktopModeEventLogger$Companion$MinimizeReason(String str, int i, int i2) {
        this.reason = i2;
    }

    public static DesktopModeEventLogger$Companion$MinimizeReason valueOf(String str) {
        return (DesktopModeEventLogger$Companion$MinimizeReason) Enum.valueOf(DesktopModeEventLogger$Companion$MinimizeReason.class, str);
    }

    public static DesktopModeEventLogger$Companion$MinimizeReason[] values() {
        return (DesktopModeEventLogger$Companion$MinimizeReason[]) $VALUES.clone();
    }

    public final int getReason() {
        return this.reason;
    }
}
