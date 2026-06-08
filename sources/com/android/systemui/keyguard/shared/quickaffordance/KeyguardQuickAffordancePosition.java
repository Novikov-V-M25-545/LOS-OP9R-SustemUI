package com.android.systemui.keyguard.shared.quickaffordance;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordancePosition {
    public static final /* synthetic */ KeyguardQuickAffordancePosition[] $VALUES;
    public static final KeyguardQuickAffordancePosition BOTTOM_END;
    public static final KeyguardQuickAffordancePosition BOTTOM_START;
    public static final Companion Companion;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    static {
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = new KeyguardQuickAffordancePosition("BOTTOM_START", 0);
        BOTTOM_START = keyguardQuickAffordancePosition;
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition2 = new KeyguardQuickAffordancePosition("BOTTOM_END", 1);
        BOTTOM_END = keyguardQuickAffordancePosition2;
        KeyguardQuickAffordancePosition[] keyguardQuickAffordancePositionArr = {keyguardQuickAffordancePosition, keyguardQuickAffordancePosition2};
        $VALUES = keyguardQuickAffordancePositionArr;
        EnumEntriesKt.enumEntries(keyguardQuickAffordancePositionArr);
        Companion = new Companion();
    }

    public static KeyguardQuickAffordancePosition valueOf(String str) {
        return (KeyguardQuickAffordancePosition) Enum.valueOf(KeyguardQuickAffordancePosition.class, str);
    }

    public static KeyguardQuickAffordancePosition[] values() {
        return (KeyguardQuickAffordancePosition[]) $VALUES.clone();
    }

    public final String toSlotId() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "bottom_start";
        }
        if (iOrdinal == 1) {
            return "bottom_end";
        }
        throw new NoWhenBranchMatchedException();
    }
}
