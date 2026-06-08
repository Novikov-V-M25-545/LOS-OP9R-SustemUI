package com.android.systemui.keyboard.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyboardBacklightState;
import android.util.Log;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardRepositoryImpl$backlightStateListener$1$listener$1 implements InputManager.KeyboardBacklightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyboardRepositoryImpl this$0;

    public final void onKeyboardBacklightChanged(int i, KeyboardBacklightState keyboardBacklightState, boolean z) {
        if (z) {
            KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            keyboardRepositoryImpl.getClass();
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(keyboardBacklightState);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("KeyboardRepositoryImpl", "Failed to send updated state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
