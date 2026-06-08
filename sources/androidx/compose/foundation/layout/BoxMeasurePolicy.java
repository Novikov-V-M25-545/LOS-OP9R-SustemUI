package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BoxMeasurePolicy implements MeasurePolicy {
    public final BiasAlignment alignment;
    public final boolean propagateMinConstraints;

    public BoxMeasurePolicy(BiasAlignment biasAlignment, boolean z) {
        this.alignment = biasAlignment;
        this.propagateMinConstraints = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) obj;
        return this.alignment.equals(boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.propagateMinConstraints) + (this.alignment.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iM728getMinWidthimpl;
        int iM727getMinHeightimpl;
        Placeable placeableMo549measureBRTryo0;
        if (list.isEmpty()) {
            return MeasureScope.layout$default(measureScope, Constraints.m728getMinWidthimpl(j), Constraints.m727getMinHeightimpl(j), null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        long j2 = this.propagateMinConstraints ? j : j & (-8589934589L);
        if (list.size() == 1) {
            Measurable measurable = (Measurable) list.get(0);
            Object parentData = measurable.getParentData();
            BoxChildDataNode boxChildDataNode = parentData instanceof BoxChildDataNode ? (BoxChildDataNode) parentData : null;
            if (boxChildDataNode != null ? boxChildDataNode.matchParentSize : false) {
                iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
                iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
                int iM728getMinWidthimpl2 = Constraints.m728getMinWidthimpl(j);
                int iM727getMinHeightimpl2 = Constraints.m727getMinHeightimpl(j);
                if (!((iM727getMinHeightimpl2 >= 0) & (iM728getMinWidthimpl2 >= 0))) {
                    InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
                }
                placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.createConstraints(iM728getMinWidthimpl2, iM728getMinWidthimpl2, iM727getMinHeightimpl2, iM727getMinHeightimpl2));
            } else {
                placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j2);
                iM728getMinWidthimpl = Math.max(Constraints.m728getMinWidthimpl(j), placeableMo549measureBRTryo0.width);
                iM727getMinHeightimpl = Math.max(Constraints.m727getMinHeightimpl(j), placeableMo549measureBRTryo0.height);
            }
            BoxMeasurePolicy$$ExternalSyntheticLambda0 boxMeasurePolicy$$ExternalSyntheticLambda0 = new BoxMeasurePolicy$$ExternalSyntheticLambda0();
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$1 = measurable;
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$2 = measureScope;
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$3 = iM728getMinWidthimpl;
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$4 = iM727getMinHeightimpl;
            boxMeasurePolicy$$ExternalSyntheticLambda0.f$5 = this;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, iM728getMinWidthimpl, iM727getMinHeightimpl, null, boxMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
        }
        Placeable[] placeableArr = new Placeable[list.size()];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = Constraints.m728getMinWidthimpl(j);
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = Constraints.m727getMinHeightimpl(j);
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            Measurable measurable2 = (Measurable) list.get(i);
            Object parentData2 = measurable2.getParentData();
            BoxChildDataNode boxChildDataNode2 = parentData2 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData2 : null;
            if (boxChildDataNode2 != null ? boxChildDataNode2.matchParentSize : false) {
                z = true;
            } else {
                Placeable placeableMo549measureBRTryo02 = measurable2.mo549measureBRTryo0(j2);
                placeableArr[i] = placeableMo549measureBRTryo02;
                ref$IntRef.element = Math.max(ref$IntRef.element, placeableMo549measureBRTryo02.width);
                ref$IntRef2.element = Math.max(ref$IntRef2.element, placeableMo549measureBRTryo02.height);
            }
        }
        if (z) {
            int i2 = ref$IntRef.element;
            int i3 = i2 != Integer.MAX_VALUE ? i2 : 0;
            int i4 = ref$IntRef2.element;
            long jConstraints = ConstraintsKt.Constraints(i3, i2, i4 != Integer.MAX_VALUE ? i4 : 0, i4);
            int size2 = list.size();
            for (int i5 = 0; i5 < size2; i5++) {
                Measurable measurable3 = (Measurable) list.get(i5);
                Object parentData3 = measurable3.getParentData();
                BoxChildDataNode boxChildDataNode3 = parentData3 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData3 : null;
                if (boxChildDataNode3 != null ? boxChildDataNode3.matchParentSize : false) {
                    placeableArr[i5] = measurable3.mo549measureBRTryo0(jConstraints);
                }
            }
        }
        int i6 = ref$IntRef.element;
        int i7 = ref$IntRef2.element;
        BoxMeasurePolicy$$ExternalSyntheticLambda1 boxMeasurePolicy$$ExternalSyntheticLambda1 = new BoxMeasurePolicy$$ExternalSyntheticLambda1();
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$0 = placeableArr;
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$1 = list;
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$2 = measureScope;
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$3 = ref$IntRef;
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$4 = ref$IntRef2;
        boxMeasurePolicy$$ExternalSyntheticLambda1.f$5 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i6, i7, null, boxMeasurePolicy$$ExternalSyntheticLambda1, 4, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.alignment);
        sb.append(", propagateMinConstraints=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.propagateMinConstraints, ')');
    }
}
