package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.net.wifi.WifiManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiRepositoryImpl$wifiActivity$1$callback$1 implements WifiManager.TrafficStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ WifiRepositoryImpl this$0;

    public final void onStateChanged(int i) {
        LogBuffer logBuffer = this.this$0.inputLogger;
        LogMessage logMessageObtain = logBuffer.obtain("WifiTrackerLibInputLog", LogLevel.DEBUG, new WifiRepositoryImpl$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain).str1 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "INVALID" : "INOUT" : "OUT" : "IN" : "NONE";
        logBuffer.commit(logMessageObtain);
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(DataActivityModelKt.toWifiDataActivityModel(i));
    }
}
