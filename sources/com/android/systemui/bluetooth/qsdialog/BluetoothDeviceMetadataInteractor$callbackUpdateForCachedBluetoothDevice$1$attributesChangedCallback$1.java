package com.android.systemui.bluetooth.qsdialog;

import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1 implements CachedBluetoothDevice.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
    public /* synthetic */ BluetoothDeviceMetadataInteractor this$0;

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("BluetoothDeviceMetadataInteractor", "Failed to send onAttributesChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
        BluetoothTileDialogLogger bluetoothTileDialogLogger = this.this$0.logger;
        String address = this.$cachedBluetoothDevice.mDevice.getAddress();
        LogBuffer logBuffer = bluetoothTileDialogLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(8), null);
        ((LogMessageImpl) logMessageObtain).str1 = address;
        logBuffer.commit(logMessageObtain);
    }
}
