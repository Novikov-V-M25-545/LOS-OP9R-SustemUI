package com.android.systemui.keyguard.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDone {
    public static final /* synthetic */ KeyguardDone[] $VALUES;
    public static final KeyguardDone IMMEDIATE;

    static {
        KeyguardDone keyguardDone = new KeyguardDone("IMMEDIATE", 0);
        IMMEDIATE = keyguardDone;
        KeyguardDone[] keyguardDoneArr = {keyguardDone, new KeyguardDone("LATER", 1)};
        $VALUES = keyguardDoneArr;
        EnumEntriesKt.enumEntries(keyguardDoneArr);
    }

    public static KeyguardDone valueOf(String str) {
        return (KeyguardDone) Enum.valueOf(KeyguardDone.class, str);
    }

    public static KeyguardDone[] values() {
        return (KeyguardDone[]) $VALUES.clone();
    }
}
