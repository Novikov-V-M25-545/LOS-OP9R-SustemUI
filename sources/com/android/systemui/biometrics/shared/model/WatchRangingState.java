package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WatchRangingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WatchRangingState[] $VALUES;
    public static final WatchRangingState WATCH_RANGING_IDLE;
    public static final WatchRangingState WATCH_RANGING_STOPPED;
    public static final WatchRangingState WATCH_RANGING_SUCCESSFUL;
    private final int id;

    static {
        WatchRangingState watchRangingState = new WatchRangingState("WATCH_RANGING_IDLE", 0, 0);
        WATCH_RANGING_IDLE = watchRangingState;
        WatchRangingState watchRangingState2 = new WatchRangingState("WATCH_RANGING_SUCCESSFUL", 1, 1);
        WATCH_RANGING_SUCCESSFUL = watchRangingState2;
        WatchRangingState watchRangingState3 = new WatchRangingState("WATCH_RANGING_STARTED", 2, 2);
        WatchRangingState watchRangingState4 = new WatchRangingState("WATCH_RANGING_STOPPED", 3, 3);
        WATCH_RANGING_STOPPED = watchRangingState4;
        WatchRangingState[] watchRangingStateArr = {watchRangingState, watchRangingState2, watchRangingState3, watchRangingState4};
        $VALUES = watchRangingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(watchRangingStateArr);
    }

    public WatchRangingState(String str, int i, int i2) {
        this.id = i2;
    }

    public static WatchRangingState valueOf(String str) {
        return (WatchRangingState) Enum.valueOf(WatchRangingState.class, str);
    }

    public static WatchRangingState[] values() {
        return (WatchRangingState[]) $VALUES.clone();
    }
}
