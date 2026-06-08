package com.android.systemui.media.controls.domain.pipeline;

import android.util.Log;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.SuggestedDeviceManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager$Entry$onDeviceListUpdate$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager.Entry this$0;

    public /* synthetic */ MediaDeviceManager$Entry$onDeviceListUpdate$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zUpdateSuggestedDeviceStateLocked;
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateCurrent(true);
                return;
            case 1:
                this.this$0.updateCurrent(true);
                return;
            default:
                SuggestedDeviceManager suggestedDeviceManager = this.this$0.suggestedDeviceManager;
                LocalMediaManager localMediaManager = suggestedDeviceManager.localMediaManager;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - localMediaManager.mLastSuggestionRequestTime > 5000) {
                    Log.i("LocalMediaManager", "requesting device suggestion");
                    localMediaManager.mLastSuggestionRequestTime = jCurrentTimeMillis;
                    localMediaManager.mInfoMediaManager.requestDeviceSuggestion();
                } else {
                    Log.d("LocalMediaManager", "requesting device suggestion throttled, elapsed time: " + (jCurrentTimeMillis - localMediaManager.mLastSuggestionRequestTime));
                }
                synchronized (suggestedDeviceManager.lock) {
                    zUpdateSuggestedDeviceStateLocked = false;
                    if (suggestedDeviceManager.hideSuggestedDeviceState) {
                        suggestedDeviceManager.hideSuggestedDeviceState = false;
                        zUpdateSuggestedDeviceStateLocked = suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, suggestedDeviceManager.mediaDevices);
                    }
                    break;
                }
                if (zUpdateSuggestedDeviceStateLocked) {
                    suggestedDeviceManager.dispatchOnSuggestedDeviceUpdated();
                    return;
                }
                return;
        }
    }
}
