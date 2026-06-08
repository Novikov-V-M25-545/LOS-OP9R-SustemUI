package com.android.systemui.wallpapers;

import android.graphics.Bitmap;
import android.os.Trace;
import android.util.ArraySet;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
                List list = (List) this.f$1;
                synchronized (imageWallpaperColorExtractor.mLock) {
                    try {
                        boolean zIsActive = imageWallpaperColorExtractor.isActive();
                        imageWallpaperColorExtractor.mPendingRegions.addAll(list);
                        if (!zIsActive && imageWallpaperColorExtractor.isActive()) {
                            imageWallpaperColorExtractor.mColorExtractorCallback.this$1.setOffsetNotificationsEnabled(true);
                        }
                        imageWallpaperColorExtractor.processLocalColorsInternal();
                    } finally {
                    }
                    break;
                }
                return;
            case 1:
                ImageWallpaperColorExtractor imageWallpaperColorExtractor2 = this.f$0;
                List list2 = (List) this.f$1;
                synchronized (imageWallpaperColorExtractor2.mLock) {
                    try {
                        boolean zIsActive2 = imageWallpaperColorExtractor2.isActive();
                        imageWallpaperColorExtractor2.mPendingRegions.removeAll(list2);
                        Set set = imageWallpaperColorExtractor2.mProcessedRegions;
                        Objects.requireNonNull(set);
                        ImageWallpaperColorExtractor$$ExternalSyntheticLambda8 imageWallpaperColorExtractor$$ExternalSyntheticLambda8 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda8();
                        imageWallpaperColorExtractor$$ExternalSyntheticLambda8.f$0 = set;
                        VarHandle.storeStoreFence();
                        list2.forEach(imageWallpaperColorExtractor$$ExternalSyntheticLambda8);
                        if (zIsActive2 && !imageWallpaperColorExtractor2.isActive()) {
                            imageWallpaperColorExtractor2.mColorExtractorCallback.this$1.setOffsetNotificationsEnabled(false);
                        }
                    } finally {
                    }
                    break;
                }
                return;
            default:
                ImageWallpaperColorExtractor imageWallpaperColorExtractor3 = this.f$0;
                Bitmap bitmap = (Bitmap) this.f$1;
                synchronized (imageWallpaperColorExtractor3.mLock) {
                    try {
                        if (bitmap.isRecycled()) {
                            Log.i("ImageWallpaperColorExtractor", "Wallpaper has changed; deferring color extraction");
                            return;
                        }
                        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                            imageWallpaperColorExtractor3.mBitmapWidth = bitmap.getWidth();
                            imageWallpaperColorExtractor3.mBitmapHeight = bitmap.getHeight();
                            Trace.beginSection("ImageWallpaperColorExtractor#createMiniBitmap");
                            double dMin = Math.min(1.0d, Math.sqrt(12544.0d / ((double) (bitmap.getHeight() * bitmap.getWidth()))));
                            Bitmap bitmapCreateMiniBitmap = imageWallpaperColorExtractor3.createMiniBitmap(bitmap, Math.max(1, (int) (((double) bitmap.getWidth()) * dMin)), Math.max(1, (int) (dMin * ((double) bitmap.getHeight()))));
                            Trace.endSection();
                            imageWallpaperColorExtractor3.mMiniBitmap = bitmapCreateMiniBitmap;
                            imageWallpaperColorExtractor3.mColorExtractorCallback.this$1.onMiniBitmapUpdated();
                            if (imageWallpaperColorExtractor3.mRecomputeColors) {
                                imageWallpaperColorExtractor3.recomputeColorsInternal();
                            }
                            imageWallpaperColorExtractor3.mPendingRegions.addAll(imageWallpaperColorExtractor3.mProcessedRegions);
                            ((ArraySet) imageWallpaperColorExtractor3.mProcessedRegions).clear();
                            imageWallpaperColorExtractor3.processLocalColorsInternal();
                            return;
                        }
                        Log.e("ImageWallpaperColorExtractor", "Attempt to extract colors from an invalid bitmap");
                        return;
                    } finally {
                    }
                }
        }
    }
}
