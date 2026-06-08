package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OrientationIndependentConstraints {
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m119constructorimpl(long j, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return ConstraintsKt.Constraints(layoutOrientation == layoutOrientation2 ? Constraints.m728getMinWidthimpl(j) : Constraints.m727getMinHeightimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m726getMaxWidthimpl(j) : Constraints.m725getMaxHeightimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m727getMinHeightimpl(j) : Constraints.m728getMinWidthimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m725getMaxHeightimpl(j) : Constraints.m726getMaxWidthimpl(j));
    }

    /* JADX INFO: renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m121toBoxConstraintsOenEA2s(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? ConstraintsKt.Constraints(Constraints.m728getMinWidthimpl(j), Constraints.m726getMaxWidthimpl(j), Constraints.m727getMinHeightimpl(j), Constraints.m725getMaxHeightimpl(j)) : ConstraintsKt.Constraints(Constraints.m727getMinHeightimpl(j), Constraints.m725getMaxHeightimpl(j), Constraints.m728getMinWidthimpl(j), Constraints.m726getMaxWidthimpl(j));
    }
}
