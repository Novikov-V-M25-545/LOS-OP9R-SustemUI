package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteModemStateCallback;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1 implements SatelliteModemStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    public final void onSatelliteModemStateChanged(int i) {
        SatelliteConnectionState satelliteConnectionState;
        LogBuffer logBuffer = this.this$0.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        SatelliteConnectionState.Companion.getClass();
        switch (i) {
            case -1:
                satelliteConnectionState = SatelliteConnectionState.Unknown;
                break;
            case 0:
            case 1:
            case 6:
                satelliteConnectionState = SatelliteConnectionState.On;
                break;
            case 2:
            case 3:
            case 7:
                satelliteConnectionState = SatelliteConnectionState.Connected;
                break;
            case 4:
            case 5:
                satelliteConnectionState = SatelliteConnectionState.Off;
                break;
            default:
                satelliteConnectionState = SatelliteConnectionState.Unknown;
                break;
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(satelliteConnectionState);
    }
}
