package com.android.systemui.communal.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditModeState {
    public static final /* synthetic */ EditModeState[] $VALUES;
    public static final EditModeState CREATED;
    public static final EditModeState READY_TO_SHOW;
    public static final EditModeState SHOWING;
    public static final EditModeState STARTING;
    private final int value;

    static {
        EditModeState editModeState = new EditModeState("STARTING", 0, 0);
        STARTING = editModeState;
        EditModeState editModeState2 = new EditModeState("CREATED", 1, 1);
        CREATED = editModeState2;
        EditModeState editModeState3 = new EditModeState("READY_TO_SHOW", 2, 2);
        READY_TO_SHOW = editModeState3;
        EditModeState editModeState4 = new EditModeState("SHOWING", 3, 3);
        SHOWING = editModeState4;
        EditModeState[] editModeStateArr = {editModeState, editModeState2, editModeState3, editModeState4};
        $VALUES = editModeStateArr;
        EnumEntriesKt.enumEntries(editModeStateArr);
    }

    public EditModeState(String str, int i, int i2) {
        this.value = i2;
    }

    public static EditModeState valueOf(String str) {
        return (EditModeState) Enum.valueOf(EditModeState.class, str);
    }

    public static EditModeState[] values() {
        return (EditModeState[]) $VALUES.clone();
    }
}
