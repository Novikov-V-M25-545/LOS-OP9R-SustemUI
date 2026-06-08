package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onAllAuthenticatorsRegistered(int i) {
        if (i == 2) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(this.this$0.getFpSensorType());
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("DeviceEntryFingerprintAuthRepositoryImpl", "Failed to send onAllAuthenticatorsRegistered, emitting fpSensorType - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
