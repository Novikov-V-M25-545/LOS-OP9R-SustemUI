package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothCallback;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ BluetoothStateInteractor this$0;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onBluetoothStateChanged(int i) {
        if (i == 10 || i == 12) {
            this.this$0.logger.logBluetoothState(BluetoothStateStage.BLUETOOTH_STATE_CHANGE_RECEIVED, BluetoothAdapter.nameForState(i));
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(i == 12));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("BtStateInteractor", "Failed to send onBluetoothStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
