package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import com.android.systemui.qs.tiles.impl.saver.domain.model.DataSaverTileModel;
import com.android.systemui.statusbar.policy.DataSaverController$Listener;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverTileDataInteractor$tileData$1$callback$1 implements DataSaverController$Listener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.DataSaverController$Listener
    public final void onDataSaverChanged(boolean z) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        DataSaverTileModel dataSaverTileModel = new DataSaverTileModel();
        dataSaverTileModel.isEnabled = z;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(dataSaverTileModel);
    }
}
