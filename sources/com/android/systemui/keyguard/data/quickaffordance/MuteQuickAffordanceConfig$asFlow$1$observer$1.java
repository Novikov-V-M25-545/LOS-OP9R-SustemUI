package com.android.systemui.keyguard.data.quickaffordance;

import androidx.lifecycle.Observer;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuteQuickAffordanceConfig$asFlow$1$observer$1 implements Observer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(obj);
    }
}
