package com.android.systemui.statusbar.lockscreen;

import android.content.Context;
import com.android.systemui.settings.UserTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        lockscreenSmartspaceController.execution.assertIsMainThread();
        lockscreenSmartspaceController.reloadSmartspace();
    }
}
