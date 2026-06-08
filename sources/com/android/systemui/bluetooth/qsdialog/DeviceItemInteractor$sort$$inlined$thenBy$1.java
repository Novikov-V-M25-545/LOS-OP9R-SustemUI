package com.android.systemui.bluetooth.qsdialog;

import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItemInteractor$sort$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ List $mostRecentlyConnectedDevices$inlined;
    public /* synthetic */ DeviceItemInteractor$sort$$inlined$compareBy$1 $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        DeviceItem deviceItem = (DeviceItem) obj;
        List list = this.$mostRecentlyConnectedDevices$inlined;
        Integer numValueOf = list != null ? Integer.valueOf(list.indexOf(deviceItem.cachedBluetoothDevice.mDevice)) : 0;
        DeviceItem deviceItem2 = (DeviceItem) obj2;
        List list2 = this.$mostRecentlyConnectedDevices$inlined;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(numValueOf, list2 != null ? Integer.valueOf(list2.indexOf(deviceItem2.cachedBluetoothDevice.mDevice)) : 0);
    }
}
