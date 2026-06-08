package com.android.systemui.theme;

import android.app.WallpaperColors;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ThemeOverlayController f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ThemeOverlayController themeOverlayController = this.f$0;
                int i = this.f$1;
                WallpaperColors wallpaperColors = (WallpaperColors) themeOverlayController.mDeferredWallpaperColors.get(i);
                if (wallpaperColors != null) {
                    int i2 = themeOverlayController.mDeferredWallpaperColorsFlags.get(i);
                    themeOverlayController.mDeferredWallpaperColors.put(i, null);
                    themeOverlayController.mDeferredWallpaperColorsFlags.put(i, 0);
                    themeOverlayController.handleWallpaperColors(wallpaperColors, i2, i);
                }
                break;
            default:
                ThemeOverlayController themeOverlayController2 = this.f$0;
                int i3 = this.f$1;
                themeOverlayController2.getClass();
                Log.d("ThemeOverlayController", "ThemeHomeDelay: ThemeOverlayController ready with user " + i3);
                themeOverlayController2.mActivityManager.setThemeOverlayReady(i3);
                break;
        }
    }
}
