package androidx.compose.material3.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.shape.PxCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedShapeKt$rememberAnimatedShape$1$1 implements Shape {
    public /* synthetic */ AnimatedShapeState $state;
    public ParcelableSnapshotMutableState clampedRange$delegate;

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo45createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        AnimatedShapeState animatedShapeState = this.$state;
        RoundedCornerShape roundedCornerShape = animatedShapeState.shape;
        animatedShapeState.size = j;
        ClosedFloatRange closedFloatRangeRangeTo = RangesKt.rangeTo(0.0f, Float.intBitsToFloat((int) (4294967295L & j)) / 2);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.clampedRange$delegate;
        parcelableSnapshotMutableState.setValue(closedFloatRangeRangeTo);
        long j2 = animatedShapeState.size;
        Density density2 = animatedShapeState.density;
        Animatable Animatable = animatedShapeState.topStart;
        if (Animatable == null) {
            Animatable = AnimatableKt.Animatable(roundedCornerShape.topStart.mo179toPxTmRCtEA(j2, density2), 0.01f);
            animatedShapeState.topStart = Animatable;
        }
        float fFloatValue = ((Number) RangesKt.coerceIn(Float.valueOf(((Number) Animatable.internalState.value$delegate.getValue()).floatValue()), (ClosedFloatingPointRange) parcelableSnapshotMutableState.getValue())).floatValue();
        long j3 = animatedShapeState.size;
        Density density3 = animatedShapeState.density;
        Animatable Animatable2 = animatedShapeState.topEnd;
        if (Animatable2 == null) {
            Animatable2 = AnimatableKt.Animatable(roundedCornerShape.topEnd.mo179toPxTmRCtEA(j3, density3), 0.01f);
            animatedShapeState.topEnd = Animatable2;
        }
        float fFloatValue2 = ((Number) RangesKt.coerceIn(Float.valueOf(((Number) Animatable2.internalState.value$delegate.getValue()).floatValue()), (ClosedFloatingPointRange) parcelableSnapshotMutableState.getValue())).floatValue();
        long j4 = animatedShapeState.size;
        Density density4 = animatedShapeState.density;
        Animatable Animatable3 = animatedShapeState.bottomStart;
        if (Animatable3 == null) {
            Animatable3 = AnimatableKt.Animatable(roundedCornerShape.bottomStart.mo179toPxTmRCtEA(j4, density4), 0.01f);
            animatedShapeState.bottomStart = Animatable3;
        }
        float fFloatValue3 = ((Number) RangesKt.coerceIn(Float.valueOf(((Number) Animatable3.internalState.value$delegate.getValue()).floatValue()), (ClosedFloatingPointRange) parcelableSnapshotMutableState.getValue())).floatValue();
        long j5 = animatedShapeState.size;
        Density density5 = animatedShapeState.density;
        Animatable Animatable4 = animatedShapeState.bottomEnd;
        if (Animatable4 == null) {
            Animatable4 = AnimatableKt.Animatable(roundedCornerShape.bottomEnd.mo179toPxTmRCtEA(j5, density5), 0.01f);
            animatedShapeState.bottomEnd = Animatable4;
        }
        float fFloatValue4 = ((Number) RangesKt.coerceIn(Float.valueOf(((Number) Animatable4.internalState.value$delegate.getValue()).floatValue()), (ClosedFloatingPointRange) parcelableSnapshotMutableState.getValue())).floatValue();
        RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
        PxCornerSize pxCornerSize = new PxCornerSize();
        pxCornerSize.size = fFloatValue;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize2 = new PxCornerSize();
        pxCornerSize2.size = fFloatValue2;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize3 = new PxCornerSize();
        pxCornerSize3.size = fFloatValue4;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize4 = new PxCornerSize();
        pxCornerSize4.size = fFloatValue3;
        VarHandle.storeStoreFence();
        return new RoundedCornerShape(pxCornerSize, pxCornerSize2, pxCornerSize3, pxCornerSize4).mo45createOutlinePq9zytI(j, layoutDirection, density);
    }
}
