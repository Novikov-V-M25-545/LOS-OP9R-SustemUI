package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda9 implements Callable {
    public /* synthetic */ CachedBluetoothDevice f$0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte[] metadata;
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        if (BluetoothUtils.isAdvancedDetailsHeader(cachedBluetoothDevice.mDevice)) {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            String str = (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(5)) == null) ? null : new String(metadata);
            Uri uri = str == null ? null : Uri.parse(str);
            if (uri != null && cachedBluetoothDevice.mDrawableCache.get(uri.toString()) == null) {
                cachedBluetoothDevice.mDrawableCache.put(uri.toString(), (BitmapDrawable) BluetoothUtils.getBtDrawableWithDescription(cachedBluetoothDevice.mContext, cachedBluetoothDevice).first);
            }
        }
        return null;
    }
}
