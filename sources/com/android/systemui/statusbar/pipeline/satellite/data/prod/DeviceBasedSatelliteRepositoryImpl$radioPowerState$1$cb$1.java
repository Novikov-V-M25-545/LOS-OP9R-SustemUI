package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.TelephonyCallback;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1 extends TelephonyCallback implements TelephonyCallback.RadioPowerStateListener {
    public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1(ProducerScope producerScope) {
        this.$$this$conflatedCallbackFlow = producerScope;
    }

    public final void onRadioPowerStateChanged(int i) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
    }
}
