package com.android.systemui.common.ui.view;

import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchHandlingView$interactionHandler$2$1$1 implements DisposableHandle {
    public /* synthetic */ Object $dispatchToken;
    public /* synthetic */ TouchHandlingView this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.this$0.getHandler().removeCallbacksAndMessages(this.$dispatchToken);
    }
}
