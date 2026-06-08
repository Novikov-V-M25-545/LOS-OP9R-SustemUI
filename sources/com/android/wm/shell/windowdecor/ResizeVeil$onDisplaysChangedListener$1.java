package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeVeil$onDisplaysChangedListener$1 implements DisplayController.OnDisplaysChangedListener {
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    public /* synthetic */ ResizeVeil this$0;

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        ResizeVeil resizeVeil = this.this$0;
        if (this.$taskInfo.displayId != i) {
            return;
        }
        resizeVeil.displayController.removeDisplayWindowListener(this);
        resizeVeil.setupResizeVeil(this.$taskInfo);
    }
}
