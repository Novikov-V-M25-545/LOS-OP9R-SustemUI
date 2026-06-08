package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardMediaController$setUpListenersAndCallbacks$2 implements StatusBarStateController.StateListener {
    public /* synthetic */ KeyguardMediaController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        this.this$0.refreshMediaPosition("StatusBarState.onDozingChanged");
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.this$0.refreshMediaPosition("StatusBarState.onStateChanged");
    }
}
