package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteProvisionStateCallback;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1 implements SatelliteProvisionStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    public final void onSatelliteProvisionStateChanged(boolean z) {
        LogBuffer logBuffer = this.this$0.logBuffer;
        DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1$$ExternalSyntheticLambda0();
        deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1$$ExternalSyntheticLambda0, null));
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
    }
}
