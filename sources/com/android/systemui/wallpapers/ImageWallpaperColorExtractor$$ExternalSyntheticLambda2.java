package com.android.systemui.wallpapers;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (i == imageWallpaperColorExtractor.mDisplayWidth && i2 == imageWallpaperColorExtractor.mDisplayHeight) {
                    return;
                }
                imageWallpaperColorExtractor.mDisplayWidth = i;
                imageWallpaperColorExtractor.mDisplayHeight = i2;
                imageWallpaperColorExtractor.processLocalColorsInternal();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
