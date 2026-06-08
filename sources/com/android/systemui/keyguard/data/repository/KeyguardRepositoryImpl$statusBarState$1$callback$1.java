package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRepositoryImpl$statusBarState$1$callback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        this.this$0.getClass();
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(KeyguardRepositoryImpl.statusBarStateIntToObject(i));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("KeyguardRepositoryImpl", "Failed to send state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
