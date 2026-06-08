package com.android.systemui.bluetooth.qsdialog;

import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothCallback;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothAutoOnRepository$isAutoOn$1$1$listener$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAutoOnStateChanged(int i) {
        if (i == 1 || i == 2) {
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(i == 2));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("BluetoothAutoOnRepository", "Failed to send onAutoOnStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
