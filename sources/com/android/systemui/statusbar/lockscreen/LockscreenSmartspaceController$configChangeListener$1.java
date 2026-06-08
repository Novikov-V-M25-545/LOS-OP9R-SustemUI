package com.android.systemui.statusbar.lockscreen;

import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$configChangeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        lockscreenSmartspaceController.execution.assertIsMainThread();
        LockscreenSmartspaceController.access$updateTextColorFromWallpaper(lockscreenSmartspaceController);
    }
}
