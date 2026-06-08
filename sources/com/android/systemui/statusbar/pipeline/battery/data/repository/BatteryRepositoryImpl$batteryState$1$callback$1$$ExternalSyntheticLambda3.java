package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        return BatteryCallbackState.copy$default((BatteryCallbackState) obj, Integer.valueOf(i), this.f$1, false, false, false, 124);
    }
}
