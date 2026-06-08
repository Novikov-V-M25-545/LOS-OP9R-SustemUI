package androidx.compose.foundation.shape;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CornerBasedShape implements Shape {
    public CornerSize bottomEnd;
    public CornerSize bottomStart;
    public CornerSize topEnd;
    public CornerSize topStart;

    public static RoundedCornerShape copy$default(CornerBasedShape cornerBasedShape, CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4, int i) {
        if ((i & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        if ((i & 2) != 0) {
            cornerSize2 = cornerBasedShape.topEnd;
        }
        if ((i & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        if ((i & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        ((RoundedCornerShape) cornerBasedShape).getClass();
        return new RoundedCornerShape(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo45createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        float fMo179toPxTmRCtEA = this.topStart.mo179toPxTmRCtEA(j, density);
        float fMo179toPxTmRCtEA2 = this.topEnd.mo179toPxTmRCtEA(j, density);
        float fMo179toPxTmRCtEA3 = this.bottomEnd.mo179toPxTmRCtEA(j, density);
        float fMo179toPxTmRCtEA4 = this.bottomStart.mo179toPxTmRCtEA(j, density);
        float fM401getMinDimensionimpl = Size.m401getMinDimensionimpl(j);
        float f = fMo179toPxTmRCtEA + fMo179toPxTmRCtEA4;
        if (f > fM401getMinDimensionimpl) {
            float f2 = fM401getMinDimensionimpl / f;
            fMo179toPxTmRCtEA *= f2;
            fMo179toPxTmRCtEA4 *= f2;
        }
        float f3 = fMo179toPxTmRCtEA2 + fMo179toPxTmRCtEA3;
        if (f3 > fM401getMinDimensionimpl) {
            float f4 = fM401getMinDimensionimpl / f3;
            fMo179toPxTmRCtEA2 *= f4;
            fMo179toPxTmRCtEA3 *= f4;
        }
        if (fMo179toPxTmRCtEA < 0.0f || fMo179toPxTmRCtEA2 < 0.0f || fMo179toPxTmRCtEA3 < 0.0f || fMo179toPxTmRCtEA4 < 0.0f) {
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("Corner size in Px can't be negative(topStart = ", fMo179toPxTmRCtEA, ", topEnd = ", fMo179toPxTmRCtEA2, ", bottomEnd = ");
            sbM.append(fMo179toPxTmRCtEA3);
            sbM.append(", bottomStart = ");
            sbM.append(fMo179toPxTmRCtEA4);
            sbM.append(")!");
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        if (fMo179toPxTmRCtEA + fMo179toPxTmRCtEA2 + fMo179toPxTmRCtEA3 + fMo179toPxTmRCtEA4 == 0.0f) {
            return new Outline.Rectangle(RectKt.m395Recttz77jQw(0L, j));
        }
        Rect rectM395Recttz77jQw = RectKt.m395Recttz77jQw(0L, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f5 = layoutDirection == layoutDirection2 ? fMo179toPxTmRCtEA : fMo179toPxTmRCtEA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (layoutDirection == layoutDirection2) {
            fMo179toPxTmRCtEA = fMo179toPxTmRCtEA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA)) << 32) | (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA)) & 4294967295L);
        float f6 = layoutDirection == layoutDirection2 ? fMo179toPxTmRCtEA3 : fMo179toPxTmRCtEA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (layoutDirection != layoutDirection2) {
            fMo179toPxTmRCtEA4 = fMo179toPxTmRCtEA3;
        }
        return new Outline.Rounded(new RoundRect(rectM395Recttz77jQw.left, rectM395Recttz77jQw.top, rectM395Recttz77jQw.right, rectM395Recttz77jQw.bottom, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA4)) << 32) | (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA4)) & 4294967295L)));
    }
}
