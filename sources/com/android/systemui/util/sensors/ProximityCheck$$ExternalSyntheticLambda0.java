package com.android.systemui.util.sensors;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProximityCheck$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ThresholdSensorEvent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThresholdSensorEvent thresholdSensorEvent = this.f$0;
        ((Consumer) obj).accept(thresholdSensorEvent == null ? null : Boolean.valueOf(thresholdSensorEvent.mBelow));
    }
}
