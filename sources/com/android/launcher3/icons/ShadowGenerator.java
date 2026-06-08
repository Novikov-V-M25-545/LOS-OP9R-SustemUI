package com.android.launcher3.icons;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShadowGenerator {
    public final BlurMaskFilter mDefaultBlurMaskFilter;
    public final int mIconSize;
    public final Paint mBlurPaint = new Paint(3);
    public final Paint mDrawPaint = new Paint(3);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public int ambientShadowAlpha;
        public RectF bounds;
        public int keyShadowAlpha;
        public float keyShadowDistance;
        public float radius;
        public float shadowBlur;
    }

    public ShadowGenerator(int i) {
        this.mIconSize = i;
        this.mDefaultBlurMaskFilter = new BlurMaskFilter(i * 0.035f, BlurMaskFilter.Blur.NORMAL);
    }

    public final void addPathShadow(Path path, Canvas canvas) {
        this.mDrawPaint.setMaskFilter(this.mDefaultBlurMaskFilter);
        this.mDrawPaint.setAlpha(25);
        canvas.drawPath(path, this.mDrawPaint);
        int iSave = canvas.save();
        this.mDrawPaint.setAlpha(7);
        canvas.translate(0.0f, this.mIconSize * 0.020833334f);
        canvas.drawPath(path, this.mDrawPaint);
        canvas.restoreToCount(iSave);
        this.mDrawPaint.setMaskFilter(null);
    }
}
