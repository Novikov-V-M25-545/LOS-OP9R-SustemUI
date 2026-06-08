package com.android.systemui.theme;

import android.app.WallpaperColors;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ThemeOverlayController f$0;
    public /* synthetic */ WallpaperColors f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ThemeOverlayController themeOverlayController = this.f$0;
        themeOverlayController.mCurrentColors.put(((UserTrackerImpl) themeOverlayController.mUserTracker).getUserId(), this.f$1);
        themeOverlayController.reevaluateSystemTheme(false);
    }
}
