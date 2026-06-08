package com.android.systemui.unfold.data.repository;

import android.os.PowerManager;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 implements PowerManager.ScreenTimeoutPolicyListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onScreenTimeoutPolicyChanged(int i) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(i == 0));
    }
}
