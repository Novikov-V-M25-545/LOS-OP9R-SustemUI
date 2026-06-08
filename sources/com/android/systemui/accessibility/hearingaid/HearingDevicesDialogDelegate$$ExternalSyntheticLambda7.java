package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda7 implements Function {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        Context context = hearingDevicesDialogDelegate.mDialog.getContext();
        if (cachedBluetoothDevice == null) {
            return null;
        }
        int mode = hearingDevicesDialogDelegate.mAudioManager.getMode();
        boolean z = true;
        if (mode != 1 && mode != 2 && mode != 3) {
            z = false;
        }
        for (DeviceItemFactory deviceItemFactory : hearingDevicesDialogDelegate.mHearingDeviceItemFactoryList) {
            if (deviceItemFactory.isFilterMatched(context, cachedBluetoothDevice, z, false)) {
                return deviceItemFactory.create(context, cachedBluetoothDevice);
            }
        }
        return null;
    }
}
