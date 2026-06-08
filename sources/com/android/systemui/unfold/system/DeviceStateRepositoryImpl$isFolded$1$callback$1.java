package com.android.systemui.unfold.system;

import com.android.systemui.unfold.updates.FoldProvider;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceStateRepositoryImpl$isFolded$1$callback$1 implements FoldProvider.FoldCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
    public final void onFoldUpdated(boolean z) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
    }
}
