package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
        boolean z = smartspaceDedupingCoordinator.isOnLockscreen;
        boolean z2 = i == 1;
        smartspaceDedupingCoordinator.isOnLockscreen = z2;
        if (z2 != z) {
            smartspaceDedupingCoordinator.filter.invalidateList("recordStatusBarState: ".concat(StatusBarState.toString(i)));
        }
    }
}
