package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 implements Consumer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        LogBuffer logBuffer = this.this$0.logBuffer;
        DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0();
        deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0.f$0 = bool;
        VarHandle.storeStoreFence();
        logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0, null));
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        bool.getClass();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(bool);
    }
}
