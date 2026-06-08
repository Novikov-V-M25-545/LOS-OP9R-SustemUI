package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.Context;
import android.text.format.DateFormat;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TimeFormatKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeFormatKind[] $VALUES;
    public static final Companion Companion;
    public static final TimeFormatKind HALF_DAY = new TimeFormatKind("HALF_DAY", 0);
    public static final TimeFormatKind FULL_DAY = new TimeFormatKind("FULL_DAY", 1);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TimeFormatKind getFromContext(Context context) {
            return lookup(DateFormat.is24HourFormat(context));
        }

        public final TimeFormatKind lookup(boolean z) {
            return z ? TimeFormatKind.FULL_DAY : TimeFormatKind.HALF_DAY;
        }

        private Companion() {
        }

        public final TimeFormatKind getFromContext(Context context, int i) {
            return lookup(DateFormat.is24HourFormat(context, i));
        }
    }

    private static final /* synthetic */ TimeFormatKind[] $values() {
        return new TimeFormatKind[]{HALF_DAY, FULL_DAY};
    }

    static {
        TimeFormatKind[] timeFormatKindArr$values = $values();
        $VALUES = timeFormatKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(timeFormatKindArr$values);
        Companion = new Companion(null);
    }

    private TimeFormatKind(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TimeFormatKind valueOf(String str) {
        return (TimeFormatKind) Enum.valueOf(TimeFormatKind.class, str);
    }

    public static TimeFormatKind[] values() {
        return (TimeFormatKind[]) $VALUES.clone();
    }
}
