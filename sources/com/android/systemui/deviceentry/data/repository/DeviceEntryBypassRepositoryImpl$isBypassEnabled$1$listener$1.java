package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.statusbar.phone.KeyguardBypassController;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
    }
}
