package com.android.systemui.wallpapers;

import android.graphics.Bitmap;
import android.util.ArraySet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageWallpaperColorExtractor f$0;

    public /* synthetic */ ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        switch (i) {
            case 0:
                synchronized (imageWallpaperColorExtractor.mLock) {
                    try {
                        if (imageWallpaperColorExtractor.mRecomputeColors) {
                            return;
                        }
                        imageWallpaperColorExtractor.mRecomputeColors = true;
                        imageWallpaperColorExtractor.recomputeColorsInternal();
                        return;
                    } finally {
                    }
                }
            default:
                synchronized (imageWallpaperColorExtractor.mLock) {
                    try {
                        Bitmap bitmap = imageWallpaperColorExtractor.mMiniBitmap;
                        if (bitmap != null) {
                            bitmap.recycle();
                            imageWallpaperColorExtractor.mMiniBitmap = null;
                        }
                        ((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).clear();
                        imageWallpaperColorExtractor.mPendingRegions.clear();
                    } finally {
                    }
                    break;
                }
                return;
        }
    }
}
