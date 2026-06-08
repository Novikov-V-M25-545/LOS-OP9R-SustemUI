package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 implements IndividualSensorPrivacyController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SensorPrivacyToggleTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        if (i == this.this$0.sensorId) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            SensorPrivacyToggleTileModel sensorPrivacyToggleTileModel = new SensorPrivacyToggleTileModel();
            sensorPrivacyToggleTileModel.isBlocked = z;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(sensorPrivacyToggleTileModel);
        }
    }
}
