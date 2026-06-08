package com.android.systemui.education.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserContextualEducationRepository$keyboardShortcutTriggered$1$listener$1 implements InputManager.KeyGestureEventListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onKeyGestureEvent(KeyGestureEvent keyGestureEvent) {
        if (keyGestureEvent.getKeyGestureType() == 21) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(GestureType.ALL_APPS);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "UserContextualEducationRepository", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
