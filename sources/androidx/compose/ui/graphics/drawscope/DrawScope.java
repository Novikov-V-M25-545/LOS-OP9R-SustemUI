package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface DrawScope extends Density {
    /* JADX INFO: renamed from: drawCircle-V9BoPsw$default, reason: not valid java name */
    static /* synthetic */ void m491drawCircleV9BoPsw$default(DrawScope drawScope, Brush brush, float f, long j, float f2, int i) {
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        drawScope.mo474drawCircleV9BoPsw(brush, f, j, f2, (i & 64) != 0 ? 3 : 9);
    }

    /* JADX INFO: renamed from: drawCircle-VaOC9Bg$default, reason: not valid java name */
    static /* synthetic */ void m492drawCircleVaOC9Bg$default(DrawScope drawScope, long j, float f, long j2, float f2, Stroke stroke, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = Size.m401getMinDimensionimpl(drawScope.mo504getSizeNHjbRc()) / 2.0f;
        }
        float f3 = f;
        if ((i2 & 4) != 0) {
            j2 = drawScope.mo503getCenterF1C5BW0();
        }
        drawScope.mo475drawCircleVaOC9Bg(j, f3, j2, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? Fill.INSTANCE : stroke, (i2 & 64) != 0 ? 3 : i);
    }

    /* JADX INFO: renamed from: drawLine-NGM6Ib0$default, reason: not valid java name */
    static /* synthetic */ void m494drawLineNGM6Ib0$default(DrawScope drawScope, long j, long j2, long j3, float f, float f2, int i) {
        int i2 = (i & 16) != 0 ? 0 : 1;
        if ((i & 64) != 0) {
            f2 = 1.0f;
        }
        drawScope.mo478drawLineNGM6Ib0(j, j2, j3, f, i2, f2);
    }

    /* JADX INFO: renamed from: drawPath-GBMwjPU$default, reason: not valid java name */
    static /* synthetic */ void m495drawPathGBMwjPU$default(DrawScope drawScope, AndroidPath androidPath, Brush brush, float f, Stroke stroke, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo479drawPathGBMwjPU(androidPath, brush, f2, drawStyle, (i & 32) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawPath-LG529CI$default, reason: not valid java name */
    static /* synthetic */ void m496drawPathLG529CI$default(DrawScope drawScope, AndroidPath androidPath, long j, DrawStyle drawStyle, int i) {
        if ((i & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo480drawPathLG529CI(androidPath, j, 1.0f, drawStyle, (i & 32) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawRect-AsUm42w$default, reason: not valid java name */
    static /* synthetic */ void m497drawRectAsUm42w$default(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        drawScope.mo481drawRectAsUm42w(brush, j3, (i & 4) != 0 ? m501offsetSizePENXr5M(drawScope.mo504getSizeNHjbRc(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? Fill.INSTANCE : drawStyle, (i & 64) != 0 ? 3 : 6);
    }

    /* JADX INFO: renamed from: drawRect-n-J9OG0$default, reason: not valid java name */
    static /* synthetic */ void m498drawRectnJ9OG0$default(DrawScope drawScope, long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        drawScope.mo482drawRectnJ9OG0(j, j4, (i2 & 4) != 0 ? m501offsetSizePENXr5M(drawScope.mo504getSizeNHjbRc(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 32) != 0 ? null : blendModeColorFilter, (i2 & 64) != 0 ? 3 : i);
    }

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ$default, reason: not valid java name */
    static /* synthetic */ void m499drawRoundRectZuiqVtQ$default(DrawScope drawScope, Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        drawScope.mo483drawRoundRectZuiqVtQ(brush, j4, (i & 4) != 0 ? m501offsetSizePENXr5M(drawScope.mo504getSizeNHjbRc(), j4) : j2, j3, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? Fill.INSTANCE : drawStyle);
    }

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA$default, reason: not valid java name */
    static /* synthetic */ void m500drawRoundRectuAw5IA$default(DrawScope drawScope, long j, long j2, long j3, long j4, Stroke stroke, float f, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        drawScope.mo484drawRoundRectuAw5IA(j, j5, (i & 4) != 0 ? m501offsetSizePENXr5M(drawScope.mo504getSizeNHjbRc(), j5) : j3, j4, (i & 16) != 0 ? Fill.INSTANCE : stroke, (i & 32) != 0 ? 1.0f : f);
    }

    /* JADX INFO: renamed from: offsetSize-PENXr5M, reason: not valid java name */
    static long m501offsetSizePENXr5M(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: record-JVtK1S4$default, reason: not valid java name */
    static void m502recordJVtK1S4$default(ContentDrawScope contentDrawScope, GraphicsLayer graphicsLayer, Function1 function1) {
        long jMo504getSizeNHjbRc = ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.mo504getSizeNHjbRc();
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.m588recordJVtK1S4((((long) ((int) Float.intBitsToFloat((int) (jMo504getSizeNHjbRc >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jMo504getSizeNHjbRc & 4294967295L)))) & 4294967295L), graphicsLayer, function1);
    }

    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    void mo473drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, Stroke stroke);

    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    void mo474drawCircleV9BoPsw(Brush brush, float f, long j, float f2, int i);

    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    void mo475drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, int i);

    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    void mo476drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i);

    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    void mo478drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, float f2);

    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    void mo479drawPathGBMwjPU(AndroidPath androidPath, Brush brush, float f, DrawStyle drawStyle, int i);

    /* JADX INFO: renamed from: drawPath-LG529CI */
    void mo480drawPathLG529CI(AndroidPath androidPath, long j, float f, DrawStyle drawStyle, int i);

    /* JADX INFO: renamed from: drawRect-AsUm42w */
    void mo481drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i);

    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    void mo482drawRectnJ9OG0(long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i);

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    void mo483drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle);

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    void mo484drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f);

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    default long mo503getCenterF1C5BW0() {
        return SizeKt.m405getCenteruvyYCjk(getDrawContext().m485getSizeNHjbRc());
    }

    CanvasDrawScope$drawContext$1 getDrawContext();

    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo504getSizeNHjbRc() {
        return getDrawContext().m485getSizeNHjbRc();
    }
}
