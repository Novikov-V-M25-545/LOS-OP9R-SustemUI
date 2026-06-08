package com.android.systemui.biometrics.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptRepositoryImpl$isShowing$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onBiometricPromptDismissed() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.FALSE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("PromptRepositoryImpl", "Failed to send unset isShowing - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onBiometricPromptShown() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.TRUE);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("PromptRepositoryImpl", "Failed to send set isShowing - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
