package com.android.systemui.accessibility;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationController$$ExternalSyntheticLambda6 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ WindowMagnificationController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowMagnificationController windowMagnificationController = this.f$0;
        if (!windowMagnificationController.mHandler.hasCallbacks(windowMagnificationController.mWindowInsetChangeRunnable)) {
            windowMagnificationController.mHandler.post(windowMagnificationController.mWindowInsetChangeRunnable);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
