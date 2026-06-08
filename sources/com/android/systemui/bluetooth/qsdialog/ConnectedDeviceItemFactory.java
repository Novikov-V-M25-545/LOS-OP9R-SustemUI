package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ConnectedDeviceItemFactory extends DeviceItemFactory {
    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public final DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        DeviceItemType deviceItemType = DeviceItemType.CONNECTED_BLUETOOTH_DEVICE;
        String connectionSummary = cachedBluetoothDevice.getConnectionSummary();
        if (connectionSummary == null || connectionSummary.length() == 0) {
            connectionSummary = null;
        }
        if (connectionSummary == null) {
            connectionSummary = context.getString(R.string.quick_settings_bluetooth_device_connected);
        }
        return DeviceItemFactory.Companion.createDeviceItem$default(cachedBluetoothDevice, deviceItemType, connectionSummary, cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.bluetooth_tile_dialog_bg_off, context.getString(R.string.accessibility_quick_settings_bluetooth_device_tap_to_disconnect), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d A[RETURN] */
    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isFilterMatched(android.content.Context r2, com.android.settingslib.bluetooth.CachedBluetoothDevice r3, boolean r4, boolean r5) {
        /*
            r1 = this;
            android.bluetooth.BluetoothDevice r1 = r3.mDevice
            boolean r1 = com.android.settingslib.bluetooth.BluetoothUtils.isExclusivelyManagedBluetoothDevice(r2, r1)
            r2 = 0
            if (r1 != 0) goto L4e
            r1 = 2
            r5 = 1
            if (r4 == 0) goto Lf
            r4 = r5
            goto L10
        Lf:
            r4 = r1
        L10:
            boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.isDeviceConnected(r3)
            if (r0 == 0) goto L4a
            boolean r0 = r3.isConnectedAshaHearingAidDevice()
            if (r0 != 0) goto L4a
            boolean r0 = r3.isConnectedLeAudioDevice()
            if (r0 == 0) goto L23
            goto L4a
        L23:
            if (r4 == r5) goto L3b
            if (r4 == r1) goto L28
            goto L4a
        L28:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r4 = r3.mProfileManager
            com.android.settingslib.bluetooth.A2dpProfile r4 = r4.mA2dpProfile
            if (r4 == 0) goto L38
            android.bluetooth.BluetoothDevice r3 = r3.mDevice
            int r3 = r4.getConnectionStatus(r3)
            if (r3 != r1) goto L38
        L36:
            r1 = r5
            goto L39
        L38:
            r1 = r2
        L39:
            r1 = r1 ^ r5
            goto L4b
        L3b:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r4 = r3.mProfileManager
            com.android.settingslib.bluetooth.HeadsetProfile r4 = r4.mHeadsetProfile
            if (r4 == 0) goto L38
            android.bluetooth.BluetoothDevice r3 = r3.mDevice
            int r3 = r4.getConnectionStatus(r3)
            if (r3 != r1) goto L38
            goto L36
        L4a:
            r1 = r2
        L4b:
            if (r1 == 0) goto L4e
            return r5
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.ConnectedDeviceItemFactory.isFilterMatched(android.content.Context, com.android.settingslib.bluetooth.CachedBluetoothDevice, boolean, boolean):boolean");
    }
}
