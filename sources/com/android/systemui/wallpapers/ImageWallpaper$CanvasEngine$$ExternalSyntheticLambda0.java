package com.android.systemui.wallpapers;

import com.android.systemui.wallpapers.ImageWallpaper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageWallpaper.CanvasEngine f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ImageWallpaper.CanvasEngine canvasEngine = this.f$0;
        switch (i) {
            case 0:
                synchronized (canvasEngine.mLock) {
                    canvasEngine.unloadBitmapIfNotUsedInternal();
                    break;
                }
                return;
            default:
                synchronized (canvasEngine.mLock) {
                    try {
                        if (canvasEngine.mDrawn) {
                            return;
                        }
                        canvasEngine.drawFrameInternal();
                        return;
                    } finally {
                    }
                }
        }
    }
}
