package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutOverflowState {
    public Measurable collapseMeasurable;
    public Placeable collapsePlaceable;
    public IntIntPair collapseSize;
    public Measurable seeMoreMeasurable;
    public Placeable seeMorePlaceable;
    public IntIntPair seeMoreSize;
    public FlowLayoutOverflow$OverflowType type;

    /* JADX INFO: renamed from: ellipsisSize-F35zm-w$foundation_layout, reason: not valid java name */
    public final IntIntPair m110ellipsisSizeF35zmw$foundation_layout(int i, int i2, boolean z) {
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return null;
        }
        if (iOrdinal == 2) {
            if (z) {
                return this.seeMoreSize;
            }
            return null;
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            return this.seeMoreSize;
        }
        if (i + 1 < 0 || i2 < 0) {
            return null;
        }
        return this.collapseSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FlowLayoutOverflowState) && this.type == ((FlowLayoutOverflowState) obj).type;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, this.type.hashCode() * 31, 31);
    }

    /* JADX INFO: renamed from: setOverflowMeasurables--hBUhpc$foundation_layout, reason: not valid java name */
    public final void m111setOverflowMeasurableshBUhpc$foundation_layout(Measurable measurable, Measurable measurable2, long j) {
        long jM119constructorimpl = OrientationIndependentConstraints.m119constructorimpl(j, LayoutOrientation.Horizontal);
        if (measurable != null) {
            int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(jM119constructorimpl);
            int i = FlowLayoutKt.$r8$clinit;
            int iMinIntrinsicWidth = measurable.minIntrinsicWidth(iM725getMaxHeightimpl);
            this.seeMoreSize = IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(iMinIntrinsicWidth, measurable.minIntrinsicHeight(iMinIntrinsicWidth)));
            this.seeMoreMeasurable = measurable;
            this.seeMorePlaceable = null;
        }
        if (measurable2 != null) {
            int iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(jM119constructorimpl);
            int i2 = FlowLayoutKt.$r8$clinit;
            int iMinIntrinsicWidth2 = measurable2.minIntrinsicWidth(iM725getMaxHeightimpl2);
            this.collapseSize = IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(iMinIntrinsicWidth2, measurable2.minIntrinsicHeight(iMinIntrinsicWidth2)));
            this.collapseMeasurable = measurable2;
            this.collapsePlaceable = null;
        }
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + this.type + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
