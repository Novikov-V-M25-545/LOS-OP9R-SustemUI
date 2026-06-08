package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldStateRepositoryImpl$hingeAngle$1$callback$1 implements FoldStateProvider.FoldUpdatesListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onHingeAngleUpdate(float f) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Float.valueOf(f));
    }
}
