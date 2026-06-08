package androidx.compose.ui.node;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable implements Measurable {
    public final Measurable measurable;
    public final NodeMeasuringIntrinsics$IntrinsicMinMax minMax;
    public final NodeMeasuringIntrinsics$IntrinsicWidthHeight widthHeight;

    public NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable(Measurable measurable, NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax, NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
        this.measurable = measurable;
        this.minMax = nodeMeasuringIntrinsics$IntrinsicMinMax;
        this.widthHeight = nodeMeasuringIntrinsics$IntrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Object getParentData() {
        return this.measurable.getParentData();
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final int maxIntrinsicHeight(int i) {
        return this.measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final int maxIntrinsicWidth(int i) {
        return this.measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public final Placeable mo549measureBRTryo0(long j) {
        final int iM726getMaxWidthimpl;
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight = this.widthHeight;
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight2 = NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = this.minMax;
        Measurable measurable = this.measurable;
        if (nodeMeasuringIntrinsics$IntrinsicWidthHeight == nodeMeasuringIntrinsics$IntrinsicWidthHeight2) {
            final int iMaxIntrinsicWidth = nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? measurable.maxIntrinsicWidth(Constraints.m725getMaxHeightimpl(j)) : measurable.minIntrinsicWidth(Constraints.m725getMaxHeightimpl(j));
            iM726getMaxWidthimpl = Constraints.m721getHasBoundedHeightimpl(j) ? Constraints.m725getMaxHeightimpl(j) : 32767;
            return new Placeable(iMaxIntrinsicWidth, iM726getMaxWidthimpl) { // from class: androidx.compose.ui.node.NodeMeasuringIntrinsics$EmptyPlaceable
                {
                    m565setMeasuredSizeozmzZPI((((long) iM726getMaxWidthimpl) & 4294967295L) | (((long) iMaxIntrinsicWidth) << 32));
                }

                @Override // androidx.compose.ui.layout.Placeable
                public final int get(AlignmentLine alignmentLine) {
                    return ConstraintSet.Layout.UNSET_GONE_MARGIN;
                }

                @Override // androidx.compose.ui.layout.Placeable
                /* JADX INFO: renamed from: placeAt-f8xVGno */
                public final void mo550placeAtf8xVGno(long j2, float f, Function1 function1) {
                }
            };
        }
        final int iMaxIntrinsicHeight = nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? measurable.maxIntrinsicHeight(Constraints.m726getMaxWidthimpl(j)) : measurable.minIntrinsicHeight(Constraints.m726getMaxWidthimpl(j));
        iM726getMaxWidthimpl = Constraints.m722getHasBoundedWidthimpl(j) ? Constraints.m726getMaxWidthimpl(j) : 32767;
        return new Placeable(iM726getMaxWidthimpl, iMaxIntrinsicHeight) { // from class: androidx.compose.ui.node.NodeMeasuringIntrinsics$EmptyPlaceable
            {
                m565setMeasuredSizeozmzZPI((((long) iMaxIntrinsicHeight) & 4294967295L) | (((long) iM726getMaxWidthimpl) << 32));
            }

            @Override // androidx.compose.ui.layout.Placeable
            public final int get(AlignmentLine alignmentLine) {
                return ConstraintSet.Layout.UNSET_GONE_MARGIN;
            }

            @Override // androidx.compose.ui.layout.Placeable
            /* JADX INFO: renamed from: placeAt-f8xVGno */
            public final void mo550placeAtf8xVGno(long j2, float f, Function1 function1) {
            }
        };
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final int minIntrinsicHeight(int i) {
        return this.measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final int minIntrinsicWidth(int i) {
        return this.measurable.minIntrinsicWidth(i);
    }
}
