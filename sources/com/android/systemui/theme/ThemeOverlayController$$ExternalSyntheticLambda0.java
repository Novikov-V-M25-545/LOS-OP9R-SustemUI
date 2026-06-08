package com.android.systemui.theme;

import android.app.UiModeManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda0 implements UiModeManager.ContrastChangeListener {
    public /* synthetic */ ThemeOverlayController f$0;

    @Override // android.app.UiModeManager.ContrastChangeListener
    public final void onContrastChanged(float f) {
        ThemeOverlayController themeOverlayController = this.f$0;
        themeOverlayController.mContrast = f;
        themeOverlayController.reevaluateSystemTheme(true);
    }
}
