package com.android.keyguard;

import com.android.keyguard.ClockEventController;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import java.util.TimeZone;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        ClockEventController clockEventController = this.this$0;
        clockEventController.isKeyguardVisible = z;
        if (z) {
            refreshTime();
        }
        ClockEventController.TimeListener timeListener = clockEventController.smallTimeListener;
        if (timeListener != null) {
            timeListener.update(clockEventController.getShouldTimeListenerRun());
        }
        ClockEventController.TimeListener timeListener2 = clockEventController.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.update(clockEventController.getShouldTimeListenerRun());
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        refreshTime();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeFormatChanged() {
        ClockEventController clockEventController = this.this$0;
        ClockController clockController = clockEventController.clock;
        if (clockController != null) {
            clockController.getEvents().onTimeFormatChanged(ClockEventController.getTimeFormatKind$default(clockEventController));
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeZoneChanged(TimeZone timeZone) {
        ClockController clockController = this.this$0.clock;
        if (clockController != null) {
            clockController.getEvents().onTimeZoneChanged(android.icu.util.TimeZone.getTimeZone(timeZone.getID()));
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        ClockEventController clockEventController = this.this$0;
        ClockController clockController = clockEventController.clock;
        if (clockController != null) {
            clockController.getEvents().onTimeFormatChanged(TimeFormatKind.Companion.getFromContext(clockEventController.context, i));
        }
        clockEventController.zenModeCallback.onNextAlarmChanged();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onWeatherDataChanged(WeatherData weatherData) {
        ClockEventController clockEventController = this.this$0;
        clockEventController.weatherData = weatherData;
        ClockController clockController = clockEventController.clock;
        if (clockController != null) {
            clockController.getEvents().onWeatherDataChanged(weatherData);
        }
    }

    public final void refreshTime() {
        ClockFaceController largeClock;
        ClockFaceEvents events;
        ClockFaceController smallClock;
        ClockFaceEvents events2;
        ClockEventController clockEventController = this.this$0;
        ClockController clockController = clockEventController.clock;
        if (clockController != null && (smallClock = clockController.getSmallClock()) != null && (events2 = smallClock.getEvents()) != null) {
            events2.onTimeTick();
        }
        ClockController clockController2 = clockEventController.clock;
        if (clockController2 == null || (largeClock = clockController2.getLargeClock()) == null || (events = largeClock.getEvents()) == null) {
            return;
        }
        events.onTimeTick();
    }
}
