package com.android.systemui.mediarouter.data.repository;

import com.android.systemui.statusbar.policy.CastController$Callback;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouterRepositoryImpl$castDevices$1$callback$1 implements CastController$Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MediaRouterRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.CastController$Callback
    public final void onCastDevicesChanged() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(this.this$0.castController.getCastDevices());
    }
}
