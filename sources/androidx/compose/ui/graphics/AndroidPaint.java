package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidPaint {
    public int _blendMode = 3;
    public BlendModeColorFilter internalColorFilter;
    public final Paint internalPaint;
    public Shader internalShader;
    public AndroidPathEffect pathEffect;

    public AndroidPaint(Paint paint) {
        this.internalPaint = paint;
    }

    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw, reason: not valid java name */
    public final int m417getStrokeCapKaPHkGw() {
        Paint.Cap strokeCap = this.internalPaint.getStrokeCap();
        int i = strokeCap == null ? -1 : AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$1[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8, reason: not valid java name */
    public final int m418getStrokeJoinLxFBmk8() {
        Paint.Join strokeJoin = this.internalPaint.getStrokeJoin();
        int i = strokeJoin == null ? -1 : AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$2[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void setAlpha(float f) {
        this.internalPaint.setAlpha((int) Math.rint(f * 255.0f));
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m419setBlendModes9anfk8(int i) {
        if (this._blendMode == i) {
            return;
        }
        this._blendMode = i;
        this.internalPaint.setBlendMode(AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(i));
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m420setColor8_81llA(long j) {
        this.internalPaint.setColor(ColorKt.m445toArgb8_81llA(j));
    }

    public final void setColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.internalColorFilter = blendModeColorFilter;
        this.internalPaint.setColorFilter(blendModeColorFilter != null ? blendModeColorFilter.nativeColorFilter : null);
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo, reason: not valid java name */
    public final void m421setFilterQualityvDHp3xo(int i) {
        this.internalPaint.setFilterBitmap(!(i == 0));
    }

    public final void setPathEffect(AndroidPathEffect androidPathEffect) {
        this.internalPaint.setPathEffect(androidPathEffect != null ? androidPathEffect.nativePathEffect : null);
        this.pathEffect = androidPathEffect;
    }

    public final void setShader(Shader shader) {
        this.internalShader = shader;
        this.internalPaint.setShader(shader);
    }

    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE, reason: not valid java name */
    public final void m422setStrokeCapBeK7IIE(int i) {
        this.internalPaint.setStrokeCap(i == 2 ? Paint.Cap.SQUARE : i == 1 ? Paint.Cap.ROUND : i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ, reason: not valid java name */
    public final void m423setStrokeJoinWw9F2mQ(int i) {
        this.internalPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 2 ? Paint.Join.BEVEL : i == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public final void setStrokeWidth(float f) {
        this.internalPaint.setStrokeWidth(f);
    }

    /* JADX INFO: renamed from: setStyle-k9PVt8s, reason: not valid java name */
    public final void m424setStylek9PVt8s(int i) {
        this.internalPaint.setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
