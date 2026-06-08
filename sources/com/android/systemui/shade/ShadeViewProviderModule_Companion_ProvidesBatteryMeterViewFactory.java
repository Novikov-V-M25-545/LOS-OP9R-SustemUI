package com.android.systemui.shade;

import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.systemui.battery.BatteryMeterView;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesBatteryMeterViewFactory implements Provider {
    public static BatteryMeterView providesBatteryMeterView(MotionLayout motionLayout) {
        BatteryMeterView batteryMeterView = (BatteryMeterView) motionLayout.requireViewById(R.id.batteryRemainingIcon);
        batteryMeterView.getClass();
        return batteryMeterView;
    }
}
