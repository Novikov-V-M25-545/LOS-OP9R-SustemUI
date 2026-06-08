package com.android.systemui.clock.ui.viewmodel;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AmPmStyle {
    public static final /* synthetic */ AmPmStyle[] $VALUES;
    public static final AmPmStyle Gone = null;
    public static final AmPmStyle Shown;

    static {
        AmPmStyle amPmStyle = new AmPmStyle("Shown", 0);
        Shown = amPmStyle;
        AmPmStyle[] amPmStyleArr = {amPmStyle, new AmPmStyle("Gone", 1)};
        $VALUES = amPmStyleArr;
        EnumEntriesKt.enumEntries(amPmStyleArr);
    }

    public static AmPmStyle valueOf(String str) {
        return (AmPmStyle) Enum.valueOf(AmPmStyle.class, str);
    }

    public static AmPmStyle[] values() {
        return (AmPmStyle[]) $VALUES.clone();
    }
}
