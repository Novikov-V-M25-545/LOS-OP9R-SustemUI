package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditModeHeaderState {
    public static final /* synthetic */ EditModeHeaderState[] $VALUES;
    public static final EditModeHeaderState Idle;
    public static final EditModeHeaderState Place;

    static {
        EditModeHeaderState editModeHeaderState = new EditModeHeaderState("Place", 0);
        Place = editModeHeaderState;
        EditModeHeaderState editModeHeaderState2 = new EditModeHeaderState("Idle", 1);
        Idle = editModeHeaderState2;
        EditModeHeaderState[] editModeHeaderStateArr = {editModeHeaderState, editModeHeaderState2};
        $VALUES = editModeHeaderStateArr;
        EnumEntriesKt.enumEntries(editModeHeaderStateArr);
    }

    public static EditModeHeaderState valueOf(String str) {
        return (EditModeHeaderState) Enum.valueOf(EditModeHeaderState.class, str);
    }

    public static EditModeHeaderState[] values() {
        return (EditModeHeaderState[]) $VALUES.clone();
    }
}
