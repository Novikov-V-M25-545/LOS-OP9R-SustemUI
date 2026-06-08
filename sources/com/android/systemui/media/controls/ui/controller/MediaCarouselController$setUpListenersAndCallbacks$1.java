package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.Utils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$1 implements MediaDataManager.Listener {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        MediaCarouselController mediaCarouselController = this.this$0;
        MediaCarouselControllerLogger mediaCarouselControllerLogger = mediaCarouselController.debugLogger;
        boolean z = mediaData.active;
        LogBuffer logBuffer = mediaCarouselControllerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        MediaCarouselController$setUpListenersAndCallbacks$5 mediaCarouselController$setUpListenersAndCallbacks$5 = new MediaCarouselController$setUpListenersAndCallbacks$5(1);
        mediaCarouselController$setUpListenersAndCallbacks$5.this$0 = mediaCarouselController;
        VarHandle.storeStoreFence();
        mediaCarouselController.addOrUpdatePlayer(str, str2, mediaData, mediaCarouselController$setUpListenersAndCallbacks$5);
        Boolean bool = mediaData.isPlaying;
        if (!((bool != null ? bool.booleanValue() ^ true : mediaData.isClearable) && !mediaData.active) || Utils.useMediaResumption(mediaCarouselController.context)) {
            mediaCarouselController.keysNeedRemoval.remove(str);
        } else {
            if (mediaCarouselController.visualStabilityProvider.isReorderingAllowed && !mediaCarouselController.isOnLockscreen()) {
                MediaPlayerData.INSTANCE.getClass();
                onMediaDataRemoved(str, MediaPlayerData.isSwipedAway);
            } else {
                MediaPlayerData.INSTANCE.getClass();
                mediaCarouselController.isUserInitiatedRemovalQueued = MediaPlayerData.isSwipedAway;
                mediaCarouselController.keysNeedRemoval.add(str);
            }
        }
        MediaPlayerData.INSTANCE.getClass();
        MediaPlayerData.isSwipedAway = false;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        MediaCarouselController mediaCarouselController = this.this$0;
        LogBuffer logBuffer = mediaCarouselController.debugLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        MediaCarouselController.removePlayer$default(mediaCarouselController, str, z, 2);
    }
}
