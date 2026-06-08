package com.android.systemui.accessibility;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda4 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ WindowMagnificationSettings f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = windowMagnificationSettings.mWindowInsetChangeRunnable;
        if (windowMagnificationSettings.mSettingView.isAttachedToWindow() && !windowMagnificationSettings.mSettingView.getHandler().hasCallbacks(windowMagnificationSettings$$ExternalSyntheticLambda5)) {
            windowMagnificationSettings.mSettingView.getHandler().post(windowMagnificationSettings$$ExternalSyntheticLambda5);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
