package com.android.systemui.util;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.util.Log;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperController {
    public NotificationShadeWindowView rootView;
    public final WallpaperManager wallpaperManager;
    public final WallpaperRepositoryImpl wallpaperRepository;

    public WallpaperController(WallpaperManager wallpaperManager, WallpaperRepositoryImpl wallpaperRepositoryImpl) {
        this.wallpaperManager = wallpaperManager;
        this.wallpaperRepository = wallpaperRepositoryImpl;
    }

    public final void setUnfoldTransitionZoom(float f) {
        WallpaperInfo wallpaperInfo = (WallpaperInfo) this.wallpaperRepository.wallpaperInfo.$$delegate_0.getValue();
        if (wallpaperInfo != null ? wallpaperInfo.shouldUseDefaultUnfoldTransition() : true) {
            float fMax = Math.max(0.0f, f);
            try {
                NotificationShadeWindowView notificationShadeWindowView = this.rootView;
                if (notificationShadeWindowView != null) {
                    if (notificationShadeWindowView.isAttachedToWindow() && notificationShadeWindowView.getWindowToken() != null) {
                        this.wallpaperManager.setWallpaperZoomOut(notificationShadeWindowView.getWindowToken(), fMax);
                        return;
                    }
                    Log.i("WallpaperController", "Won't set zoom. Window not attached " + notificationShadeWindowView);
                }
            } catch (IllegalArgumentException e) {
                NotificationShadeWindowView notificationShadeWindowView2 = this.rootView;
                Log.w("WallpaperController", "Can't set zoom. Window is gone: " + (notificationShadeWindowView2 != null ? notificationShadeWindowView2.getWindowToken() : null), e);
            }
        }
    }
}
