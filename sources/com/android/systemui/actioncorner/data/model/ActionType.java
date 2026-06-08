package com.android.systemui.actioncorner.data.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionType {
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType HOME;
    public static final ActionType LOCKSCREEN;
    public static final ActionType NONE;
    public static final ActionType NOTIFICATIONS;
    public static final ActionType OVERVIEW;
    public static final ActionType QUICK_SETTINGS;

    static {
        ActionType actionType = new ActionType("NONE", 0);
        NONE = actionType;
        ActionType actionType2 = new ActionType("HOME", 1);
        HOME = actionType2;
        ActionType actionType3 = new ActionType("OVERVIEW", 2);
        OVERVIEW = actionType3;
        ActionType actionType4 = new ActionType("NOTIFICATIONS", 3);
        NOTIFICATIONS = actionType4;
        ActionType actionType5 = new ActionType("QUICK_SETTINGS", 4);
        QUICK_SETTINGS = actionType5;
        ActionType actionType6 = new ActionType("LOCKSCREEN", 5);
        LOCKSCREEN = actionType6;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6};
        $VALUES = actionTypeArr;
        EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }
}
