package com.android.compose.gesture;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedScrollableBound {
    public static final /* synthetic */ NestedScrollableBound[] $VALUES;
    public static final NestedScrollableBound Any = null;
    public static final NestedScrollableBound BottomOrRight = null;
    public static final NestedScrollableBound TopOrLeft = null;

    static {
        NestedScrollableBound[] nestedScrollableBoundArr = {new NestedScrollableBound("Any", 0), new NestedScrollableBound("TopOrLeft", 1), new NestedScrollableBound("BottomOrRight", 2)};
        $VALUES = nestedScrollableBoundArr;
        EnumEntriesKt.enumEntries(nestedScrollableBoundArr);
    }

    public static NestedScrollableBound valueOf(String str) {
        return (NestedScrollableBound) Enum.valueOf(NestedScrollableBound.class, str);
    }

    public static NestedScrollableBound[] values() {
        return (NestedScrollableBound[]) $VALUES.clone();
    }
}
