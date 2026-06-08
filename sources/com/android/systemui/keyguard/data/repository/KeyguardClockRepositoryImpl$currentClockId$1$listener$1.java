package com.android.systemui.keyguard.data.repository;

import com.android.systemui.shared.clocks.ClockRegistry;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockRepositoryImpl$currentClockId$1$listener$1 implements ClockRegistry.ClockChangeListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ KeyguardClockRepositoryImpl this$0;

    @Override // com.android.systemui.shared.clocks.ClockRegistry.ClockChangeListener
    public final void onCurrentClockChanged() {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(this.this$0.clockRegistry.getCurrentClockId());
    }
}
