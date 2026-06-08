package com.android.systemui.screenshot.scroll;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageLoader$Result {
    public Bitmap mBitmap;
    public File mFilename;

    public final String toString() {
        return "Result{uri=null, fileName=" + this.mFilename + ", bitmap=" + this.mBitmap + '}';
    }
}
