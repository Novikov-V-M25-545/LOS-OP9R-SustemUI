package com.android.systemui.media.controls.domain.resume;

import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Utils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaResumeListener$setManager$1 implements TunerService.Tunable {
    public /* synthetic */ MediaResumeListener this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        MediaResumeListener mediaResumeListener = this.this$0;
        boolean zUseMediaResumption = Utils.useMediaResumption(mediaResumeListener.context);
        mediaResumeListener.useMediaResumption = zUseMediaResumption;
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = mediaResumeListener.mediaDataManager;
        if (legacyMediaDataManagerImpl == null) {
            legacyMediaDataManagerImpl = null;
        }
        if (legacyMediaDataManagerImpl.useMediaResumption == zUseMediaResumption) {
            return;
        }
        legacyMediaDataManagerImpl.useMediaResumption = zUseMediaResumption;
        if (zUseMediaResumption) {
            return;
        }
        Map map = legacyMediaDataManagerImpl.mediaEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((MediaData) entry.getValue()).active) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            legacyMediaDataManagerImpl.mediaEntries.remove(entry2.getKey());
            LegacyMediaDataManagerImpl.notifyMediaDataRemoved$default(legacyMediaDataManagerImpl, (String) entry2.getKey());
            legacyMediaDataManagerImpl.logger.logMediaRemoved(((MediaData) entry2.getValue()).appUid, ((MediaData) entry2.getValue()).packageName, ((MediaData) entry2.getValue()).instanceId);
        }
    }
}
