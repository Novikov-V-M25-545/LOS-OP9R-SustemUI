package com.android.wm.shell.windowdecor;

import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecoration2$onDisplaysChangedListener$1 implements DisplayController.OnDisplaysChangedListener {
    public /* synthetic */ DefaultWindowDecoration this$0;

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        DefaultWindowDecoration defaultWindowDecoration = this.this$0;
        if (defaultWindowDecoration.taskInfo.displayId != i) {
            return;
        }
        ((WindowDecoration2) defaultWindowDecoration).displayController.removeDisplayWindowListener(this);
        defaultWindowDecoration.relayout(defaultWindowDecoration.taskInfo, defaultWindowDecoration.hasGlobalFocus, defaultWindowDecoration.exclusionRegion);
    }
}
