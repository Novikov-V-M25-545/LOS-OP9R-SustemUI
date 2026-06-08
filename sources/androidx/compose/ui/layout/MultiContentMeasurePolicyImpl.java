package androidx.compose.ui.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticLambda3;
import androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType;
import androidx.compose.foundation.layout.FlowLayoutOverflowState;
import androidx.compose.foundation.layout.FlowMeasurePolicy;
import androidx.compose.foundation.layout.LayoutOrientation;
import androidx.compose.foundation.layout.OrientationIndependentConstraints;
import androidx.compose.foundation.layout.RowColumnImplKt;
import androidx.compose.foundation.layout.RowColumnMeasurePolicyKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiContentMeasurePolicyImpl implements MeasurePolicy {
    public FlowMeasurePolicy measurePolicy;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MultiContentMeasurePolicyImpl) && Intrinsics.areEqual(this.measurePolicy, ((MultiContentMeasurePolicyImpl) obj).measurePolicy);
    }

    public final int hashCode() {
        return this.measurePolicy.hashCode();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        List childrenOfVirtualChildren = MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        float f = flowMeasurePolicy.mainAxisSpacing;
        FlowLayoutOverflowState flowLayoutOverflowState = flowMeasurePolicy.overflow;
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowLayoutOverflowState.m111setOverflowMeasurableshBUhpc$foundation_layout(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return flowMeasurePolicy.intrinsicCrossAxisSize(list4, i, intrinsicMeasureScope.mo52roundToPx0680j_4(f), intrinsicMeasureScope.mo52roundToPx0680j_4(flowMeasurePolicy.crossAxisArrangementSpacing), flowMeasurePolicy.overflow);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        List childrenOfVirtualChildren = MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        float f = flowMeasurePolicy.mainAxisSpacing;
        FlowLayoutOverflowState flowLayoutOverflowState = flowMeasurePolicy.overflow;
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowLayoutOverflowState.m111setOverflowMeasurableshBUhpc$foundation_layout(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        int iMo52roundToPx0680j_4 = intrinsicMeasureScope.mo52roundToPx0680j_4(f);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iMaxIntrinsicWidth = ((Measurable) list4.get(i2)).maxIntrinsicWidth(i) + iMo52roundToPx0680j_4;
            int i5 = i2 + 1;
            if (i5 - i3 == Integer.MAX_VALUE || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iMaxIntrinsicWidth) - iMo52roundToPx0680j_4);
                i4 = 0;
                i3 = i2;
            } else {
                i4 += iMaxIntrinsicWidth;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        float f;
        boolean z;
        Measurable measurable;
        Iterator it;
        IntIntPair intIntPairM3boximpl;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo;
        int i;
        char c;
        Measurable measurable2;
        long j2;
        IntIntPair intIntPairM3boximpl2;
        IntIntPair intIntPair;
        IntIntPair intIntPairM3boximpl3;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo2;
        int i2;
        long jM4constructorimpl;
        long jM4constructorimpl2;
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        List childrenOfVirtualChildren = MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(measureScope);
        FlowLayoutOverflowState flowLayoutOverflowState = flowMeasurePolicy.overflow;
        if (childrenOfVirtualChildren.isEmpty() || (Constraints.m725getMaxHeightimpl(j) == 0 && flowLayoutOverflowState.type != FlowLayoutOverflow$OverflowType.Visible)) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        List list2 = (List) CollectionsKt.first(childrenOfVirtualChildren);
        if (list2.isEmpty()) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        List list3 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable3 = list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null;
        List list4 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        Measurable measurable4 = list4 != null ? (Measurable) CollectionsKt.firstOrNull(list4) : null;
        list2.size();
        flowLayoutOverflowState.getClass();
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        long jM119constructorimpl = OrientationIndependentConstraints.m119constructorimpl(j, layoutOrientation);
        long jM121toBoxConstraintsOenEA2s = OrientationIndependentConstraints.m121toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m726getMaxWidthimpl(jM119constructorimpl), (10 & 4) != 0 ? Constraints.m727getMinHeightimpl(jM119constructorimpl) : 0, Constraints.m725getMaxHeightimpl(jM119constructorimpl)), layoutOrientation);
        if (measurable3 != null) {
            if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable3)) == 0.0f) {
                RowColumnImplKt.getRowColumnParentData(measurable3);
                Placeable placeableMo549measureBRTryo0 = measurable3.mo549measureBRTryo0(jM121toBoxConstraintsOenEA2s);
                f = 0.0f;
                z = true;
                flowLayoutOverflowState.seeMoreSize = IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(placeableMo549measureBRTryo0.getMeasuredWidth(), placeableMo549measureBRTryo0.getMeasuredHeight()));
                flowLayoutOverflowState.seeMorePlaceable = placeableMo549measureBRTryo0;
                placeableMo549measureBRTryo0.getMeasuredWidth();
                placeableMo549measureBRTryo0.getMeasuredHeight();
            } else {
                f = 0.0f;
                z = true;
                measurable3.minIntrinsicHeight(measurable3.minIntrinsicWidth(Integer.MAX_VALUE));
            }
            flowLayoutOverflowState.seeMoreMeasurable = measurable3;
        } else {
            f = 0.0f;
            z = true;
        }
        if (measurable4 != null) {
            if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable4)) == f) {
                RowColumnImplKt.getRowColumnParentData(measurable4);
                Placeable placeableMo549measureBRTryo02 = measurable4.mo549measureBRTryo0(jM121toBoxConstraintsOenEA2s);
                flowLayoutOverflowState.collapseSize = IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(placeableMo549measureBRTryo02.getMeasuredWidth(), placeableMo549measureBRTryo02.getMeasuredHeight()));
                flowLayoutOverflowState.collapsePlaceable = placeableMo549measureBRTryo02;
                placeableMo549measureBRTryo02.getMeasuredWidth();
                placeableMo549measureBRTryo02.getMeasuredHeight();
            } else {
                measurable4.minIntrinsicHeight(measurable4.minIntrinsicWidth(Integer.MAX_VALUE));
            }
            flowLayoutOverflowState.collapseMeasurable = measurable4;
        }
        Iterator it2 = list2.iterator();
        float f2 = flowMeasurePolicy.mainAxisSpacing;
        float f3 = flowMeasurePolicy.crossAxisArrangementSpacing;
        long jM119constructorimpl2 = OrientationIndependentConstraints.m119constructorimpl(j, layoutOrientation);
        FlowLayoutOverflowState flowLayoutOverflowState2 = flowMeasurePolicy.overflow;
        MutableVector mutableVector = new MutableVector(0, new MeasureResult[16]);
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(jM119constructorimpl2);
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(jM119constructorimpl2);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(jM119constructorimpl2);
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(measureScope.mo58toPx0680j_4(f2));
        int iCeil2 = (int) Math.ceil(measureScope.mo58toPx0680j_4(f3));
        long jConstraints = ConstraintsKt.Constraints(0, iM726getMaxWidthimpl, 0, iM725getMaxHeightimpl);
        FlowMeasurePolicy flowMeasurePolicy2 = flowMeasurePolicy;
        long jM121toBoxConstraintsOenEA2s2 = OrientationIndependentConstraints.m121toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m726getMaxWidthimpl(jConstraints), (10 & 4) != 0 ? Constraints.m727getMinHeightimpl(jConstraints) : 0, Constraints.m725getMaxHeightimpl(jConstraints)), layoutOrientation);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (it2.hasNext()) {
            try {
                measurable = (Measurable) it2.next();
            } catch (IndexOutOfBoundsException unused) {
                measurable = null;
            }
        } else {
            measurable = null;
        }
        if (measurable != null) {
            if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable)) == f) {
                RowColumnImplKt.getRowColumnParentData(measurable);
                Placeable placeableMo549measureBRTryo03 = measurable.mo549measureBRTryo0(jM121toBoxConstraintsOenEA2s2);
                ref$ObjectRef.element = placeableMo549measureBRTryo03;
                it = it2;
                jM4constructorimpl2 = IntIntPair.m4constructorimpl(placeableMo549measureBRTryo03.getMeasuredWidth(), placeableMo549measureBRTryo03.getMeasuredHeight());
            } else {
                it = it2;
                int iMinIntrinsicWidth = measurable.minIntrinsicWidth(Integer.MAX_VALUE);
                jM4constructorimpl2 = IntIntPair.m4constructorimpl(iMinIntrinsicWidth, measurable.minIntrinsicHeight(iMinIntrinsicWidth));
            }
            intIntPairM3boximpl = IntIntPair.m3boximpl(jM4constructorimpl2);
        } else {
            it = it2;
            intIntPairM3boximpl = null;
        }
        Measurable measurable5 = measurable;
        Integer numValueOf = intIntPairM3boximpl != null ? Integer.valueOf((int) (intIntPairM3boximpl.packedValue >> 32)) : null;
        Integer numValueOf2 = intIntPairM3boximpl != null ? Integer.valueOf((int) (intIntPairM3boximpl.packedValue & 4294967295L)) : null;
        MutableIntList mutableIntList = new MutableIntList();
        MutableIntList mutableIntList2 = new MutableIntList();
        MutableIntSet mutableIntSet = new MutableIntSet();
        IntIntPair intIntPair2 = intIntPairM3boximpl;
        ArrayList arrayList2 = arrayList;
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(flowLayoutOverflowState2, jM119constructorimpl2, iCeil, iCeil2);
        FlowLayoutBuildingBlocks.WrapInfo wrapInfoM109getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m109getWrapInfoOpUlnko(it.hasNext(), 0, IntIntPair.m4constructorimpl(iM726getMaxWidthimpl, iM725getMaxHeightimpl), intIntPair2, 0, 0, 0, false, false);
        Integer num = numValueOf2;
        if (wrapInfoM109getWrapInfoOpUlnko.isLastItemInContainer) {
            wrapInfo = wrapInfoM109getWrapInfoOpUlnko;
            wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfo, intIntPair2 != null ? z : false, -1, 0, iM726getMaxWidthimpl, 0);
        } else {
            wrapInfo = wrapInfoM109getWrapInfoOpUlnko;
            wrapEllipsisInfo = null;
        }
        Integer num2 = numValueOf;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2 = wrapEllipsisInfo;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo3 = wrapInfo;
        Integer num3 = num2;
        Integer num4 = num;
        int i3 = iM726getMaxWidthimpl;
        Measurable measurable6 = measurable5;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = iM725getMaxHeightimpl;
        int i10 = 0;
        while (!wrapInfo3.isLastItemInContainer && measurable6 != null) {
            num3.getClass();
            int iIntValue = num3.intValue();
            num4.getClass();
            int iIntValue2 = num4.intValue();
            MutableIntSet mutableIntSet2 = mutableIntSet;
            int i11 = i5 + iIntValue;
            int iMax = Math.max(i10, iIntValue2);
            int i12 = i3 - iIntValue;
            int i13 = i4 + 1;
            flowLayoutOverflowState2.getClass();
            arrayList2.add(measurable6);
            mutableIntObjectMapMutableIntObjectMapOf.set(i4, ref$ObjectRef.element);
            measurable6.getParentData();
            int i14 = i13 - i6;
            if (it.hasNext()) {
                try {
                    measurable2 = (Measurable) it.next();
                } catch (IndexOutOfBoundsException unused2) {
                    measurable2 = null;
                }
            } else {
                measurable2 = null;
            }
            ref$ObjectRef.element = null;
            if (measurable2 != null) {
                if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable2)) == f) {
                    RowColumnImplKt.getRowColumnParentData(measurable2);
                    Placeable placeableMo549measureBRTryo04 = measurable2.mo549measureBRTryo0(jM121toBoxConstraintsOenEA2s2);
                    ref$ObjectRef.element = placeableMo549measureBRTryo04;
                    j2 = jM121toBoxConstraintsOenEA2s2;
                    jM4constructorimpl = IntIntPair.m4constructorimpl(placeableMo549measureBRTryo04.getMeasuredWidth(), placeableMo549measureBRTryo04.getMeasuredHeight());
                } else {
                    j2 = jM121toBoxConstraintsOenEA2s2;
                    int iMinIntrinsicWidth2 = measurable2.minIntrinsicWidth(Integer.MAX_VALUE);
                    jM4constructorimpl = IntIntPair.m4constructorimpl(iMinIntrinsicWidth2, measurable2.minIntrinsicHeight(iMinIntrinsicWidth2));
                }
                intIntPairM3boximpl2 = IntIntPair.m3boximpl(jM4constructorimpl);
            } else {
                j2 = jM121toBoxConstraintsOenEA2s2;
                intIntPairM3boximpl2 = null;
            }
            Measurable measurable7 = measurable2;
            Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
            Integer numValueOf3 = intIntPairM3boximpl2 != null ? Integer.valueOf(((int) (intIntPairM3boximpl2.packedValue >> 32)) + iCeil) : null;
            Integer numValueOf4 = intIntPairM3boximpl2 != null ? Integer.valueOf((int) (intIntPairM3boximpl2.packedValue & 4294967295L)) : null;
            boolean zHasNext = it.hasNext();
            int i15 = i7;
            long jM4constructorimpl3 = IntIntPair.m4constructorimpl(i12, i9);
            if (intIntPairM3boximpl2 == null) {
                intIntPair = intIntPairM3boximpl2;
                intIntPairM3boximpl3 = null;
            } else {
                numValueOf3.getClass();
                int iIntValue3 = numValueOf3.intValue();
                numValueOf4.getClass();
                intIntPair = intIntPairM3boximpl2;
                intIntPairM3boximpl3 = IntIntPair.m3boximpl(IntIntPair.m4constructorimpl(iIntValue3, numValueOf4.intValue()));
            }
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM109getWrapInfoOpUlnko2 = flowLayoutBuildingBlocks.m109getWrapInfoOpUlnko(zHasNext, i14, jM4constructorimpl3, intIntPairM3boximpl3, i15, i8, iMax, false, false);
            int i16 = iMax;
            if (wrapInfoM109getWrapInfoOpUlnko2.isLastItemInLine) {
                int iMin = Math.min(Math.max(iM728getMinWidthimpl, i11), iM726getMaxWidthimpl);
                int i17 = i8 + i16;
                wrapInfo2 = wrapInfoM109getWrapInfoOpUlnko2;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfo2, intIntPair != null ? z : false, i15, i17, i12, i14);
                mutableIntList2.add(i16);
                i9 = (iM725getMaxHeightimpl - i17) - iCeil2;
                mutableIntList.add(i13);
                i7 = i15 + 1;
                i8 = i17 + iCeil2;
                wrapEllipsisInfo2 = wrapEllipsisInfo3;
                iM728getMinWidthimpl = iMin;
                numValueOf3 = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - iCeil) : null;
                i2 = iM726getMaxWidthimpl;
                i6 = i13;
                i16 = 0;
                i11 = 0;
            } else {
                wrapInfo2 = wrapInfoM109getWrapInfoOpUlnko2;
                i2 = i12;
                i7 = i15;
            }
            jM121toBoxConstraintsOenEA2s2 = j2;
            wrapInfo3 = wrapInfo2;
            i5 = i11;
            num3 = numValueOf3;
            mutableIntSet = mutableIntSet2;
            num4 = numValueOf4;
            i4 = i13;
            measurable6 = measurable7;
            i10 = i16;
            ref$ObjectRef = ref$ObjectRef2;
            i3 = i2;
        }
        MutableIntSet mutableIntSet3 = mutableIntSet;
        if (wrapEllipsisInfo2 != null) {
            long j3 = wrapEllipsisInfo2.ellipsisSize;
            arrayList2.add(wrapEllipsisInfo2.ellipsis);
            mutableIntObjectMapMutableIntObjectMapOf.set(arrayList2.size() - 1, wrapEllipsisInfo2.placeable);
            int i18 = mutableIntList._size - 1;
            if (wrapEllipsisInfo2.placeEllipsisOnLastContentLine) {
                mutableIntList2.set(i18, Math.max(mutableIntList2.get(i18), (int) (j3 & 4294967295L)));
                mutableIntList.set(i18, mutableIntList.last() + 1);
            } else {
                mutableIntList2.add((int) (j3 & 4294967295L));
                mutableIntList.add(mutableIntList.last() + 1);
            }
        }
        int size = arrayList2.size();
        Placeable[] placeableArr = new Placeable[size];
        for (int i19 = 0; i19 < size; i19++) {
            placeableArr[i19] = mutableIntObjectMapMutableIntObjectMapOf.get(i19);
        }
        int i20 = mutableIntList._size;
        int[] iArr = new int[i20];
        int[] iArr2 = new int[i20];
        int[] iArr3 = mutableIntList.content;
        int iMax2 = iM728getMinWidthimpl;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i22 < i20) {
            int i24 = iArr3[i22];
            int iM725getMaxHeightimpl2 = mutableIntList2.get(i22);
            MutableIntSet mutableIntSet4 = mutableIntSet3;
            if (mutableIntSet4.contains(i22)) {
                c = 65535;
            } else {
                c = 65535;
                iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(jConstraints) == Integer.MAX_VALUE ? Integer.MAX_VALUE : Constraints.m725getMaxHeightimpl(jConstraints) - i23;
            }
            ArrayList arrayList3 = arrayList2;
            MutableIntList mutableIntList3 = mutableIntList2;
            int i25 = i21;
            FlowMeasurePolicy flowMeasurePolicy3 = flowMeasurePolicy2;
            MeasureResult measureResultMeasure = RowColumnMeasurePolicyKt.measure(flowMeasurePolicy3, iMax2, Constraints.m727getMinHeightimpl(jConstraints), Constraints.m726getMaxWidthimpl(jConstraints), iM725getMaxHeightimpl2, iCeil, measureScope, arrayList3, placeableArr, i25, i24, iArr, i22);
            int width = measureResultMeasure.getWidth();
            int height = measureResultMeasure.getHeight();
            iArr2[i22] = height;
            i23 += height;
            iMax2 = Math.max(iMax2, width);
            mutableVector.add(measureResultMeasure);
            i22++;
            flowMeasurePolicy2 = flowMeasurePolicy3;
            arrayList2 = arrayList3;
            i21 = i24;
            mutableIntList2 = mutableIntList3;
            mutableIntSet3 = mutableIntSet4;
        }
        FlowMeasurePolicy flowMeasurePolicy4 = flowMeasurePolicy2;
        if (mutableVector.size == 0) {
            i = 0;
            i23 = 0;
        } else {
            i = iMax2;
        }
        Arrangement.Vertical vertical = flowMeasurePolicy4.verticalArrangement;
        int iMo52roundToPx0680j_4 = ((mutableVector.size - 1) * measureScope.mo52roundToPx0680j_4(vertical.mo99getSpacingD9Ej5fM())) + i23;
        int iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(jM119constructorimpl2);
        int iM725getMaxHeightimpl3 = Constraints.m725getMaxHeightimpl(jM119constructorimpl2);
        if (iMo52roundToPx0680j_4 < iM727getMinHeightimpl) {
            iMo52roundToPx0680j_4 = iM727getMinHeightimpl;
        }
        int i26 = iMo52roundToPx0680j_4 > iM725getMaxHeightimpl3 ? iM725getMaxHeightimpl3 : iMo52roundToPx0680j_4;
        vertical.arrange(measureScope, i26, iArr2, iArr);
        int iM728getMinWidthimpl2 = Constraints.m728getMinWidthimpl(jM119constructorimpl2);
        int iM726getMaxWidthimpl2 = Constraints.m726getMaxWidthimpl(jM119constructorimpl2);
        if (i < iM728getMinWidthimpl2) {
            i = iM728getMinWidthimpl2;
        }
        int i27 = i > iM726getMaxWidthimpl2 ? iM726getMaxWidthimpl2 : i;
        FlowLayoutKt$$ExternalSyntheticLambda3 flowLayoutKt$$ExternalSyntheticLambda3 = new FlowLayoutKt$$ExternalSyntheticLambda3();
        flowLayoutKt$$ExternalSyntheticLambda3.f$0 = mutableVector;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i27, i26, null, flowLayoutKt$$ExternalSyntheticLambda3, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        FlowMeasurePolicy flowMeasurePolicy = this.measurePolicy;
        List childrenOfVirtualChildren = MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(intrinsicMeasureScope);
        float f = flowMeasurePolicy.crossAxisArrangementSpacing;
        float f2 = flowMeasurePolicy.mainAxisSpacing;
        FlowLayoutOverflowState flowLayoutOverflowState = flowMeasurePolicy.overflow;
        List list2 = (List) CollectionsKt.getOrNull(1, childrenOfVirtualChildren);
        Measurable measurable = list2 != null ? (Measurable) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.getOrNull(2, childrenOfVirtualChildren);
        flowLayoutOverflowState.m111setOverflowMeasurableshBUhpc$foundation_layout(measurable, list3 != null ? (Measurable) CollectionsKt.firstOrNull(list3) : null, ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(childrenOfVirtualChildren);
        if (list4 == null) {
            list4 = EmptyList.INSTANCE;
        }
        return flowMeasurePolicy.intrinsicCrossAxisSize(list4, i, intrinsicMeasureScope.mo52roundToPx0680j_4(f2), intrinsicMeasureScope.mo52roundToPx0680j_4(f), flowMeasurePolicy.overflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x025c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r34, java.util.List r35, int r36) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.MultiContentMeasurePolicyImpl.minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope, java.util.List, int):int");
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.measurePolicy + ')';
    }
}
