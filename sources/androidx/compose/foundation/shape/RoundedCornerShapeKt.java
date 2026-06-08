package androidx.compose.foundation.shape;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedCornerShapeKt {
    public static final RoundedCornerShape CircleShape = RoundedCornerShape(50);

    public static final RoundedCornerShape RoundedCornerShape(int i) {
        PercentCornerSize percentCornerSizeCornerSize = CornerSizeKt.CornerSize(i);
        return new RoundedCornerShape(percentCornerSizeCornerSize, percentCornerSizeCornerSize, percentCornerSizeCornerSize, percentCornerSizeCornerSize);
    }

    /* JADX INFO: renamed from: RoundedCornerShape-0680j_4, reason: not valid java name */
    public static final RoundedCornerShape m181RoundedCornerShape0680j_4(float f) {
        DpCornerSize dpCornerSizeM180CornerSize0680j_4 = CornerSizeKt.m180CornerSize0680j_4(f);
        return new RoundedCornerShape(dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4);
    }

    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final RoundedCornerShape m182RoundedCornerShapea9UjIt4(float f, float f2, float f3, float f4) {
        return new RoundedCornerShape(CornerSizeKt.m180CornerSize0680j_4(f), CornerSizeKt.m180CornerSize0680j_4(f2), CornerSizeKt.m180CornerSize0680j_4(f3), CornerSizeKt.m180CornerSize0680j_4(f4));
    }

    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ RoundedCornerShape m183RoundedCornerShapea9UjIt4$default(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = Dp.m739constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = Dp.m739constructorimpl(0);
        }
        return m182RoundedCornerShapea9UjIt4(f, f2, f3, f4);
    }
}
