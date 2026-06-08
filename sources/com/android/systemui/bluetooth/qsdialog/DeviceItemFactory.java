package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.util.Pair;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceItemFactory {
    public static final Companion Companion = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static DeviceItem createDeviceItem$default(CachedBluetoothDevice cachedBluetoothDevice, DeviceItemType deviceItemType, String str, int i, String str2, boolean z) {
            String name = cachedBluetoothDevice.getName();
            Pair drawableWithDescription = cachedBluetoothDevice.getDrawableWithDescription();
            kotlin.Pair pair = new kotlin.Pair(drawableWithDescription.first, drawableWithDescription.second);
            Integer numValueOf = Integer.valueOf(i);
            boolean z2 = !cachedBluetoothDevice.isBusy();
            DeviceItem deviceItem = new DeviceItem();
            deviceItem.type = deviceItemType;
            deviceItem.cachedBluetoothDevice = cachedBluetoothDevice;
            deviceItem.deviceName = name;
            deviceItem.connectionSummary = str;
            deviceItem.iconWithDescription = pair;
            deviceItem.background = numValueOf;
            deviceItem.isEnabled = z2;
            deviceItem.actionAccessibilityLabel = str2;
            deviceItem.isActive = z;
            deviceItem.actionIconRes = R.drawable.ic_settings_24dp;
            deviceItem.actionIconAccessibilityLabelRes = R.string.accessibility_bluetooth_device_settings_gear_with_name;
            VarHandle.storeStoreFence();
            return deviceItem;
        }
    }

    public abstract DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice);

    public abstract boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2);
}
