package com.android.systemui.statusbar.phone;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HoverTheme {
    public static final /* synthetic */ HoverTheme[] $VALUES;
    public static final HoverTheme DARK;
    public static final HoverTheme LIGHT;

    static {
        HoverTheme hoverTheme = new HoverTheme("LIGHT", 0);
        LIGHT = hoverTheme;
        HoverTheme hoverTheme2 = new HoverTheme("DARK", 1);
        DARK = hoverTheme2;
        HoverTheme[] hoverThemeArr = {hoverTheme, hoverTheme2};
        $VALUES = hoverThemeArr;
        EnumEntriesKt.enumEntries(hoverThemeArr);
    }

    public static HoverTheme valueOf(String str) {
        return (HoverTheme) Enum.valueOf(HoverTheme.class, str);
    }

    public static HoverTheme[] values() {
        return (HoverTheme[]) $VALUES.clone();
    }
}
