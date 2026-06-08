package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewConfigCoordinator$mKeyguardUpdateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ViewConfigCoordinator this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        ViewConfigCoordinator viewConfigCoordinator = this.this$0;
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        if (ViewConfigCoordinator.DEBUG) {
            Log.d("ViewConfigCoordinator", "ViewConfigCoordinator.onUserSwitchComplete(userId=" + i + ")");
        }
        viewConfigCoordinator.mIsSwitchingUser = false;
        ViewConfigCoordinator.access$applyChangesOnUserSwitched(viewConfigCoordinator);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        ViewConfigCoordinator viewConfigCoordinator = this.this$0;
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        colorUpdateLogger.getClass();
        if (ViewConfigCoordinator.DEBUG) {
            Log.d("ViewConfigCoordinator", "ViewConfigCoordinator.onUserSwitching(userId=" + i + ")");
        }
        viewConfigCoordinator.mIsSwitchingUser = true;
    }
}
