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
public final class AvailableAudioSharingMediaDeviceItemFactory extends AvailableMediaDeviceItemFactory {
    public LocalBluetoothManager localBluetoothManager;

    @Override // com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory, com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public final DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        DeviceItemType deviceItemType = DeviceItemType.AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE;
        String string = context.getString(R.string.quick_settings_bluetooth_device_audio_sharing_or_switch_active);
        int i = cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.bluetooth_tile_dialog_bg_off;
        String name = cachedBluetoothDevice.getName();
        Pair drawableWithDescription = cachedBluetoothDevice.getDrawableWithDescription();
        kotlin.Pair pair = new kotlin.Pair(drawableWithDescription.first, drawableWithDescription.second);
        Integer numValueOf = Integer.valueOf(i);
        boolean z = !cachedBluetoothDevice.isBusy();
        DeviceItem deviceItem = new DeviceItem();
        deviceItem.type = deviceItemType;
        deviceItem.cachedBluetoothDevice = cachedBluetoothDevice;
        deviceItem.deviceName = name;
        deviceItem.connectionSummary = string;
        deviceItem.iconWithDescription = pair;
        deviceItem.background = numValueOf;
        deviceItem.isEnabled = z;
        deviceItem.actionAccessibilityLabel = "";
        deviceItem.isActive = false;
        deviceItem.actionIconRes = R.drawable.ic_add;
        deviceItem.actionIconAccessibilityLabelRes = R.string.accessibility_bluetooth_device_settings_plus_button_with_name;
        VarHandle.storeStoreFence();
        return deviceItem;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory, com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public final boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2) {
        return z2 && !z && super.isFilterMatched(context, cachedBluetoothDevice, false, true) && BluetoothUtils.isAvailableAudioSharingMediaBluetoothDevice(cachedBluetoothDevice, this.localBluetoothManager);
    }
}
