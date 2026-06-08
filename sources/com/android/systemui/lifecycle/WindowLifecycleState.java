package com.android.systemui.lifecycle;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowLifecycleState {
    public static final /* synthetic */ WindowLifecycleState[] $VALUES;
    public static final WindowLifecycleState ATTACHED;

    static {
        WindowLifecycleState windowLifecycleState = new WindowLifecycleState("ATTACHED", 0);
        ATTACHED = windowLifecycleState;
        WindowLifecycleState[] windowLifecycleStateArr = {windowLifecycleState, new WindowLifecycleState("VISIBLE", 1), new WindowLifecycleState("FOCUSED", 2)};
        $VALUES = windowLifecycleStateArr;
        EnumEntriesKt.enumEntries(windowLifecycleStateArr);
    }

    public static WindowLifecycleState valueOf(String str) {
        return (WindowLifecycleState) Enum.valueOf(WindowLifecycleState.class, str);
    }

    public static WindowLifecycleState[] values() {
        return (WindowLifecycleState[]) $VALUES.clone();
    }
}
