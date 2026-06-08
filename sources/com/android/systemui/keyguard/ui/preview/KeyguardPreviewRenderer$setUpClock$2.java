package com.android.systemui.keyguard.ui.preview;

import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewRenderer$setUpClock$2 implements DisposableHandle {
    public /* synthetic */ KeyguardPreviewRenderer$setUpClock$receiver$1 $receiver;
    public /* synthetic */ KeyguardPreviewRenderer this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.this$0.broadcastDispatcher.unregisterReceiver(this.$receiver);
    }
}
