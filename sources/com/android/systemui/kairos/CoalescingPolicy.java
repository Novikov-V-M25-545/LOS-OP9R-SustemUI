package com.android.systemui.kairos;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoalescingPolicy {
    public static final /* synthetic */ CoalescingPolicy[] $VALUES;
    public static final CoalescingPolicy Eager = null;

    static {
        CoalescingPolicy[] coalescingPolicyArr = {new CoalescingPolicy("None", 0), new CoalescingPolicy("Normal", 1), new CoalescingPolicy("Eager", 2)};
        $VALUES = coalescingPolicyArr;
        EnumEntriesKt.enumEntries(coalescingPolicyArr);
    }

    public static CoalescingPolicy valueOf(String str) {
        return (CoalescingPolicy) Enum.valueOf(CoalescingPolicy.class, str);
    }

    public static CoalescingPolicy[] values() {
        return (CoalescingPolicy[]) $VALUES.clone();
    }
}
