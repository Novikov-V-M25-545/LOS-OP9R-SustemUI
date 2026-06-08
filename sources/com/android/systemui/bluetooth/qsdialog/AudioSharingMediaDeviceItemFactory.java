package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.util.Pair;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingMediaDeviceItemFactory extends DeviceItemFactory {
    public LocalBluetoothManager localBluetoothManager;

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public final DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        DeviceItemType deviceItemType = DeviceItemType.AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE;
        String connectionSummary = cachedBluetoothDevice.getConnectionSummary();
        if (connectionSummary == null || connectionSummary.length() == 0) {
            connectionSummary = null;
        }
        if (connectionSummary == null) {
            connectionSummary = context.getString(R.string.quick_settings_bluetooth_device_audio_sharing);
        }
        int i = cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.settingslib_switch_bar_bg_on;
        boolean z = !cachedBluetoothDevice.isBusy();
        String name = cachedBluetoothDevice.getName();
        Pair drawableWithDescription = cachedBluetoothDevice.getDrawableWithDescription();
        kotlin.Pair pair = new kotlin.Pair(drawableWithDescription.first, drawableWithDescription.second);
        Integer numValueOf = Integer.valueOf(i);
        boolean z2 = !cachedBluetoothDevice.isBusy();
        DeviceItem deviceItem = new DeviceItem();
        deviceItem.type = deviceItemType;
        deviceItem.cachedBluetoothDevice = cachedBluetoothDevice;
        deviceItem.deviceName = name;
        deviceItem.connectionSummary = connectionSummary;
        deviceItem.iconWithDescription = pair;
        deviceItem.background = numValueOf;
        deviceItem.isEnabled = z2;
        deviceItem.actionAccessibilityLabel = "";
        deviceItem.isActive = z;
        deviceItem.actionIconRes = R.drawable.ic_check;
        deviceItem.actionIconAccessibilityLabelRes = R.string.accessibility_bluetooth_device_settings_checkmark_with_name;
        VarHandle.storeStoreFence();
        return deviceItem;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public final boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2) {
        return z2 && !z && BluetoothUtils.hasConnectedBroadcastSource(cachedBluetoothDevice, this.localBluetoothManager);
    }
}
