package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothEventManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        int i = this.f$1;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        cachedBluetoothDevice.getClass();
        Log.d("CachedBluetoothDevice", "onActiveDeviceChanged: profile " + BluetoothProfile.getProfileName(i) + ", device " + cachedBluetoothDevice.mDevice.getAnonymizedAddress() + ", isActive " + z);
        if (i == 1) {
            z = cachedBluetoothDevice.mIsActiveDeviceHeadset != z;
            cachedBluetoothDevice.mIsActiveDeviceHeadset = z;
        } else if (i == 2) {
            z = cachedBluetoothDevice.mIsActiveDeviceA2dp != z;
            cachedBluetoothDevice.mIsActiveDeviceA2dp = z;
        } else if (i == 21) {
            z = cachedBluetoothDevice.mIsActiveDeviceHearingAid != z;
            cachedBluetoothDevice.mIsActiveDeviceHearingAid = z;
        } else if (i != 22) {
            Log.w("CachedBluetoothDevice", "onActiveDeviceChanged: unknown profile " + i + " isActive " + z);
        } else {
            z = cachedBluetoothDevice.mIsActiveDeviceLeAudio != z;
            cachedBluetoothDevice.mIsActiveDeviceLeAudio = z;
        }
        if (z) {
            cachedBluetoothDevice.dispatchAttributesChanged();
        }
    }
}
