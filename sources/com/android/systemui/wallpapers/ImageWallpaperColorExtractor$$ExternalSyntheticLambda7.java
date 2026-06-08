package com.android.systemui.wallpapers;

import android.graphics.Bitmap;
import android.util.ArraySet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        int i = this.f$1;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (imageWallpaperColorExtractor.mPages == i) {
                    return;
                }
                imageWallpaperColorExtractor.mPages = i;
                Bitmap bitmap = imageWallpaperColorExtractor.mMiniBitmap;
                if (bitmap != null && !bitmap.isRecycled()) {
                    imageWallpaperColorExtractor.mPendingRegions.addAll(imageWallpaperColorExtractor.mProcessedRegions);
                    ((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).clear();
                    imageWallpaperColorExtractor.processLocalColorsInternal();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
