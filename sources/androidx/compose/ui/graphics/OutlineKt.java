package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OutlineKt {
    /* JADX INFO: renamed from: drawOutline-wDX37Ww$default, reason: not valid java name */
    public static void m457drawOutlinewDX37Ww$default(DrawScope drawScope, Outline outline, long j, float f, int i) {
        float f2 = (i & 4) != 0 ? 1.0f : f;
        if (outline instanceof Outline.Rectangle) {
            Rect rect = ((Outline.Rectangle) outline).rect;
            float f3 = rect.left;
            drawScope.mo482drawRectnJ9OG0(j, (((long) Float.floatToRawIntBits(rect.top)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32), size(rect), f2, null, 3);
            return;
        }
        boolean z = outline instanceof Outline.Rounded;
        Fill fill = Fill.INSTANCE;
        if (!z) {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            drawScope.mo480drawPathLG529CI(((Outline.Generic) outline).path, j, f2, fill, 3);
            return;
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        AndroidPath androidPath = rounded.roundRectPath;
        if (androidPath != null) {
            drawScope.mo480drawPathLG529CI(androidPath, j, f2, fill, 3);
            return;
        }
        RoundRect roundRect = rounded.roundRect;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.bottomLeftCornerRadius >> 32));
        float f4 = roundRect.left;
        drawScope.mo484drawRoundRectuAw5IA(j, (((long) Float.floatToRawIntBits(roundRect.top)) & 4294967295L) | (((long) Float.floatToRawIntBits(f4)) << 32), (((long) Float.floatToRawIntBits(roundRect.getWidth())) << 32) | (((long) Float.floatToRawIntBits(roundRect.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), fill, f2);
    }

    public static final long size(Rect rect) {
        float f = rect.right - rect.left;
        return (((long) Float.floatToRawIntBits(rect.bottom - rect.top)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }
}
