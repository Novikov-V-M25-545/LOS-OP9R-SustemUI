package com.android.systemui.shared.clocks;

import android.icu.util.TimeZone;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroupController$events$1 implements ClockEvents {
    public /* synthetic */ FlexClockViewGroupController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final boolean isReactiveTouchInteractionEnabled() {
        return this.this$0.view.isReactiveTouchInteractionEnabled;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onLocaleChanged(Locale locale) {
        FlexClockViewGroupController flexClockViewGroupController = this.this$0;
        Iterator it = flexClockViewGroupController.layerControllers.iterator();
        while (it.hasNext()) {
            ((FlexClockViewController) it.next()).getEvents().onLocaleChanged(locale);
        }
        FlexClockViewGroup flexClockViewGroup = flexClockViewGroupController.view;
        flexClockViewGroup.getClass();
        FlexClockViewGroup.updateLocale(locale);
        flexClockViewGroup.requestLayout();
        FlexClockViewGroupController.access$refreshTime(flexClockViewGroupController);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
        FlexClockViewGroupController flexClockViewGroupController = this.this$0;
        Iterator it = flexClockViewGroupController.layerControllers.iterator();
        while (it.hasNext()) {
            ((FlexClockViewController) it.next()).getEvents().onTimeFormatChanged(timeFormatKind);
        }
        FlexClockViewGroupController.access$refreshTime(flexClockViewGroupController);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onTimeZoneChanged(TimeZone timeZone) {
        FlexClockViewGroupController flexClockViewGroupController = this.this$0;
        Iterator it = flexClockViewGroupController.layerControllers.iterator();
        while (it.hasNext()) {
            ((FlexClockViewController) it.next()).getEvents().onTimeZoneChanged(timeZone);
        }
        FlexClockViewGroupController.access$refreshTime(flexClockViewGroupController);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void setReactiveTouchInteractionEnabled(boolean z) {
        this.this$0.view.isReactiveTouchInteractionEnabled = z;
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
