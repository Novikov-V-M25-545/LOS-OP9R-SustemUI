package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowMeasurePolicy implements RowColumnMeasurePolicy {
    public CrossAxisAlignment.VerticalCrossAxisAlignment crossAxisAlignment;
    public float crossAxisArrangementSpacing;
    public Arrangement.Horizontal horizontalArrangement;
    public float mainAxisSpacing;
    public FlowLayoutOverflowState overflow;
    public Arrangement.Vertical verticalArrangement;

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q */
    public final long mo107createConstraintsxF2OJ5Q(int i, int i2, int i3, boolean z) {
        RowMeasurePolicy rowMeasurePolicy = RowKt.DefaultRowMeasurePolicy;
        return !z ? ConstraintsKt.Constraints(i, i2, 0, i3) : Constraints.Companion.m731fitPrioritizingWidthZbe2FdA(i, i2, 0, i3);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final int crossAxisSize(Placeable placeable) {
        return placeable.getMeasuredHeight();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) obj;
        return this.horizontalArrangement.equals(flowMeasurePolicy.horizontalArrangement) && this.verticalArrangement.equals(flowMeasurePolicy.verticalArrangement) && Dp.m740equalsimpl0(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && this.crossAxisAlignment.equals(flowMeasurePolicy.crossAxisAlignment) && Dp.m740equalsimpl0(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && Intrinsics.areEqual(this.overflow, flowMeasurePolicy.overflow);
    }

    public final int hashCode() {
        int iHashCode = (this.verticalArrangement.hashCode() + ((this.horizontalArrangement.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31;
        float f = this.mainAxisSpacing;
        float f2 = Dp.Hairline;
        return this.overflow.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(Integer.MAX_VALUE, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(Integer.MAX_VALUE, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m((this.crossAxisAlignment.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31)) * 31, this.crossAxisArrangementSpacing, 31), 31), 31);
    }

    public final int intrinsicCrossAxisSize(List list, int i, int i2, int i3, FlowLayoutOverflowState flowLayoutOverflowState) {
        boolean z;
        long jM4constructorimpl;
        if (list.isEmpty()) {
            jM4constructorimpl = IntIntPair.m4constructorimpl(0, 0);
        } else {
            FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(flowLayoutOverflowState, ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE), i2, i3);
            Measurable measurable = (Measurable) CollectionsKt.getOrNull(0, list);
            int iMinIntrinsicHeight = measurable != null ? measurable.minIntrinsicHeight(i) : 0;
            int iMinIntrinsicWidth = measurable != null ? measurable.minIntrinsicWidth(iMinIntrinsicHeight) : 0;
            boolean z2 = true;
            if (list.size() > 1) {
                z = true;
            } else {
                z = true;
                z2 = false;
            }
            int i4 = 0;
            if (flowLayoutBuildingBlocks.m109getWrapInfoOpUlnko(z2, 0, IntIntPair.m4constructorimpl(i, Integer.MAX_VALUE), measurable == null ? null : IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(iMinIntrinsicWidth, iMinIntrinsicHeight)), 0, 0, 0, false, false).isLastItemInContainer) {
                IntIntPair intIntPairM110ellipsisSizeF35zmw$foundation_layout = flowLayoutOverflowState.m110ellipsisSizeF35zmw$foundation_layout(0, 0, measurable != null ? z : false);
                jM4constructorimpl = IntIntPair.m4constructorimpl(intIntPairM110ellipsisSizeF35zmw$foundation_layout != null ? (int) (intIntPairM110ellipsisSizeF35zmw$foundation_layout.packedValue & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i5 = i;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    int i11 = i5 - iMinIntrinsicWidth;
                    int i12 = i6 + 1;
                    int iMax = Math.max(i10, iMinIntrinsicHeight);
                    Measurable measurable2 = (Measurable) CollectionsKt.getOrNull(i12, list);
                    int iMinIntrinsicHeight2 = measurable2 != null ? measurable2.minIntrinsicHeight(i) : 0;
                    int iMinIntrinsicWidth2 = measurable2 != null ? measurable2.minIntrinsicWidth(iMinIntrinsicHeight2) + i2 : 0;
                    int i13 = i12 - i8;
                    int i14 = i9;
                    int i15 = iMinIntrinsicHeight2;
                    int i16 = iMinIntrinsicWidth2;
                    FlowLayoutBuildingBlocks.WrapInfo wrapInfoM109getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m109getWrapInfoOpUlnko(i6 + 2 < list.size() ? z : false, i13, IntIntPair.m4constructorimpl(i11, Integer.MAX_VALUE), measurable2 == null ? null : IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(iMinIntrinsicWidth2, iMinIntrinsicHeight2)), i14, i4, iMax, false, false);
                    if (wrapInfoM109getWrapInfoOpUlnko.isLastItemInLine) {
                        int i17 = iMax + i3 + i4;
                        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfoM109getWrapInfoOpUlnko, measurable2 != null ? z : false, i14, i17, i11, i13);
                        int i18 = i16 - i2;
                        i9 = i14 + 1;
                        if (wrapInfoM109getWrapInfoOpUlnko.isLastItemInContainer) {
                            if (wrapEllipsisInfo != null) {
                                long j = wrapEllipsisInfo.ellipsisSize;
                                if (!wrapEllipsisInfo.placeEllipsisOnLastContentLine) {
                                    i17 += ((int) (j & 4294967295L)) + i3;
                                }
                            }
                            i4 = i17;
                            i7 = i12;
                        } else {
                            i10 = 0;
                            i4 = i17;
                            iMinIntrinsicWidth = i18;
                            i8 = i12;
                            i5 = i;
                        }
                    } else {
                        i5 = i11;
                        i9 = i14;
                        i10 = iMax;
                        iMinIntrinsicWidth = i16;
                    }
                    i6 = i12;
                    i7 = i6;
                    iMinIntrinsicHeight = i15;
                }
                jM4constructorimpl = IntIntPair.m4constructorimpl(i4 - i3, i7);
            }
        }
        return (int) (jM4constructorimpl >> 32);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final int mainAxisSize(Placeable placeable) {
        return placeable.getMeasuredWidth();
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final MeasureResult placeHelper(Placeable[] placeableArr, MeasureScope measureScope, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        FlowLineMeasurePolicy$$ExternalSyntheticLambda0 flowLineMeasurePolicy$$ExternalSyntheticLambda0 = new FlowLineMeasurePolicy$$ExternalSyntheticLambda0();
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$0 = iArr2;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$1 = i3;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$2 = i4;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$3 = i5;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableArr;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$5 = this;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$6 = i2;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$7 = layoutDirection;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$9 = iArr;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, flowLineMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public final void populateMainAxisPositions(int i, int[] iArr, int[] iArr2, MeasureScope measureScope) {
        this.horizontalArrangement.arrange(measureScope, i, iArr, measureScope.getLayoutDirection(), iArr2);
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + ((Object) Dp.m741toStringimpl(this.mainAxisSpacing)) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + ((Object) Dp.m741toStringimpl(this.crossAxisArrangementSpacing)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.overflow + ')';
    }
}
