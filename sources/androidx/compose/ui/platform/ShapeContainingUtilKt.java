package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShapeContainingUtilKt {
    public static final boolean isInPath(float f, float f2, AndroidPath androidPath) {
        Rect rect = new Rect(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        AndroidPath.addRect$default(androidPathPath, rect);
        AndroidPath androidPathPath2 = AndroidPath_androidKt.Path();
        androidPathPath2.m426opN5in7k0(androidPath, androidPathPath, 1);
        boolean zIsEmpty = androidPathPath2.internalPath.isEmpty();
        androidPathPath2.reset();
        androidPathPath.reset();
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: isWithinEllipse-VE1yxkc, reason: not valid java name */
    public static final boolean m642isWithinEllipseVE1yxkc(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
