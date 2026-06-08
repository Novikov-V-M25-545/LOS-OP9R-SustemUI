package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScope implements DrawScope {
    public final CanvasDrawScope$drawContext$1 drawContext;
    public final DrawParams drawParams;
    public AndroidPaint fillPaint;
    public AndroidPaint strokePaint;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DrawParams {
        public Canvas canvas;
        public Density density;
        public LayoutDirection layoutDirection;
        public long size;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) obj;
            return Intrinsics.areEqual(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && Intrinsics.areEqual(this.canvas, drawParams.canvas) && Size.m399equalsimpl0(this.size, drawParams.size);
        }

        public final int hashCode() {
            return Long.hashCode(this.size) + ((this.canvas.hashCode() + ((this.layoutDirection.hashCode() + (this.density.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) Size.m404toStringimpl(this.size)) + ')';
        }
    }

    public CanvasDrawScope() {
        DensityImpl densityImpl = DrawContextKt.DefaultDensity;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        DrawParams drawParams = new DrawParams();
        drawParams.density = densityImpl;
        drawParams.layoutDirection = layoutDirection;
        drawParams.canvas = EmptyCanvas.INSTANCE;
        drawParams.size = 0L;
        this.drawParams = drawParams;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = new CanvasDrawScope$drawContext$1();
        canvasDrawScope$drawContext$1.this$0 = this;
        CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = new CanvasDrawScopeKt$asDrawTransform$1();
        canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform = canvasDrawScope$drawContext$1;
        VarHandle.storeStoreFence();
        canvasDrawScope$drawContext$1.transform = canvasDrawScopeKt$asDrawTransform$1;
        VarHandle.storeStoreFence();
        this.drawContext = canvasDrawScope$drawContext$1;
    }

    /* JADX INFO: renamed from: configurePaint-2qPWKa0$default, reason: not valid java name */
    public static AndroidPaint m471configurePaint2qPWKa0$default(CanvasDrawScope canvasDrawScope, long j, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        AndroidPaint androidPaintSelectPaint = canvasDrawScope.selectPaint(drawStyle);
        if (f != 1.0f) {
            j = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), Color.m437getAlphaimpl(j) * f, Color.m439getColorSpaceimpl(j));
        }
        long jColor = ColorKt.Color(androidPaintSelectPaint.internalPaint.getColor());
        int i2 = Color.$r8$clinit;
        if (!ULong.m2651equalsimpl0(jColor, j)) {
            androidPaintSelectPaint.m420setColor8_81llA(j);
        }
        if (androidPaintSelectPaint.internalShader != null) {
            androidPaintSelectPaint.setShader(null);
        }
        if (!Intrinsics.areEqual(androidPaintSelectPaint.internalColorFilter, blendModeColorFilter)) {
            androidPaintSelectPaint.setColorFilter(blendModeColorFilter);
        }
        if (androidPaintSelectPaint._blendMode != i) {
            androidPaintSelectPaint.m419setBlendModes9anfk8(i);
        }
        if (androidPaintSelectPaint.internalPaint.isFilterBitmap()) {
            return androidPaintSelectPaint;
        }
        androidPaintSelectPaint.m421setFilterQualityvDHp3xo(1);
        return androidPaintSelectPaint;
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE, reason: not valid java name */
    public final AndroidPaint m472configurePaintswdJneE(Brush brush, DrawStyle drawStyle, float f, BlendModeColorFilter blendModeColorFilter, int i, int i2) {
        AndroidPaint androidPaintSelectPaint = selectPaint(drawStyle);
        if (brush != null) {
            brush.mo430applyToPq9zytI(f, mo504getSizeNHjbRc(), androidPaintSelectPaint);
        } else {
            if (androidPaintSelectPaint.internalShader != null) {
                androidPaintSelectPaint.setShader(null);
            }
            long jColor = ColorKt.Color(androidPaintSelectPaint.internalPaint.getColor());
            long j = Color.Black;
            if (!ULong.m2651equalsimpl0(jColor, j)) {
                androidPaintSelectPaint.m420setColor8_81llA(j);
            }
            if (androidPaintSelectPaint.internalPaint.getAlpha() / 255.0f != f) {
                androidPaintSelectPaint.setAlpha(f);
            }
        }
        if (!Intrinsics.areEqual(androidPaintSelectPaint.internalColorFilter, blendModeColorFilter)) {
            androidPaintSelectPaint.setColorFilter(blendModeColorFilter);
        }
        if (androidPaintSelectPaint._blendMode != i) {
            androidPaintSelectPaint.m419setBlendModes9anfk8(i);
        }
        if (androidPaintSelectPaint.internalPaint.isFilterBitmap() == i2) {
            return androidPaintSelectPaint;
        }
        androidPaintSelectPaint.m421setFilterQualityvDHp3xo(i2);
        return androidPaintSelectPaint;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public final void mo473drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, Stroke stroke) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.drawParams.canvas.drawArc(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, m471configurePaint2qPWKa0$default(this, j, stroke, 1.0f, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-V9BoPsw, reason: not valid java name */
    public final void mo474drawCircleV9BoPsw(Brush brush, float f, long j, float f2, int i) {
        this.drawParams.canvas.mo410drawCircle9KIMszo(f, j, m472configurePaintswdJneE(brush, Fill.INSTANCE, f2, null, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public final void mo475drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, int i) {
        this.drawParams.canvas.mo410drawCircle9KIMszo(f, j2, m471configurePaint2qPWKa0$default(this, j, drawStyle, f2, null, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public final void mo476drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        this.drawParams.canvas.mo412drawImageRectHPBpro0(androidImageBitmap, j, j2, j3, m472configurePaintswdJneE(null, Fill.INSTANCE, f, blendModeColorFilter, 3, i));
    }

    /* JADX INFO: renamed from: drawImage-gbVJVH8, reason: not valid java name */
    public final void m477drawImagegbVJVH8(AndroidImageBitmap androidImageBitmap, BlendModeColorFilter blendModeColorFilter) {
        this.drawParams.canvas.mo411drawImaged4ec7I(androidImageBitmap, m472configurePaintswdJneE(null, Fill.INSTANCE, 1.0f, blendModeColorFilter, 3, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public final void mo478drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, float f2) {
        Canvas canvas = this.drawParams.canvas;
        AndroidPaint androidPaintPaint = this.strokePaint;
        if (androidPaintPaint == null) {
            androidPaintPaint = AndroidPaint_androidKt.Paint();
            androidPaintPaint.m424setStylek9PVt8s(1);
            this.strokePaint = androidPaintPaint;
        }
        if (f2 != 1.0f) {
            j = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), Color.m437getAlphaimpl(j) * f2, Color.m439getColorSpaceimpl(j));
        }
        long jColor = ColorKt.Color(androidPaintPaint.internalPaint.getColor());
        int i2 = Color.$r8$clinit;
        if (!ULong.m2651equalsimpl0(jColor, j)) {
            androidPaintPaint.m420setColor8_81llA(j);
        }
        if (androidPaintPaint.internalShader != null) {
            androidPaintPaint.setShader(null);
        }
        if (!Intrinsics.areEqual(androidPaintPaint.internalColorFilter, (Object) null)) {
            androidPaintPaint.setColorFilter(null);
        }
        if (androidPaintPaint._blendMode != 3) {
            androidPaintPaint.m419setBlendModes9anfk8(3);
        }
        if (androidPaintPaint.internalPaint.getStrokeWidth() != f) {
            androidPaintPaint.setStrokeWidth(f);
        }
        if (androidPaintPaint.internalPaint.getStrokeMiter() != 4.0f) {
            androidPaintPaint.internalPaint.setStrokeMiter(4.0f);
        }
        if (androidPaintPaint.m417getStrokeCapKaPHkGw() != i) {
            androidPaintPaint.m422setStrokeCapBeK7IIE(i);
        }
        if (androidPaintPaint.m418getStrokeJoinLxFBmk8() != 0) {
            androidPaintPaint.m423setStrokeJoinWw9F2mQ(0);
        }
        if (!Intrinsics.areEqual(androidPaintPaint.pathEffect, (Object) null)) {
            androidPaintPaint.setPathEffect(null);
        }
        if (!androidPaintPaint.internalPaint.isFilterBitmap()) {
            androidPaintPaint.m421setFilterQualityvDHp3xo(1);
        }
        canvas.mo413drawLineWko1d7g(j2, j3, androidPaintPaint);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public final void mo479drawPathGBMwjPU(AndroidPath androidPath, Brush brush, float f, DrawStyle drawStyle, int i) {
        this.drawParams.canvas.drawPath(androidPath, m472configurePaintswdJneE(brush, drawStyle, f, null, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-LG529CI, reason: not valid java name */
    public final void mo480drawPathLG529CI(AndroidPath androidPath, long j, float f, DrawStyle drawStyle, int i) {
        this.drawParams.canvas.drawPath(androidPath, m471configurePaint2qPWKa0$default(this, j, drawStyle, f, null, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-AsUm42w, reason: not valid java name */
    public final void mo481drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.drawParams.canvas.drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), m472configurePaintswdJneE(brush, drawStyle, f, null, i, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public final void mo482drawRectnJ9OG0(long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.drawParams.canvas.drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), m471configurePaint2qPWKa0$default(this, j, Fill.INSTANCE, f, blendModeColorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public final void mo483drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.drawParams.canvas.drawRoundRect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), m472configurePaintswdJneE(brush, drawStyle, f, null, 3, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public final void mo484drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.drawParams.canvas.drawRoundRect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), m471configurePaint2qPWKa0$default(this, j, drawStyle, f, null, 3));
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.drawParams.density.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final CanvasDrawScope$drawContext$1 getDrawContext() {
        return this.drawContext;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.drawParams.density.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.drawParams.layoutDirection;
    }

    public final AndroidPaint selectPaint(DrawStyle drawStyle) {
        if (Intrinsics.areEqual(drawStyle, Fill.INSTANCE)) {
            AndroidPaint androidPaint = this.fillPaint;
            if (androidPaint != null) {
                return androidPaint;
            }
            AndroidPaint androidPaintPaint = AndroidPaint_androidKt.Paint();
            androidPaintPaint.m424setStylek9PVt8s(0);
            this.fillPaint = androidPaintPaint;
            return androidPaintPaint;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        AndroidPaint androidPaintPaint2 = this.strokePaint;
        if (androidPaintPaint2 == null) {
            androidPaintPaint2 = AndroidPaint_androidKt.Paint();
            androidPaintPaint2.m424setStylek9PVt8s(1);
            this.strokePaint = androidPaintPaint2;
        }
        float strokeWidth = androidPaintPaint2.internalPaint.getStrokeWidth();
        Stroke stroke = (Stroke) drawStyle;
        AndroidPathEffect androidPathEffect = stroke.pathEffect;
        float f = stroke.width;
        if (strokeWidth != f) {
            androidPaintPaint2.setStrokeWidth(f);
        }
        int iM417getStrokeCapKaPHkGw = androidPaintPaint2.m417getStrokeCapKaPHkGw();
        int i = stroke.cap;
        if (iM417getStrokeCapKaPHkGw != i) {
            androidPaintPaint2.m422setStrokeCapBeK7IIE(i);
        }
        float strokeMiter = androidPaintPaint2.internalPaint.getStrokeMiter();
        float f2 = stroke.miter;
        if (strokeMiter != f2) {
            androidPaintPaint2.internalPaint.setStrokeMiter(f2);
        }
        int iM418getStrokeJoinLxFBmk8 = androidPaintPaint2.m418getStrokeJoinLxFBmk8();
        int i2 = stroke.join;
        if (iM418getStrokeJoinLxFBmk8 != i2) {
            androidPaintPaint2.m423setStrokeJoinWw9F2mQ(i2);
        }
        if (!Intrinsics.areEqual(androidPaintPaint2.pathEffect, androidPathEffect)) {
            androidPaintPaint2.setPathEffect(androidPathEffect);
        }
        return androidPaintPaint2;
    }
}
