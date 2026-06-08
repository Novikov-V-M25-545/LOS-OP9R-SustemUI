package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.CamColor;
import androidx.core.content.res.CamUtils;
import androidx.core.content.res.ViewingConditions;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseBackgroundDrawable extends Drawable {
    public Path buttonShape;
    public Context context;
    public float cornerRadius;
    public float emphasizedOutlineStrokeWidth;
    public RenderNode innerGlow;
    public int innerGlowAlpha;
    public float insetVertical;
    public int outlineEndColor;
    public Paint outlineGradientPaint;
    public int outlineMiddleColor;
    public int outlineStartColor;
    public float outlineStrokeWidth;
    public float rotationAngle;
    public float rotationStart;

    public static int boostChroma(int i) {
        ThreadLocal threadLocal = ColorUtils.TEMP_ARRAY;
        float[] fArr = {0.0f, 0.0f, fLStarFromInt};
        CamColor.fromColorInViewingConditions(i, ViewingConditions.DEFAULT, null, fArr);
        float fLStarFromInt = CamUtils.lStarFromInt(i);
        return fArr[1] < 5.0f ? i : CamColor.toColor(fArr[0], 70.0f, fLStarFromInt);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        rectF.inset(0.0f, this.insetVertical);
        this.innerGlow.setPosition(0, 0, getBounds().width(), getBounds().height());
        try {
            drawAnimatedOutline(this.innerGlow.beginRecording(getBounds().width(), getBounds().height()), rectF, this.innerGlowAlpha, (this.context.getResources().getConfiguration().uiMode & 48) == 32 ? this.emphasizedOutlineStrokeWidth : this.outlineStrokeWidth);
            this.innerGlow.endRecording();
            Path path = this.buttonShape;
            int iSave = canvas.save();
            canvas.clipPath(path);
            try {
                drawAnimatedOutline(canvas, rectF, 255, this.outlineStrokeWidth);
                if (canvas.isHardwareAccelerated()) {
                    canvas.drawRenderNode(this.innerGlow);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (Throwable th) {
            this.innerGlow.endRecording();
            throw th;
        }
    }

    public final void drawAnimatedOutline(Canvas canvas, RectF rectF, int i, float f) {
        this.buttonShape.reset();
        Path path = this.buttonShape;
        float f2 = this.cornerRadius;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        LinearGradient linearGradient = new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, new int[]{this.outlineStartColor, this.outlineMiddleColor, this.outlineEndColor}, new float[]{0.2f, 0.5f, 0.8f}, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setRotate(this.rotationAngle, rectF.centerX(), rectF.centerY());
        linearGradient.setLocalMatrix(matrix);
        this.outlineGradientPaint.setShader(linearGradient);
        this.outlineGradientPaint.setAlpha(i);
        this.outlineGradientPaint.setStrokeWidth(f);
        canvas.drawPath(this.buttonShape, this.outlineGradientPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.outlineGradientPaint.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.outlineGradientPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
