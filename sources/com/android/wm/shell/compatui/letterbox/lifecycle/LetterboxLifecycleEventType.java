package com.android.wm.shell.compatui.letterbox.lifecycle;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxLifecycleEventType {
    public static final /* synthetic */ LetterboxLifecycleEventType[] $VALUES;
    public static final LetterboxLifecycleEventType CLOSE;
    public static final LetterboxLifecycleEventType NONE;
    public static final LetterboxLifecycleEventType OPEN;

    static {
        LetterboxLifecycleEventType letterboxLifecycleEventType = new LetterboxLifecycleEventType("NONE", 0);
        NONE = letterboxLifecycleEventType;
        LetterboxLifecycleEventType letterboxLifecycleEventType2 = new LetterboxLifecycleEventType("OPEN", 1);
        OPEN = letterboxLifecycleEventType2;
        LetterboxLifecycleEventType letterboxLifecycleEventType3 = new LetterboxLifecycleEventType("CLOSE", 2);
        CLOSE = letterboxLifecycleEventType3;
        LetterboxLifecycleEventType[] letterboxLifecycleEventTypeArr = {letterboxLifecycleEventType, letterboxLifecycleEventType2, letterboxLifecycleEventType3};
        $VALUES = letterboxLifecycleEventTypeArr;
        EnumEntriesKt.enumEntries(letterboxLifecycleEventTypeArr);
    }

    public static LetterboxLifecycleEventType valueOf(String str) {
        return (LetterboxLifecycleEventType) Enum.valueOf(LetterboxLifecycleEventType.class, str);
    }

    public static LetterboxLifecycleEventType[] values() {
        return (LetterboxLifecycleEventType[]) $VALUES.clone();
    }
}
