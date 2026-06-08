package com.android.systemui.battery;

import android.R;
import android.provider.Settings;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BatteryMeterView$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ BatteryMeterView f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        BatteryMeterView batteryMeterView = this.f$0;
        int i = BatteryMeterView.$r8$clinit;
        return Integer.valueOf(Settings.System.getIntForUser(batteryMeterView.getContext().getContentResolver(), "status_bar_show_battery_percent", batteryMeterView.getContext().getResources().getBoolean(R.bool.config_defaultEmergencyGestureSoundEnabled) ? 1 : 0, -2));
    }
}
