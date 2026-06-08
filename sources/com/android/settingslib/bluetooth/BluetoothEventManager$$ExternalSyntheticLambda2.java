package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.util.Log;
import com.android.systemui.keyboard.KeyboardUI;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.Objects;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothEventManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ BluetoothEventManager f$0;
    public /* synthetic */ LocalBluetoothLeBroadcast f$1;
    public /* synthetic */ CachedBluetoothDevice f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothEventManager bluetoothEventManager = this.f$0;
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.f$1;
        CachedBluetoothDevice cachedBluetoothDevice = this.f$2;
        int i = this.f$3;
        LocalBluetoothManager localBluetoothManager = bluetoothEventManager.mBtManager;
        if (!"com.android.systemui".equals(localBluetoothLeBroadcast.mContext.getPackageName())) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not a valid caller");
            return;
        }
        KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
        if (!(cachedBluetoothDevice == null ? false : cachedBluetoothDevice.getProfiles().stream().anyMatch(new BluetoothUtils$$ExternalSyntheticLambda7(1)))) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not a media device");
            return;
        }
        Timestamp timestamp = cachedBluetoothDevice.mBondTimestamp;
        if (timestamp != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - timestamp.getTime();
            if (jCurrentTimeMillis <= 30000) {
                Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, just bond within " + jCurrentTimeMillis);
                return;
            }
        }
        if (!localBluetoothLeBroadcast.isEnabled(null)) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not broadcasting");
            return;
        }
        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
        if (bluetoothDevice == null) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, null device");
            return;
        }
        if (BluetoothUtils.hasConnectedBroadcastSourceForBtDevice(bluetoothDevice, localBluetoothManager)) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, already has source");
            return;
        }
        String fastPairCustomizedField = BluetoothUtils.getFastPairCustomizedField(bluetoothDevice, "REJOIN_LE_BROADCAST_ID");
        int i2 = localBluetoothLeBroadcast.mBroadcastId;
        if (i2 != -1 && Objects.equals(fastPairCustomizedField, String.valueOf(i2))) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, auto rejoin device");
            return;
        }
        Stream stream = cachedBluetoothDevice.getProfiles().stream();
        BluetoothUtils$$ExternalSyntheticLambda11 bluetoothUtils$$ExternalSyntheticLambda11 = new BluetoothUtils$$ExternalSyntheticLambda11();
        bluetoothUtils$$ExternalSyntheticLambda11.f$0 = cachedBluetoothDevice;
        VarHandle.storeStoreFence();
        boolean zAnyMatch = stream.anyMatch(bluetoothUtils$$ExternalSyntheticLambda11);
        if (zAnyMatch && i != 29) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, lea sink, not the assistant profile");
            return;
        }
        Stream stream2 = cachedBluetoothDevice.getProfiles().stream();
        LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1 localBluetoothLeBroadcast$$ExternalSyntheticLambda1 = new LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1();
        localBluetoothLeBroadcast$$ExternalSyntheticLambda1.f$0 = i;
        localBluetoothLeBroadcast$$ExternalSyntheticLambda1.f$1 = cachedBluetoothDevice;
        VarHandle.storeStoreFence();
        boolean zNoneMatch = stream2.noneMatch(localBluetoothLeBroadcast$$ExternalSyntheticLambda1);
        if (!zAnyMatch && !zNoneMatch) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, classic sink, not the first profile");
            return;
        }
        Intent intent = new Intent("com.android.settings.action.BLUETOOTH_LE_AUDIO_SHARING_DEVICE_CONNECTED");
        intent.putExtra("BLUETOOTH_DEVICE", bluetoothDevice);
        intent.setPackage("com.android.settings");
        Log.d("LocalBluetoothLeBroadcast", "notify device connected, device = " + bluetoothDevice.getAnonymizedAddress());
        localBluetoothLeBroadcast.mContext.sendBroadcast(intent);
    }
}
