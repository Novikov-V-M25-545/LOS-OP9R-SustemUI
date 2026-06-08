package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, false, this.f$0, 63);
            case 1:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, this.f$0, false, false, 123);
            case 2:
                return this.f$0 ? new BatteryCallbackState(95) : BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, false, false, 95);
            default:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, this.f$0, false, 111);
        }
    }
}
