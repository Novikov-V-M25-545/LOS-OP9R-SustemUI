package com.android.wm.shell.desktopmode;

import com.android.wm.shell.common.TaskStackListenerCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopActivityOrientationChangeHandler$onInit$1 implements TaskStackListenerCallback {
    public /* synthetic */ DesktopActivityOrientationChangeHandler this$0;

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onActivityRequestedOrientationChanged(int i, int i2) {
        this.this$0.handleActivityOrientationChange(i, i2);
    }
}
