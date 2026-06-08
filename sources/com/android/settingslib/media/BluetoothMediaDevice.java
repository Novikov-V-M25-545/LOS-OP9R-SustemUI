package com.android.settingslib.media;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import android.provider.DeviceConfig;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.keyboard.KeyboardUI;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothMediaDevice extends MediaDevice {
    public final CachedBluetoothDevice mCachedDevice;
    public final boolean mIsMutingExpectedDevice;

    public BluetoothMediaDevice(Context context, CachedBluetoothDevice cachedBluetoothDevice, MediaRoute2Info mediaRoute2Info, DynamicRouteAttributes dynamicRouteAttributes, RouteListingPreference.Item item, boolean z) {
        super(context, mediaRoute2Info, dynamicRouteAttributes, item);
        this.mCachedDevice = cachedBluetoothDevice;
        this.mIsMutingExpectedDevice = z;
        initDeviceRecord();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final Drawable getIcon() {
        BluetoothDevice bluetoothDevice = this.mCachedDevice.mDevice;
        KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
        if (!DeviceConfig.getBoolean("settings_ui", "bt_advanced_header_enabled", true)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: advancedEnabled is false");
        } else if (BluetoothUtils.getBooleanMetaData(bluetoothDevice)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: untetheredHeadset is true");
            return this.mContext.getDrawable(R.drawable.ic_earbuds_advanced);
        }
        return (Drawable) BluetoothUtils.getBtClassDrawableWithDescription(this.mContext, this.mCachedDevice).first;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final Drawable getIconWithoutBackground() {
        BluetoothDevice bluetoothDevice = this.mCachedDevice.mDevice;
        KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
        if (!DeviceConfig.getBoolean("settings_ui", "bt_advanced_header_enabled", true)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: advancedEnabled is false");
        } else if (BluetoothUtils.getBooleanMetaData(bluetoothDevice)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: untetheredHeadset is true");
            return this.mContext.getDrawable(R.drawable.ic_earbuds_advanced);
        }
        return (Drawable) BluetoothUtils.getBtClassDrawableWithDescription(this.mContext, this.mCachedDevice).first;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final String getId() {
        return (!this.mCachedDevice.isHearingDevice() || this.mCachedDevice.getHiSyncId() == 0) ? this.mCachedDevice.mDevice.getAddress() : Long.toString(this.mCachedDevice.getHiSyncId());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final String getName() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        return mediaRoute2Info != null ? mediaRoute2Info.getName().toString() : this.mCachedDevice.getName();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final int getSelectionBehavior() {
        return 1;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isCarKitDevice() {
        BluetoothClass bluetoothClass = this.mCachedDevice.mDevice.getBluetoothClass();
        if (bluetoothClass == null) {
            return false;
        }
        int deviceClass = bluetoothClass.getDeviceClass();
        return deviceClass == 1032 || deviceClass == 1056;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isConnected() {
        return this.mCachedDevice.mDevice.getBondState() == 12 && this.mCachedDevice.isConnected();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isFastPairDevice() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mCachedDevice;
        return cachedBluetoothDevice != null && BluetoothUtils.getBooleanMetaData(cachedBluetoothDevice.mDevice);
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isMutingExpectedDevice() {
        return this.mIsMutingExpectedDevice;
    }
}
