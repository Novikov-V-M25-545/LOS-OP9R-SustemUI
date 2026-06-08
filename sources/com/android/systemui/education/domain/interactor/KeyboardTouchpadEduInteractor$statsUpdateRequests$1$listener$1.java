package com.android.systemui.education.domain.interactor;

import com.android.systemui.LauncherProxyService;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadEduInteractor$statsUpdateRequests$1$listener$1 implements LauncherProxyService.LauncherProxyListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void updateContextualEduStats(boolean z, GestureType gestureType) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        KeyboardTouchpadEduInteractor.StatsUpdateRequest statsUpdateRequest = new KeyboardTouchpadEduInteractor.StatsUpdateRequest();
        statsUpdateRequest.isTrackpadGesture = z;
        statsUpdateRequest.gestureType = gestureType;
        VarHandle.storeStoreFence();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(statsUpdateRequest);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "KeyboardTouchpadEduInteractor", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
