package com.android.systemui.topwindoweffects.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.util.Log;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 implements InputManager.KeyGestureEventListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SqueezeEffectRepositoryImpl this$0;

    public final void onKeyGestureEvent(KeyGestureEvent keyGestureEvent) {
        SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl = this.this$0;
        StateFlowImpl stateFlowImpl = squeezeEffectRepositoryImpl._isPowerButtonLongPressed;
        boolean z = false;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(keyGestureEvent.getKeyGestureType() != 5 ? ((Boolean) stateFlowImpl.getValue()).booleanValue() && squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive : !(keyGestureEvent.getAction() != 2 || keyGestureEvent.isCancelled()), stateFlowImpl, null);
        if (!squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive ? !(keyGestureEvent.getKeyGestureType() != 5 || keyGestureEvent.getAction() != 1) : !(keyGestureEvent.getKeyGestureType() == 5 && ((keyGestureEvent.getAction() == 2 && keyGestureEvent.isCancelled()) || (keyGestureEvent.getAction() == 2 && !keyGestureEvent.isCancelled())))) {
            z = true;
        }
        squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive = z;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.isPowerButtonDownAndPowerKeySingleGestureActive));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("SqueezeEffectRepository", "Failed to send updated showInvocationEffect - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
