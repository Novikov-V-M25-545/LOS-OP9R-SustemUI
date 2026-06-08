package com.android.systemui.statusbar.pipeline.battery.data.repository;

import android.content.ContentResolver;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BatteryRepositoryImpl batteryRepositoryImpl = (BatteryRepositoryImpl) this.f$0;
                ((BatteryControllerImpl) batteryRepositoryImpl.controller).removeCallback((BatteryRepositoryImpl$batteryState$1$callback$1) this.f$1);
                break;
            case 1:
                ((ContentResolver) this.f$0).unregisterContentObserver((BatteryRepositoryImpl$batteryIconStyle$1$observer$1) this.f$1);
                break;
            default:
                ((ContentResolver) this.f$0).unregisterContentObserver((BatteryRepositoryImpl$showBatteryPercentMode$1$observer$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
