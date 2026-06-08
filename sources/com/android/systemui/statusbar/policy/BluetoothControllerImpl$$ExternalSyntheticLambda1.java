package com.android.systemui.statusbar.policy;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BluetoothControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothControllerImpl bluetoothControllerImpl = this.f$0;
        LocalBluetoothManager localBluetoothManager = bluetoothControllerImpl.mLocalBluetoothManager;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (CachedBluetoothDevice cachedBluetoothDevice : localBluetoothManager != null ? localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy() : Collections.EMPTY_LIST) {
            for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getProfiles()) {
                int profileId = localBluetoothProfile.getProfileId();
                boolean zIsConnectedProfile = cachedBluetoothDevice.isConnectedProfile(localBluetoothProfile);
                if (profileId == 1 || profileId == 2 || profileId == 21 || profileId == 22) {
                    z2 |= zIsConnectedProfile;
                } else {
                    z3 |= zIsConnectedProfile;
                }
            }
        }
        if (z2 && !z3) {
            z = true;
        }
        if (z != bluetoothControllerImpl.mAudioProfileOnly) {
            bluetoothControllerImpl.mAudioProfileOnly = z;
            bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
        }
    }
}
