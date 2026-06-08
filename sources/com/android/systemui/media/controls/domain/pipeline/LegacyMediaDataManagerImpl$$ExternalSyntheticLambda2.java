package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSession;
import android.util.Log;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LegacyMediaDataManagerImpl$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ LegacyMediaDataManagerImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.f$0;
        String str = (String) obj;
        FragmentManagerViewModel$$ExternalSyntheticOutline0.m("session destroyed for ", str, "MediaDataManager");
        MediaData mediaData = (MediaData) legacyMediaDataManagerImpl.mediaEntries.remove(str);
        if (mediaData != null) {
            MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, null, null, null, null, null, null, null, null, null, 0L, 0L, null, 0, 536868863);
            MediaUiEventLogger mediaUiEventLogger = legacyMediaDataManagerImpl.logger;
            MediaSession.Token token = mediaDataCopy$default.token;
            String str2 = mediaDataCopy$default.packageName;
            int i = mediaDataCopy$default.appUid;
            MediaButton mediaButton = mediaDataCopy$default.semanticActions;
            boolean z = token != null;
            if (z && mediaButton != null) {
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Notification removed but using session actions ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.mediaEntries.put(str, mediaDataCopy$default);
                legacyMediaDataManagerImpl.notifyMediaDataLoaded$1(str, str, mediaDataCopy$default);
            } else if (mediaButton == null) {
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Session destroyed but using notification actions ", str, "MediaDataManager");
                legacyMediaDataManagerImpl.mediaEntries.put(str, mediaDataCopy$default);
                legacyMediaDataManagerImpl.notifyMediaDataLoaded$1(str, str, mediaDataCopy$default);
            } else if (mediaDataCopy$default.active && !legacyMediaDataManagerImpl.isAbleToResume$1(mediaDataCopy$default)) {
                Log.d("MediaDataManager", "Removing still-active player " + str);
                LegacyMediaDataManagerImpl.notifyMediaDataRemoved$default(legacyMediaDataManagerImpl, str);
                mediaUiEventLogger.logMediaRemoved(i, str2, mediaDataCopy$default.instanceId);
            } else if (legacyMediaDataManagerImpl.isAbleToResume$1(mediaDataCopy$default)) {
                Log.d("MediaDataManager", "Session (" + z + ") gone for inactive player " + str);
                legacyMediaDataManagerImpl.convertToResumePlayer$1(mediaDataCopy$default, str);
            } else {
                Log.d("MediaDataManager", "Removing player " + str);
                LegacyMediaDataManagerImpl.notifyMediaDataRemoved$default(legacyMediaDataManagerImpl, str);
                mediaUiEventLogger.logMediaRemoved(i, str2, mediaDataCopy$default.instanceId);
            }
        }
        return Unit.INSTANCE;
    }
}
