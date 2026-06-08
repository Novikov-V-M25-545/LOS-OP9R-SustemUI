package com.android.systemui.statusbar.notification.headsup;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PinnedStatus {
    public static final /* synthetic */ PinnedStatus[] $VALUES;
    public static final PinnedStatus NotPinned;
    public static final PinnedStatus PinnedBySystem;
    public static final PinnedStatus PinnedByUser;
    private final boolean isPinned;

    static {
        PinnedStatus pinnedStatus = new PinnedStatus(0, "NotPinned", false);
        NotPinned = pinnedStatus;
        PinnedStatus pinnedStatus2 = new PinnedStatus(1, "PinnedBySystem", true);
        PinnedBySystem = pinnedStatus2;
        PinnedStatus pinnedStatus3 = new PinnedStatus(2, "PinnedByUser", true);
        PinnedByUser = pinnedStatus3;
        PinnedStatus[] pinnedStatusArr = {pinnedStatus, pinnedStatus2, pinnedStatus3};
        $VALUES = pinnedStatusArr;
        EnumEntriesKt.enumEntries(pinnedStatusArr);
    }

    public PinnedStatus(int i, String str, boolean z) {
        this.isPinned = z;
    }

    public static PinnedStatus valueOf(String str) {
        return (PinnedStatus) Enum.valueOf(PinnedStatus.class, str);
    }

    public static PinnedStatus[] values() {
        return (PinnedStatus[]) $VALUES.clone();
    }

    public final boolean isPinned() {
        return this.isPinned;
    }
}
