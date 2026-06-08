package com.android.systemui.statusbar.notification.stack.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AccessibilityScrollEvent {
    public static final /* synthetic */ AccessibilityScrollEvent[] $VALUES;

    static {
        AccessibilityScrollEvent[] accessibilityScrollEventArr = {new AccessibilityScrollEvent("SCROLL_UP", 0), new AccessibilityScrollEvent("SCROLL_DOWN", 1)};
        $VALUES = accessibilityScrollEventArr;
        EnumEntriesKt.enumEntries(accessibilityScrollEventArr);
    }

    public static AccessibilityScrollEvent valueOf(String str) {
        return (AccessibilityScrollEvent) Enum.valueOf(AccessibilityScrollEvent.class, str);
    }

    public static AccessibilityScrollEvent[] values() {
        return (AccessibilityScrollEvent[]) $VALUES.clone();
    }
}
