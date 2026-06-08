package com.android.systemui.wallpapers;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        float f = this.f$1;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (imageWallpaperColorExtractor.mWallpaperDimAmount == f) {
                    return;
                }
                imageWallpaperColorExtractor.mWallpaperDimAmount = f;
                imageWallpaperColorExtractor.mRecomputeColors = true;
                imageWallpaperColorExtractor.recomputeColorsInternal();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
