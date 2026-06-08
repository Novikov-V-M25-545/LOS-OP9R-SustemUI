package com.android.settingslib.bluetooth.hearingdevices.ui;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.utils.ThreadUtils;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        switch (i) {
            case 0:
                ambientVolumeUiController.getClass();
                cachedBluetoothDevice.unregisterCallback(ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.unregisterCallback(cachedBluetoothDevice.mDevice);
                break;
            case 1:
                ambientVolumeUiController.getClass();
                cachedBluetoothDevice.registerCallback(ThreadUtils.getBackgroundExecutor(), ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), cachedBluetoothDevice.mDevice);
                break;
            case 2:
                ambientVolumeUiController.getClass();
                cachedBluetoothDevice.unregisterCallback(ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.unregisterCallback(cachedBluetoothDevice.mDevice);
                break;
            case 3:
                cachedBluetoothDevice.registerCallback(ThreadUtils.getBackgroundExecutor(), ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), cachedBluetoothDevice.mDevice);
                break;
            default:
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), cachedBluetoothDevice.mDevice);
                break;
        }
    }
}
