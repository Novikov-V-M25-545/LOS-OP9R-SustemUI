package com.android.settingslib.media;

import android.media.SuggestedDeviceInfo;
import com.android.settingslib.media.LocalMediaManager;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceManager$localMediaManagerDeviceCallback$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ SuggestedDeviceManager this$0;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        boolean zUpdateSuggestedDeviceStateLocked;
        SuggestedDeviceManager suggestedDeviceManager = this.this$0;
        synchronized (suggestedDeviceManager.lock) {
            try {
                List list2 = CollectionsKt.toList(list);
                if (list2 == null) {
                    list2 = EmptyList.INSTANCE;
                }
                suggestedDeviceManager.mediaDevices = list2;
                zUpdateSuggestedDeviceStateLocked = suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceManager.topSuggestion, list2);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zUpdateSuggestedDeviceStateLocked) {
            this.this$0.dispatchOnSuggestedDeviceUpdated();
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceSuggestionsUpdated(List list) {
        boolean zUpdateSuggestedDeviceStateLocked;
        SuggestedDeviceManager suggestedDeviceManager = this.this$0;
        synchronized (suggestedDeviceManager.lock) {
            SuggestedDeviceInfo suggestedDeviceInfo = (SuggestedDeviceInfo) CollectionsKt.firstOrNull(list);
            suggestedDeviceManager.topSuggestion = suggestedDeviceInfo;
            zUpdateSuggestedDeviceStateLocked = suggestedDeviceManager.updateSuggestedDeviceStateLocked(suggestedDeviceInfo, suggestedDeviceManager.mediaDevices);
        }
        if (zUpdateSuggestedDeviceStateLocked) {
            this.this$0.dispatchOnSuggestedDeviceUpdated();
        }
    }
}
