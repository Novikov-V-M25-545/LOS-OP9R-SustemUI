package com.android.systemui.biometrics.udfps;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InteractionEvent {
    public static final /* synthetic */ InteractionEvent[] $VALUES;
    public static final InteractionEvent CANCEL;
    public static final InteractionEvent DOWN;
    public static final InteractionEvent UNCHANGED;
    public static final InteractionEvent UP;

    static {
        InteractionEvent interactionEvent = new InteractionEvent("DOWN", 0);
        DOWN = interactionEvent;
        InteractionEvent interactionEvent2 = new InteractionEvent("UP", 1);
        UP = interactionEvent2;
        InteractionEvent interactionEvent3 = new InteractionEvent("CANCEL", 2);
        CANCEL = interactionEvent3;
        InteractionEvent interactionEvent4 = new InteractionEvent("UNCHANGED", 3);
        UNCHANGED = interactionEvent4;
        InteractionEvent[] interactionEventArr = {interactionEvent, interactionEvent2, interactionEvent3, interactionEvent4};
        $VALUES = interactionEventArr;
        EnumEntriesKt.enumEntries(interactionEventArr);
    }

    public static InteractionEvent valueOf(String str) {
        return (InteractionEvent) Enum.valueOf(InteractionEvent.class, str);
    }

    public static InteractionEvent[] values() {
        return (InteractionEvent[]) $VALUES.clone();
    }
}
