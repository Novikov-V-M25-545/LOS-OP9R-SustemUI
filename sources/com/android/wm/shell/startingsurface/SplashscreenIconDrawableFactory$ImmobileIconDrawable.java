package com.android.wm.shell.startingsurface;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Trace;
import java.io.Closeable;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplashscreenIconDrawableFactory$ImmobileIconDrawable extends Drawable implements Closeable {
    public Bitmap mIconBitmap;
    public final Matrix mMatrix;
    public final Paint mPaint = new Paint(7);

    public SplashscreenIconDrawableFactory$ImmobileIconDrawable(Drawable drawable, int i, int i2, boolean z, Handler handler) {
        Matrix matrix = new Matrix();
        this.mMatrix = matrix;
        if (z) {
            SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 = new SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0(0);
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$0 = this;
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$1 = drawable;
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            handler.post(splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0);
            return;
        }
        float f = i2 / i;
        matrix.setScale(f, f);
        SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02 = new SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0(1);
        splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$0 = this;
        splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$1 = drawable;
        splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$2 = i;
        VarHandle.storeStoreFence();
        handler.post(splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.mPaint) {
            try {
                Bitmap bitmap = this.mIconBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.mIconBitmap = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        synchronized (this.mPaint) {
            try {
                Bitmap bitmap = this.mIconBitmap;
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, this.mMatrix, this.mPaint);
                } else {
                    invalidateSelf();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 1;
    }

    public final void preDrawIcon(int i, Drawable drawable) {
        synchronized (this.mPaint) {
            Trace.traceBegin(32L, "preDrawIcon");
            this.mIconBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.mIconBitmap);
            drawable.setBounds(0, 0, i, i);
            drawable.draw(canvas);
            Trace.traceEnd(32L);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
