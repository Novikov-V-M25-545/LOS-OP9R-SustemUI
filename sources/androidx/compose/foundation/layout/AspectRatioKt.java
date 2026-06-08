package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AspectRatioKt {
    public static Modifier aspectRatio$default(Modifier modifier, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        AspectRatioElement aspectRatioElement = new AspectRatioElement();
        aspectRatioElement.aspectRatio = f;
        if (f <= 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("aspectRatio " + f + " must be > 0");
        }
        VarHandle.storeStoreFence();
        return modifier.then(aspectRatioElement);
    }

    /* JADX INFO: renamed from: isSatisfiedBy-NN6Ew-U, reason: not valid java name */
    public static final boolean m100isSatisfiedByNN6EwU(int i, int i2, long j) {
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
        if (i > Constraints.m726getMaxWidthimpl(j) || iM728getMinWidthimpl > i) {
            return false;
        }
        return i2 <= Constraints.m725getMaxHeightimpl(j) && Constraints.m727getMinHeightimpl(j) <= i2;
    }
}
