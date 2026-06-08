package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.os.OutcomeReceiver;
import android.telephony.satellite.SatelliteManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1 implements OutcomeReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(this.this$0.logBuffer, "requestIsProvisioned.onError:", (SatelliteManager.SatelliteException) th);
        this.$continuation.resumeWith(Boolean.FALSE);
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        LogBuffer logBuffer = this.this$0.logBuffer;
        DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1 deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1 = new DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1();
        deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1.$result = zBooleanValue;
        VarHandle.storeStoreFence();
        logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1, null));
        this.$continuation.resumeWith(bool);
    }
}
