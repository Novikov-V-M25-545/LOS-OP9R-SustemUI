package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Integer.valueOf(i));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("KeyguardRepositoryImpl", "Failed to send strong auth state change - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
