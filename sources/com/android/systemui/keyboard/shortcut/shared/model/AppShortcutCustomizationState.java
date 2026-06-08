package com.android.systemui.keyboard.shortcut.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppShortcutCustomizationState {
    public static final /* synthetic */ AppShortcutCustomizationState[] $VALUES;
    public static final AppShortcutCustomizationState CUSTOMIZED;
    public static final AppShortcutCustomizationState NOT_CUSTOMIZED;

    static {
        AppShortcutCustomizationState appShortcutCustomizationState = new AppShortcutCustomizationState("NOT_CUSTOMIZED", 0);
        NOT_CUSTOMIZED = appShortcutCustomizationState;
        AppShortcutCustomizationState appShortcutCustomizationState2 = new AppShortcutCustomizationState("CUSTOMIZED", 1);
        CUSTOMIZED = appShortcutCustomizationState2;
        AppShortcutCustomizationState[] appShortcutCustomizationStateArr = {appShortcutCustomizationState, appShortcutCustomizationState2};
        $VALUES = appShortcutCustomizationStateArr;
        EnumEntriesKt.enumEntries(appShortcutCustomizationStateArr);
    }

    public static AppShortcutCustomizationState valueOf(String str) {
        return (AppShortcutCustomizationState) Enum.valueOf(AppShortcutCustomizationState.class, str);
    }

    public static AppShortcutCustomizationState[] values() {
        return (AppShortcutCustomizationState[]) $VALUES.clone();
    }
}
