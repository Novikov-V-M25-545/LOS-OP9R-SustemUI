package com.android.systemui.biometrics.domain.interactor;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsOverlayInteractor$udfpsOverlayParams$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        Log.d("UdfpsOverlayInteractor", "udfpsOverlayParams updated " + udfpsOverlayParams);
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(udfpsOverlayParams);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("UdfpsOverlayInteractor", "Failed to send update udfpsOverlayParams - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
