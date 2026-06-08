package com.android.wm.shell.desktopmode;

import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$FocusReason {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$FocusReason[] $VALUES;
    public static final DesktopModeEventLogger$Companion$FocusReason UNKNOWN;
    private int reason;

    static {
        DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason = new DesktopModeEventLogger$Companion$FocusReason("UNKNOWN", 0);
        desktopModeEventLogger$Companion$FocusReason.reason = 1;
        VarHandle.storeStoreFence();
        UNKNOWN = desktopModeEventLogger$Companion$FocusReason;
        DesktopModeEventLogger$Companion$FocusReason[] desktopModeEventLogger$Companion$FocusReasonArr = {desktopModeEventLogger$Companion$FocusReason};
        $VALUES = desktopModeEventLogger$Companion$FocusReasonArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$FocusReasonArr);
    }

    public static DesktopModeEventLogger$Companion$FocusReason valueOf(String str) {
        return (DesktopModeEventLogger$Companion$FocusReason) Enum.valueOf(DesktopModeEventLogger$Companion$FocusReason.class, str);
    }

    public static DesktopModeEventLogger$Companion$FocusReason[] values() {
        return (DesktopModeEventLogger$Companion$FocusReason[]) $VALUES.clone();
    }

    public final int getReason() {
        return this.reason;
    }
}
