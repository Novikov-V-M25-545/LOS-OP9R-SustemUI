package com.android.systemui.statusbar.lockscreen;

import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$bypassStateChangedListener$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        boolean bypassEnabled = lockscreenSmartspaceController.bypassController.getBypassEnabled();
        Iterator it = lockscreenSmartspaceController.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setKeyguardBypassEnabled(bypassEnabled);
        }
    }
}
