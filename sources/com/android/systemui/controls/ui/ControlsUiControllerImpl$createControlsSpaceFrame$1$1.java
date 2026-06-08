package com.android.systemui.controls.ui;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createControlsSpaceFrame$1$1 implements View.OnClickListener {
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Runnable runnable = this.this$0.onDismiss;
        if (runnable == null) {
            runnable = null;
        }
        runnable.run();
    }
}
