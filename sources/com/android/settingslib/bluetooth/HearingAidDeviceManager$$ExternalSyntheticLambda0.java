package com.android.settingslib.bluetooth;

import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HearingAidDeviceManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Map map = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof HapClientProfile;
            case 1:
                Map map2 = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof CsipSetCoordinatorProfile;
            case 2:
                Map map3 = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof CsipSetCoordinatorProfile;
            case 3:
                CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
                Map map4 = HearingAidDeviceManager.mConnectionStatusListeners;
                return cachedBluetoothDevice.mDevice.getBondState() == 12 && cachedBluetoothDevice.isHearingDevice();
            case 4:
                CachedBluetoothDevice cachedBluetoothDevice2 = (CachedBluetoothDevice) obj;
                Map map5 = HearingAidDeviceManager.mConnectionStatusListeners;
                return !cachedBluetoothDevice2.isConnected() && cachedBluetoothDevice2.mDevice.getBondState() == 12;
            default:
                return ((CachedBluetoothDevice) obj).isConnected();
        }
    }
}
