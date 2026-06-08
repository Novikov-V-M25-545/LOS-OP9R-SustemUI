package com.android.systemui.statusbar.window.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ StatusBarWindowStatePerDisplayRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        if (i == this.this$0.thisDisplayId && i2 == 1) {
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(i3 != 0 ? i3 != 1 ? i3 != 2 ? StatusBarWindowState.Hidden : StatusBarWindowState.Hidden : StatusBarWindowState.Hiding : StatusBarWindowState.Showing);
        }
    }
}
