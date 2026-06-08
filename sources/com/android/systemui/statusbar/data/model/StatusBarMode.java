package com.android.systemui.statusbar.data.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarMode {
    public static final /* synthetic */ StatusBarMode[] $VALUES;
    public static final StatusBarMode LIGHTS_OUT;
    public static final StatusBarMode LIGHTS_OUT_TRANSPARENT;
    public static final StatusBarMode OPAQUE;
    public static final StatusBarMode SEMI_TRANSPARENT;
    public static final StatusBarMode TRANSPARENT;

    static {
        StatusBarMode statusBarMode = new StatusBarMode("SEMI_TRANSPARENT", 0);
        SEMI_TRANSPARENT = statusBarMode;
        StatusBarMode statusBarMode2 = new StatusBarMode("LIGHTS_OUT", 1);
        LIGHTS_OUT = statusBarMode2;
        StatusBarMode statusBarMode3 = new StatusBarMode("LIGHTS_OUT_TRANSPARENT", 2);
        LIGHTS_OUT_TRANSPARENT = statusBarMode3;
        StatusBarMode statusBarMode4 = new StatusBarMode("OPAQUE", 3);
        OPAQUE = statusBarMode4;
        StatusBarMode statusBarMode5 = new StatusBarMode("TRANSPARENT", 4);
        TRANSPARENT = statusBarMode5;
        StatusBarMode[] statusBarModeArr = {statusBarMode, statusBarMode2, statusBarMode3, statusBarMode4, statusBarMode5};
        $VALUES = statusBarModeArr;
        EnumEntriesKt.enumEntries(statusBarModeArr);
    }

    public static StatusBarMode valueOf(String str) {
        return (StatusBarMode) Enum.valueOf(StatusBarMode.class, str);
    }

    public static StatusBarMode[] values() {
        return (StatusBarMode[]) $VALUES.clone();
    }

    public final int toTransitionModeInt() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            return 3;
        }
        if (iOrdinal == 2) {
            return 6;
        }
        if (iOrdinal == 3) {
            return 4;
        }
        if (iOrdinal == 4) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
