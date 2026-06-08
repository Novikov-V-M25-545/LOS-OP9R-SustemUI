package com.android.systemui.keyboard.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationRequestResult {
    public static final /* synthetic */ ShortcutCustomizationRequestResult[] $VALUES;
    public static final ShortcutCustomizationRequestResult ERROR_OTHER;
    public static final ShortcutCustomizationRequestResult ERROR_RESERVED_COMBINATION;
    public static final ShortcutCustomizationRequestResult SUCCESS;

    static {
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult = new ShortcutCustomizationRequestResult("SUCCESS", 0);
        SUCCESS = shortcutCustomizationRequestResult;
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult2 = new ShortcutCustomizationRequestResult("ERROR_RESERVED_COMBINATION", 1);
        ERROR_RESERVED_COMBINATION = shortcutCustomizationRequestResult2;
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult3 = new ShortcutCustomizationRequestResult("ERROR_OTHER", 2);
        ERROR_OTHER = shortcutCustomizationRequestResult3;
        ShortcutCustomizationRequestResult[] shortcutCustomizationRequestResultArr = {shortcutCustomizationRequestResult, shortcutCustomizationRequestResult2, shortcutCustomizationRequestResult3};
        $VALUES = shortcutCustomizationRequestResultArr;
        EnumEntriesKt.enumEntries(shortcutCustomizationRequestResultArr);
    }

    public static ShortcutCustomizationRequestResult valueOf(String str) {
        return (ShortcutCustomizationRequestResult) Enum.valueOf(ShortcutCustomizationRequestResult.class, str);
    }

    public static ShortcutCustomizationRequestResult[] values() {
        return (ShortcutCustomizationRequestResult[]) $VALUES.clone();
    }
}
