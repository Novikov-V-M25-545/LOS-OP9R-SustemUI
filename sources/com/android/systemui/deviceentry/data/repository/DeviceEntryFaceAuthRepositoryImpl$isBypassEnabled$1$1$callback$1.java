package com.android.systemui.deviceentry.data.repository;

import android.util.Log;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(z));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("DeviceEntryFaceAuthRepository", "Failed to send BypassStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
