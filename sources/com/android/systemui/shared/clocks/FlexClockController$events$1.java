package com.android.systemui.shared.clocks;

import android.icu.util.TimeZone;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockController$events$1 implements ClockEvents {
    public boolean isReactiveTouchInteractionEnabled;
    public /* synthetic */ FlexClockController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final boolean isReactiveTouchInteractionEnabled() {
        return this.isReactiveTouchInteractionEnabled;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onAlarmDataChanged(AlarmData alarmData) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onAlarmDataChanged(alarmData);
        flexClockController.largeClock.events.onAlarmDataChanged(alarmData);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onLocaleChanged(Locale locale) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onLocaleChanged(locale);
        flexClockController.largeClock.events.onLocaleChanged(locale);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onTimeFormatChanged(timeFormatKind);
        flexClockController.largeClock.events.onTimeFormatChanged(timeFormatKind);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeZoneChanged(TimeZone timeZone) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onTimeZoneChanged(timeZone);
        flexClockController.largeClock.events.onTimeZoneChanged(timeZone);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onWeatherDataChanged(WeatherData weatherData) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onWeatherDataChanged(weatherData);
        flexClockController.largeClock.events.onWeatherDataChanged(weatherData);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onZenDataChanged(ZenData zenData) {
        FlexClockController flexClockController = this.this$0;
        flexClockController.smallClock.events.onZenDataChanged(zenData);
        flexClockController.largeClock.events.onZenDataChanged(zenData);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void setReactiveTouchInteractionEnabled(boolean z) {
        this.isReactiveTouchInteractionEnabled = z;
        ((FlexClockViewGroup) this.this$0.largeClock.layerController.getView()).isReactiveTouchInteractionEnabled = z;
    }
}
