package com.android.settingslib.satellite;

import android.telephony.satellite.SatelliteModemStateCallback;
import android.util.Log;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SatelliteDialogUtils$getIsSessionStartedFlow$1$callback$1 implements SatelliteModemStateCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onSatelliteModemStateChanged(int i) {
        boolean z = (i == -1 || i == 4 || i == 5) ? false : true;
        Log.i("SatelliteDialogUtils", "Satellite modem state changed: state=" + i + ", isSessionStarted=" + z);
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
    }
}
