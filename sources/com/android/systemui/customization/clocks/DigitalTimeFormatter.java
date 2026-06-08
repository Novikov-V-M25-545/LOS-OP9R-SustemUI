package com.android.systemui.customization.clocks;

import android.icu.text.SimpleDateFormat;
import android.icu.util.ULocale;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitalTimeFormatter {
    public SimpleDateFormat contentDescriptionFormat;
    public final boolean enableContentDescription;
    public TimeFormatKind formatKind = TimeFormatKind.HALF_DAY;
    public Locale locale = Locale.getDefault();
    public final String pattern;
    public SimpleDateFormat textFormat;
    public final TimeKeeperImpl timeKeeper;

    public DigitalTimeFormatter(String str, TimeKeeperImpl timeKeeperImpl, boolean z) {
        this.pattern = str;
        this.timeKeeper = timeKeeperImpl;
        this.enableContentDescription = z;
        timeKeeperImpl.callbacks.add(this);
        onLocaleChanged();
    }

    public final void applyPattern() {
        String str;
        SimpleDateFormat simpleDateFormat = this.textFormat;
        if (simpleDateFormat == null) {
            simpleDateFormat = null;
        }
        TimeFormatKind timeFormatKind = this.formatKind;
        int[] iArr = TimespecHandlerKt$WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[timeFormatKind.ordinal()];
        String strReplace$default = this.pattern;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strReplace$default, "hh", "h"), "h", "HH");
        }
        simpleDateFormat.applyPattern(strReplace$default);
        SimpleDateFormat simpleDateFormat2 = this.contentDescriptionFormat;
        if (simpleDateFormat2 != null) {
            int i2 = iArr[this.formatKind.ordinal()];
            if (i2 == 1) {
                str = "hh:mm";
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "HH:mm";
            }
            simpleDateFormat2.applyPattern(str);
        }
    }

    public final void onLocaleChanged() {
        Locale locale = this.locale;
        boolean zEquals = locale.getLanguage().equals(Locale.ENGLISH.getLanguage());
        String str = this.pattern;
        this.textFormat = zEquals ? new SimpleDateFormat(str, str, ULocale.forLocale(locale)) : (SimpleDateFormat) SimpleDateFormat.getInstanceForSkeleton(str, locale);
        this.contentDescriptionFormat = !this.enableContentDescription ? null : (SimpleDateFormat) SimpleDateFormat.getInstanceForSkeleton("hh:mm", this.locale);
        onTimeZoneChanged();
    }

    public final void onTimeZoneChanged() {
        SimpleDateFormat simpleDateFormat = this.textFormat;
        if (simpleDateFormat == null) {
            simpleDateFormat = null;
        }
        TimeKeeperImpl timeKeeperImpl = this.timeKeeper;
        simpleDateFormat.setTimeZone(timeKeeperImpl.cal.getTimeZone());
        SimpleDateFormat simpleDateFormat2 = this.contentDescriptionFormat;
        if (simpleDateFormat2 != null) {
            simpleDateFormat2.setTimeZone(timeKeeperImpl.cal.getTimeZone());
        }
        applyPattern();
    }
}
