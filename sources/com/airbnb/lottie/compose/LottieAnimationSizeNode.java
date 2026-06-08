package com.airbnb.lottie.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieAnimationSizeNode extends Modifier.Node implements LayoutModifierNode {
    public int height;
    public int width;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jConstraints;
        long jM732constrain4WqzIAM = ConstraintsKt.m732constrain4WqzIAM(j, (((long) this.width) << 32) | (((long) this.height) & 4294967295L));
        if (Constraints.m725getMaxHeightimpl(j) == Integer.MAX_VALUE && Constraints.m726getMaxWidthimpl(j) != Integer.MAX_VALUE) {
            int i = (int) (jM732constrain4WqzIAM >> 32);
            int i2 = (this.height * i) / this.width;
            jConstraints = ConstraintsKt.Constraints(i, i, i2, i2);
        } else if (Constraints.m726getMaxWidthimpl(j) != Integer.MAX_VALUE || Constraints.m725getMaxHeightimpl(j) == Integer.MAX_VALUE) {
            int i3 = (int) (jM732constrain4WqzIAM >> 32);
            int i4 = (int) (jM732constrain4WqzIAM & 4294967295L);
            jConstraints = ConstraintsKt.Constraints(i3, i3, i4, i4);
        } else {
            int i5 = (int) (jM732constrain4WqzIAM & 4294967295L);
            int i6 = (this.width * i5) / this.height;
            jConstraints = ConstraintsKt.Constraints(i6, i6, i5, i5);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(jConstraints);
        int i7 = placeableMo549measureBRTryo0.width;
        int i8 = placeableMo549measureBRTryo0.height;
        LottieAnimationSizeNode$$ExternalSyntheticLambda0 lottieAnimationSizeNode$$ExternalSyntheticLambda0 = new LottieAnimationSizeNode$$ExternalSyntheticLambda0();
        lottieAnimationSizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i7, i8, null, lottieAnimationSizeNode$$ExternalSyntheticLambda0, 4, null);
    }
}
