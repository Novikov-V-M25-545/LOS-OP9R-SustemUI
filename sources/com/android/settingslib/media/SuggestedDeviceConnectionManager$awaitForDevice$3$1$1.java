package com.android.settingslib.media;

import android.util.Log;
import com.android.settingslib.media.LocalMediaManager;
import java.util.List;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceConnectionManager$awaitForDevice$3$1$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ String $suggestedRouteId;
    public /* synthetic */ SuggestedDeviceConnectionManager this$0;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
        String str = this.$suggestedRouteId;
        int i = SuggestedDeviceConnectionManager.$r8$clinit;
        suggestedDeviceConnectionManager.getClass();
        MediaDevice deviceByRouteId = SuggestedDeviceConnectionManager.getDeviceByRouteId(str, list);
        if (deviceByRouteId != null) {
            Log.i("SuggestedDeviceConnectionManager", "Scan found matched device. routeId = " + str);
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(deviceByRouteId);
            }
        }
    }
}
