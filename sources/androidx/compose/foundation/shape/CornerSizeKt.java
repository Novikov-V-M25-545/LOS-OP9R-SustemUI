package androidx.compose.foundation.shape;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CornerSizeKt {
    public static final PercentCornerSize CornerSize(int i) {
        float f = i;
        PercentCornerSize percentCornerSize = new PercentCornerSize();
        percentCornerSize.percent = f;
        if (f >= 0.0f && f <= 100.0f) {
            VarHandle.storeStoreFence();
            return percentCornerSize;
        }
        InlineClassHelperKt.throwIllegalArgumentException("The percent should be in the range of [0, 100]");
        VarHandle.storeStoreFence();
        return percentCornerSize;
    }

    /* JADX INFO: renamed from: CornerSize-0680j_4, reason: not valid java name */
    public static final DpCornerSize m180CornerSize0680j_4(float f) {
        DpCornerSize dpCornerSize = new DpCornerSize();
        dpCornerSize.size = f;
        VarHandle.storeStoreFence();
        return dpCornerSize;
    }
}
