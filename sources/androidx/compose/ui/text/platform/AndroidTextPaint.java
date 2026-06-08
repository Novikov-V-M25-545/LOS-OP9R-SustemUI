package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextPaint extends TextPaint {
    public int backingBlendMode;
    public AndroidPaint backingComposePaint;
    public Brush brush;
    public Size brushSize;
    public DrawStyle drawStyle;
    public Color lastColor;
    public DerivedSnapshotState shaderState;
    public Shadow shadow;
    public TextDecoration textDecoration;

    public final AndroidPaint getComposePaint() {
        AndroidPaint androidPaint = this.backingComposePaint;
        if (androidPaint != null) {
            return androidPaint;
        }
        AndroidPaint androidPaint2 = new AndroidPaint(this);
        this.backingComposePaint = androidPaint2;
        return androidPaint2;
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m701setBlendModes9anfk8(int i) {
        if (i == this.backingBlendMode) {
            return;
        }
        getComposePaint().m419setBlendModes9anfk8(i);
        this.backingBlendMode = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX INFO: renamed from: setBrush-12SF9DM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m702setBrush12SF9DM(androidx.compose.ui.graphics.Brush r6, long r7, float r9) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.shaderState = r0
            r5.brush = r0
            r5.brushSize = r0
            r5.setShader(r0)
            return
        Ld:
            boolean r1 = r6 instanceof androidx.compose.ui.graphics.SolidColor
            if (r1 == 0) goto L1d
            androidx.compose.ui.graphics.SolidColor r6 = (androidx.compose.ui.graphics.SolidColor) r6
            long r6 = r6.value
            long r6 = androidx.compose.ui.text.style.TextDrawStyleKt.m715modulateDxMtmZc(r9, r6)
            r5.m703setColor8_81llA(r6)
            return
        L1d:
            boolean r1 = r6 instanceof androidx.compose.ui.graphics.ShaderBrush
            if (r1 == 0) goto L77
            androidx.compose.ui.graphics.Brush r1 = r5.brush
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            androidx.compose.ui.geometry.Size r1 = r5.brushSize
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.packedValue
            boolean r1 = androidx.compose.ui.geometry.Size.m399equalsimpl0(r3, r7)
        L36:
            if (r1 != 0) goto L5e
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L5e
            r5.brush = r6
            androidx.compose.ui.geometry.Size r1 = androidx.compose.ui.geometry.Size.m398boximpl(r7)
            r5.brushSize = r1
            androidx.compose.ui.text.platform.AndroidTextPaint$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.text.platform.AndroidTextPaint$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r6
            r1.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.DerivedSnapshotState r6 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r5.shaderState = r6
        L5e:
            androidx.compose.ui.graphics.AndroidPaint r6 = r5.getComposePaint()
            androidx.compose.runtime.DerivedSnapshotState r7 = r5.shaderState
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r7.getValue()
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            goto L6e
        L6d:
            r7 = r0
        L6e:
            r6.setShader(r7)
            r5.lastColor = r0
            androidx.compose.ui.text.platform.AndroidTextPaint_androidKt.setAlpha(r5, r9)
            return
        L77:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidTextPaint.m702setBrush12SF9DM(androidx.compose.ui.graphics.Brush, long, float):void");
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m703setColor8_81llA(long j) {
        Color color = this.lastColor;
        if (color == null ? false : ULong.m2651equalsimpl0(color.value, j)) {
            return;
        }
        if (j != 16) {
            this.lastColor = Color.m434boximpl(j);
            setColor(ColorKt.m445toArgb8_81llA(j));
            this.shaderState = null;
            this.brush = null;
            this.brushSize = null;
            setShader(null);
        }
    }

    public final void setDrawStyle(DrawStyle drawStyle) {
        if (drawStyle == null || Intrinsics.areEqual(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (drawStyle.equals(Fill.INSTANCE)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        getComposePaint().m424setStylek9PVt8s(1);
        Stroke stroke = (Stroke) drawStyle;
        getComposePaint().setStrokeWidth(stroke.width);
        AndroidPaint composePaint = getComposePaint();
        composePaint.internalPaint.setStrokeMiter(stroke.miter);
        getComposePaint().m423setStrokeJoinWw9F2mQ(stroke.join);
        getComposePaint().m422setStrokeCapBeK7IIE(stroke.cap);
        getComposePaint().setPathEffect(stroke.pathEffect);
    }

    public final void setShadow(Shadow shadow) {
        if (shadow == null || Intrinsics.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (shadow.equals(Shadow.None)) {
            clearShadowLayer();
            return;
        }
        Shadow shadow2 = this.shadow;
        float f = shadow2.blurRadius;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (shadow2.offset >> 32)), Float.intBitsToFloat((int) (this.shadow.offset & 4294967295L)), ColorKt.m445toArgb8_81llA(this.shadow.color));
    }

    public final void setTextDecoration(TextDecoration textDecoration) {
        if (textDecoration == null || Intrinsics.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        int i = textDecoration.mask;
        setUnderlineText((i | 1) == i);
        int i2 = this.textDecoration.mask;
        setStrikeThruText((i2 | 2) == i2);
    }
}
