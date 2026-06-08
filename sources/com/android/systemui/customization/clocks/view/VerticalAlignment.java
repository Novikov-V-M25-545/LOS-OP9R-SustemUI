package com.android.systemui.customization.clocks.view;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VerticalAlignment {
    public static final /* synthetic */ VerticalAlignment[] $VALUES;
    public static final VerticalAlignment BASELINE;
    public static final VerticalAlignment CENTER;

    static {
        VerticalAlignment verticalAlignment = new VerticalAlignment("TOP", 0);
        VerticalAlignment verticalAlignment2 = new VerticalAlignment("BOTTOM", 1);
        VerticalAlignment verticalAlignment3 = new VerticalAlignment("BASELINE", 2);
        BASELINE = verticalAlignment3;
        VerticalAlignment verticalAlignment4 = new VerticalAlignment("CENTER", 3);
        CENTER = verticalAlignment4;
        VerticalAlignment[] verticalAlignmentArr = {verticalAlignment, verticalAlignment2, verticalAlignment3, verticalAlignment4};
        $VALUES = verticalAlignmentArr;
        EnumEntriesKt.enumEntries(verticalAlignmentArr);
    }

    public static VerticalAlignment valueOf(String str) {
        return (VerticalAlignment) Enum.valueOf(VerticalAlignment.class, str);
    }

    public static VerticalAlignment[] values() {
        return (VerticalAlignment[]) $VALUES.clone();
    }
}
