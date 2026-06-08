package com.android.systemui.customization.clocks;

import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TimeKeeperImpl {
    public Calendar cal;
    public List callbacks;

    public final void setTimeZone(TimeZone timeZone) {
        if (Intrinsics.areEqual(this.cal.getTimeZone(), timeZone)) {
            return;
        }
        this.cal.setTimeZone(timeZone);
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((DigitalTimeFormatter) it.next()).onTimeZoneChanged();
        }
    }
}
