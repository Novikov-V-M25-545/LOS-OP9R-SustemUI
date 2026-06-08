package com.android.wm.shell.pip2.phone;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipDismissTargetHandler$$ExternalSyntheticLambda0 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ PipDismissTargetHandler f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        PipDismissTargetHandler pipDismissTargetHandler = this.f$0;
        if (!windowInsets.equals(pipDismissTargetHandler.mWindowInsets)) {
            pipDismissTargetHandler.mWindowInsets = windowInsets;
            pipDismissTargetHandler.updateMagneticTargetSize();
        }
        return windowInsets;
    }
}
