package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisableFlagsRepositoryImpl$disableFlags$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ RemoteInputQuickSettingsDisabler $remoteInputQuickSettingsDisabler;
    public /* synthetic */ DisableFlagsRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (i != this.this$0.thisDisplayId) {
            return;
        }
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new DisableFlagsModel(i2, this.$remoteInputQuickSettingsDisabler.adjustDisableFlags(i3), z));
    }
}
