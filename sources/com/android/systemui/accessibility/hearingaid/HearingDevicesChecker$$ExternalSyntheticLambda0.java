package com.android.systemui.accessibility.hearingaid;

import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesChecker$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesChecker f$0;

    public /* synthetic */ HearingDevicesChecker$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        HearingDevicesChecker hearingDevicesChecker = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        hearingDevicesChecker.getClass();
        switch (i) {
            case 0:
                if (!cachedBluetoothDevice.isHearingDevice() || cachedBluetoothDevice.mDevice.getBondState() == 10 || BluetoothUtils.isExclusivelyManagedBluetoothDevice(hearingDevicesChecker.mContext, cachedBluetoothDevice.mDevice)) {
                }
                break;
            default:
                if (!BluetoothUtils.isActiveMediaDevice(cachedBluetoothDevice) || !BluetoothUtils.isAvailableHearingDevice(cachedBluetoothDevice) || BluetoothUtils.isExclusivelyManagedBluetoothDevice(hearingDevicesChecker.mContext, cachedBluetoothDevice.mDevice)) {
                }
                break;
        }
        return false;
    }
}
