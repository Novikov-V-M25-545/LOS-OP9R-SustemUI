package com.android.settingslib.bluetooth;

import androidx.collection.ArraySet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ HearingAidDeviceManager f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        ArraySet arraySet = new ArraySet(0);
        arraySet.add(cachedBluetoothDevice);
        Set set = cachedBluetoothDevice.mMemberDevices;
        if (set.isEmpty()) {
            CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice.mSubDevice;
            if (cachedBluetoothDevice2 != null) {
                arraySet.add(cachedBluetoothDevice2);
            }
        } else {
            arraySet.addAll(set);
        }
        return arraySet.stream();
    }
}
