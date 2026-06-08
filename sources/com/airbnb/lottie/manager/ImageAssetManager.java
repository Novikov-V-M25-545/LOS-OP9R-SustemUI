package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import com.airbnb.lottie.LottieImageAsset;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImageAssetManager {
    public static final Object bitmapHashLock = new Object();
    public Context context;
    public Map imageAssets;
    public String imagesFolder;

    public final void putBitmap(String str, Bitmap bitmap) {
        synchronized (bitmapHashLock) {
            ((LottieImageAsset) this.imageAssets.get(str)).bitmap = bitmap;
        }
    }
}
