package com.android.wm.shell.desktopmode;

import android.app.WallpaperColors;
import android.app.WallpaperManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWallpaperActivity$wallpaperColorsListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ DesktopWallpaperActivity this$0;

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
    }

    public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        DesktopWallpaperActivity desktopWallpaperActivity = this.this$0;
        if (i2 == desktopWallpaperActivity.currentUser) {
            desktopWallpaperActivity.updateStatusBarIconColors(wallpaperColors);
        }
    }
}
