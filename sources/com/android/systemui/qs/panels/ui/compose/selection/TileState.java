package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileState {
    public static final /* synthetic */ TileState[] $VALUES;
    public static final TileState GreyedOut;
    public static final TileState None;
    public static final TileState Placeable;
    public static final TileState Removable;
    public static final TileState Selected;

    static {
        TileState tileState = new TileState("None", 0);
        None = tileState;
        TileState tileState2 = new TileState("Removable", 1);
        Removable = tileState2;
        TileState tileState3 = new TileState("Selected", 2);
        Selected = tileState3;
        TileState tileState4 = new TileState("Placeable", 3);
        Placeable = tileState4;
        TileState tileState5 = new TileState("GreyedOut", 4);
        GreyedOut = tileState5;
        TileState[] tileStateArr = {tileState, tileState2, tileState3, tileState4, tileState5};
        $VALUES = tileStateArr;
        EnumEntriesKt.enumEntries(tileStateArr);
    }

    public static TileState valueOf(String str) {
        return (TileState) Enum.valueOf(TileState.class, str);
    }

    public static TileState[] values() {
        return (TileState[]) $VALUES.clone();
    }
}
