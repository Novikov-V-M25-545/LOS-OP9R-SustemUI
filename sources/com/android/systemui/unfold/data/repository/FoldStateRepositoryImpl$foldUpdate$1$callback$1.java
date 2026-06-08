package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldStateRepositoryImpl$foldUpdate$1$callback$1 implements FoldStateProvider.FoldUpdatesListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        FoldStateRepository$FoldUpdate foldStateRepository$FoldUpdate;
        ProducerScope producerScope = this.$$this$callbackFlow;
        FoldStateRepository$FoldUpdate.Companion.getClass();
        if (i == 0) {
            foldStateRepository$FoldUpdate = FoldStateRepository$FoldUpdate.START_OPENING;
        } else if (i == 1) {
            foldStateRepository$FoldUpdate = FoldStateRepository$FoldUpdate.START_CLOSING;
        } else if (i == 2) {
            foldStateRepository$FoldUpdate = FoldStateRepository$FoldUpdate.FINISH_HALF_OPEN;
        } else if (i == 3) {
            foldStateRepository$FoldUpdate = FoldStateRepository$FoldUpdate.FINISH_FULL_OPEN;
        } else {
            if (i != 4) {
                throw new IllegalStateException(("Fold update with id " + i + " is not supported").toString());
            }
            foldStateRepository$FoldUpdate = FoldStateRepository$FoldUpdate.FINISH_CLOSED;
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(foldStateRepository$FoldUpdate);
    }
}
