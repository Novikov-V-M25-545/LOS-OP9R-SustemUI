package com.android.systemui.statusbar.notification.interruption;

import android.os.PowerManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekDeviceNotInUseSuppressor extends VisualInterruptionCondition {
    public PowerManager powerManager;
    public StatusBarStateController statusBarStateController;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.powerManager.isScreenOn() || this.statusBarStateController.isDreaming();
    }
}
