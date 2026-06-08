package com.android.systemui.statusbar.events;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onExpandedChanged(boolean z) {
        PrivacyDotViewControllerImpl.access$updateStatusBarState(this.this$0);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        PrivacyDotViewControllerImpl.access$updateStatusBarState(this.this$0);
    }
}
