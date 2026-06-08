package com.android.systemui.screencapture.record.largescreen.ui.compose;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragMode {
    public static final /* synthetic */ DragMode[] $VALUES;
    public static final DragMode DRAWING;
    public static final DragMode MOVING;
    public static final DragMode NONE;
    public static final DragMode RESIZING;

    static {
        DragMode dragMode = new DragMode("DRAWING", 0);
        DRAWING = dragMode;
        DragMode dragMode2 = new DragMode("MOVING", 1);
        MOVING = dragMode2;
        DragMode dragMode3 = new DragMode("RESIZING", 2);
        RESIZING = dragMode3;
        DragMode dragMode4 = new DragMode("NONE", 3);
        NONE = dragMode4;
        DragMode[] dragModeArr = {dragMode, dragMode2, dragMode3, dragMode4};
        $VALUES = dragModeArr;
        EnumEntriesKt.enumEntries(dragModeArr);
    }

    public static DragMode valueOf(String str) {
        return (DragMode) Enum.valueOf(DragMode.class, str);
    }

    public static DragMode[] values() {
        return (DragMode[]) $VALUES.clone();
    }
}
