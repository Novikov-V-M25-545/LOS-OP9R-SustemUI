package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor;

import com.android.systemui.statusbar.policy.LocationController;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UiModeNightTileDataInteractor$tileData$1$locationCallback$1 implements LocationController.LocationChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ UiModeNightTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
    public final void onLocationSettingsChanged(boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(UiModeNightTileDataInteractor.access$createModel(this.this$0));
    }
}
