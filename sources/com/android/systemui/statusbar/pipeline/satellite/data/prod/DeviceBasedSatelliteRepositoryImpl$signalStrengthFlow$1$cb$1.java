package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.NtnSignalStrength;
import android.telephony.satellite.NtnSignalStrengthCallback;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$cb$1 implements NtnSignalStrengthCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    public final void onNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength) {
        LogBuffer logBuffer = this.this$0.verboseLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(13), null);
        ((LogMessageImpl) logMessageObtain).int1 = ntnSignalStrength.getLevel();
        logBuffer.commit(logMessageObtain);
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(ntnSignalStrength.getLevel()));
    }
}
