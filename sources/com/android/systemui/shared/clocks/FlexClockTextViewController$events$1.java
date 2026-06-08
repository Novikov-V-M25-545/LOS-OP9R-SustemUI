package com.android.systemui.shared.clocks;

import android.icu.util.TimeZone;
import com.android.systemui.customization.clocks.DigitalTimeFormatter;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockTextViewController$events$1 implements ClockEvents {
    public boolean isReactiveTouchInteractionEnabled;
    public /* synthetic */ FlexClockTextViewController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final boolean isReactiveTouchInteractionEnabled() {
        return this.isReactiveTouchInteractionEnabled;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onLocaleChanged(Locale locale) {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        DigitalTimeFormatter digitalTimeFormatter = flexClockTextViewController.timespec.formatter;
        if (!Intrinsics.areEqual(digitalTimeFormatter.locale, locale)) {
            digitalTimeFormatter.locale = locale;
            digitalTimeFormatter.onLocaleChanged();
        }
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        DigitalTimeFormatter digitalTimeFormatter = flexClockTextViewController.timespec.formatter;
        if (digitalTimeFormatter.formatKind != timeFormatKind) {
            digitalTimeFormatter.formatKind = timeFormatKind;
            digitalTimeFormatter.applyPattern();
        }
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeZoneChanged(TimeZone timeZone) {
        FlexClockTextViewController flexClockTextViewController = this.this$0;
        flexClockTextViewController.timespec.formatter.timeKeeper.setTimeZone(timeZone);
        flexClockTextViewController.refreshTime();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void setReactiveTouchInteractionEnabled(boolean z) {
        this.isReactiveTouchInteractionEnabled = z;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onAlarmDataChanged(AlarmData alarmData) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onWeatherDataChanged(WeatherData weatherData) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onZenDataChanged(ZenData zenData) {
    }
}
