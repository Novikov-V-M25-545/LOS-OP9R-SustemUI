package com.android.systemui.statusbar.ui.viewmodel;

import com.android.systemui.statusbar.policy.BatteryController;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardStatusBarViewModel$isBatteryCharging$1$callback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z2));
    }
}
