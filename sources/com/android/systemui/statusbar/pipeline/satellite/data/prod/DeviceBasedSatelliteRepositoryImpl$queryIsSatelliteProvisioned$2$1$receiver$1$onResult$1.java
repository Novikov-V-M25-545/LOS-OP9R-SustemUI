package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1 implements Function1 {
    public /* synthetic */ boolean $result;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("requestIsProvisioned.onResult: ", this.$result);
    }
}
