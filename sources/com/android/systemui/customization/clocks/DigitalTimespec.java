package com.android.systemui.customization.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitalTimespec {
    public static final /* synthetic */ DigitalTimespec[] $VALUES;
    public static final DigitalTimespec DIGIT_PAIR;
    public static final DigitalTimespec FIRST_DIGIT;
    public static final DigitalTimespec SECOND_DIGIT;
    public static final DigitalTimespec TIME_FULL_FORMAT;
    private final int hourViewId;
    private final int minuteViewId;

    static {
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        DigitalTimespec digitalTimespec = new DigitalTimespec("TIME_FULL_FORMAT", 0, clockViewIds.getTIME_FULL_FORMAT(), clockViewIds.getTIME_FULL_FORMAT());
        TIME_FULL_FORMAT = digitalTimespec;
        DigitalTimespec digitalTimespec2 = new DigitalTimespec("DIGIT_PAIR", 1, clockViewIds.getHOUR_DIGIT_PAIR(), clockViewIds.getMINUTE_DIGIT_PAIR());
        DIGIT_PAIR = digitalTimespec2;
        DigitalTimespec digitalTimespec3 = new DigitalTimespec("FIRST_DIGIT", 2, clockViewIds.getHOUR_FIRST_DIGIT(), clockViewIds.getMINUTE_FIRST_DIGIT());
        FIRST_DIGIT = digitalTimespec3;
        DigitalTimespec digitalTimespec4 = new DigitalTimespec("SECOND_DIGIT", 3, clockViewIds.getHOUR_SECOND_DIGIT(), clockViewIds.getMINUTE_SECOND_DIGIT());
        SECOND_DIGIT = digitalTimespec4;
        DigitalTimespec[] digitalTimespecArr = {digitalTimespec, digitalTimespec2, digitalTimespec3, digitalTimespec4};
        $VALUES = digitalTimespecArr;
        EnumEntriesKt.enumEntries(digitalTimespecArr);
    }

    public DigitalTimespec(String str, int i, int i2, int i3) {
        this.hourViewId = i2;
        this.minuteViewId = i3;
    }

    public static DigitalTimespec valueOf(String str) {
        return (DigitalTimespec) Enum.valueOf(DigitalTimespec.class, str);
    }

    public static DigitalTimespec[] values() {
        return (DigitalTimespec[]) $VALUES.clone();
    }

    public final int getViewId(boolean z) {
        return z ? this.hourViewId : this.minuteViewId;
    }
}
