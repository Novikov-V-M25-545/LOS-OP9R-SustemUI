package com.android.settingslib.media;

import android.util.Log;
import com.android.settingslib.media.LocalMediaManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ String $deviceId;
    public /* synthetic */ SuggestedDeviceConnectionManager this$0;

    public final void checkConnectionStatus() {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        String str = this.$deviceId;
        MediaDevice mediaDevice = this.this$0.localMediaManager.mCurrentConnectedDevice;
        if (Intrinsics.areEqual(mediaDevice != null ? mediaDevice.getId() : null, str)) {
            Log.i("SuggestedDeviceConnectionManager", "Successfully connected to device. id = " + str);
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(Boolean.TRUE);
            }
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        checkConnectionStatus();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice) {
        checkConnectionStatus();
    }
}
