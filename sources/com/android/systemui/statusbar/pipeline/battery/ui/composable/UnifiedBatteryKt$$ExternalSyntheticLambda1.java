package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BatteryViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BatteryViewModel batteryViewModel = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(((Number) batteryViewModel.batteryIconStyle$delegate.getValue()).intValue());
            case 1:
                return (Integer) batteryViewModel.level$delegate.getValue();
            case 2:
                Boolean bool = (Boolean) batteryViewModel.isBatteryPercentInsideIconSettingEnabled$delegate.getValue();
                bool.getClass();
                return bool;
            case 3:
                Boolean bool2 = (Boolean) batteryViewModel.isFull$delegate.getValue();
                bool2.booleanValue();
                return bool2;
            default:
                return batteryViewModel.getGlyphList();
        }
    }
}
