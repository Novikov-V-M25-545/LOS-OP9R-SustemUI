package com.android.systemui.customization.clocks.view;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class XAlignment {
    public static final /* synthetic */ XAlignment[] $VALUES;
    public static final XAlignment CENTER;
    public static final XAlignment LEFT;
    public static final XAlignment RIGHT;

    static {
        XAlignment xAlignment = new XAlignment("LEFT", 0);
        LEFT = xAlignment;
        XAlignment xAlignment2 = new XAlignment("RIGHT", 1);
        RIGHT = xAlignment2;
        XAlignment xAlignment3 = new XAlignment("CENTER", 2);
        CENTER = xAlignment3;
        XAlignment[] xAlignmentArr = {xAlignment, xAlignment2, xAlignment3};
        $VALUES = xAlignmentArr;
        EnumEntriesKt.enumEntries(xAlignmentArr);
    }

    public static XAlignment valueOf(String str) {
        return (XAlignment) Enum.valueOf(XAlignment.class, str);
    }

    public static XAlignment[] values() {
        return (XAlignment[]) $VALUES.clone();
    }
}
