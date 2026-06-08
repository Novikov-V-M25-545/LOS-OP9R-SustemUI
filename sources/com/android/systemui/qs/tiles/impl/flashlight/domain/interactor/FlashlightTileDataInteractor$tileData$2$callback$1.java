package com.android.systemui.qs.tiles.impl.flashlight.domain.interactor;

import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlashlightTileDataInteractor$tileData$2$callback$1 implements FlashlightController$FlashlightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ FlashlightTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(z ? new FlashlightModel.Available.Binary(this.this$0.flashlightController.isEnabled()) : FlashlightModel.Unavailable.Temporarily.CameraInUse.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new FlashlightModel.Available.Binary(z));
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController$FlashlightListener
    public final void onFlashlightError() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new FlashlightModel.Available.Binary(false));
    }
}
