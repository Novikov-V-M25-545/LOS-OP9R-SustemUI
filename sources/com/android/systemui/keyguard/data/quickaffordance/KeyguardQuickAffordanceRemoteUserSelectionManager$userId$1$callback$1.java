package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$tracedConflatedCallbackFlow;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        ProducerScope producerScope = this.$$this$tracedConflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Integer.valueOf(i));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "KeyguardQuickAffordanceMultiUserSelectionManager", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
