package com.android.systemui.keyevent.data.repository;

import android.util.Log;
import android.view.KeyEvent;
import com.android.systemui.statusbar.CommandQueue;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyEventRepositoryImpl$isPowerButtonDown$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleSystemKey(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 26) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(keyEvent.isDown()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("KeyEventRepositoryImpl", "Failed to send updated isPowerButtonDown - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
