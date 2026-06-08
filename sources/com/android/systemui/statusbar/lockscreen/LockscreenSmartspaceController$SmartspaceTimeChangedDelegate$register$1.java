package com.android.systemui.statusbar.lockscreen;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ Runnable $callback;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        this.$callback.run();
    }
}
