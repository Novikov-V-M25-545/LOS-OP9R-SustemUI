package com.android.systemui.bluetooth.qsdialog;

import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothCallback;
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
public final class DeviceItemInteractor$deviceItemUpdateRequest$1$listener$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceItemInteractor this$0;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("DeviceItemInteractor", "Failed to send onAclConnectionStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        BluetoothTileDialogLogger bluetoothTileDialogLogger = this.this$0.logger;
        String address = cachedBluetoothDevice != null ? cachedBluetoothDevice.mDevice.getAddress() : null;
        LogBuffer logBuffer = bluetoothTileDialogLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("DeviceItemInteractor", "Failed to send onActiveDeviceChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        BluetoothTileDialogLogger bluetoothTileDialogLogger = this.this$0.logger;
        String address = cachedBluetoothDevice.mDevice.getAddress();
        String strValueOf = String.valueOf(i);
        LogBuffer logBuffer = bluetoothTileDialogLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = address;
        logMessageImpl.str2 = strValueOf;
        logMessageImpl.int1 = i2;
        logBuffer.commit(logMessageObtain);
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("DeviceItemInteractor", "Failed to send onProfileConnectionStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
