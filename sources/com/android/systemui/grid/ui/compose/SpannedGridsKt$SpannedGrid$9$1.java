package com.android.systemui.grid.ui.compose;

import androidx.collection.IntIntPair;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntProgressionIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpannedGridsKt$SpannedGrid$9$1 implements MeasurePolicy {
    public /* synthetic */ Arrangement.SpacedAligned $crossAxisArrangement;
    public /* synthetic */ float $crossAxisSpacing;
    public /* synthetic */ float $mainAxisSpacing;
    public /* synthetic */ IntIntPair[] $positions;
    public /* synthetic */ int $primarySpaces;
    public /* synthetic */ SpannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 $slotPositionsAndSizesCache;
    public /* synthetic */ List $spans;
    public /* synthetic */ int $totalMainAxisGroups;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int i;
        IntIntPair[] intIntPairArr = this.$positions;
        int i2 = this.$totalMainAxisGroups;
        SpannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 = this.$slotPositionsAndSizesCache;
        if (list.size() != this.$spans.size()) {
            throw new IllegalStateException("Check failed.");
        }
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        if (iM726getMaxWidthimpl == Integer.MAX_VALUE) {
            throw new IllegalStateException("Width must be constrained");
        }
        int length = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.sizes.length;
        int i3 = this.$primarySpaces;
        if (length != i3) {
            spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.sizes = new int[i3];
            spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.positions = new int[i3];
        }
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(this.$crossAxisSpacing);
        int[] iArr = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.sizes;
        if (iArr.length != i3) {
            throw new IllegalStateException("Check failed.");
        }
        int i4 = iM726getMaxWidthimpl - ((i3 - 1) * iMo52roundToPx0680j_4);
        int i5 = i4 / i3;
        int i6 = i4 % i3;
        Iterator it = ArraysKt.getIndices(iArr).iterator();
        while (((IntProgressionIterator) it).hasNext) {
            int iNextInt = ((IntIterator) it).nextInt();
            iArr[iNextInt] = (iNextInt < i6 ? 1 : 0) + i5;
        }
        int[] iArr2 = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.sizes;
        int i7 = iM726getMaxWidthimpl;
        this.$crossAxisArrangement.arrange(measureScope, i7, iArr2, LayoutDirection.Ltr, spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.positions);
        int[] iArr3 = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.positions;
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(this.$mainAxisSpacing);
        int i8 = (i2 - 1) * iMo52roundToPx0680j_42;
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        int iMax = iM725getMaxHeightimpl != Integer.MAX_VALUE ? Math.max(0, (iM725getMaxHeightimpl - i8) / i2) : Integer.MAX_VALUE;
        List list2 = this.$spans;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < size) {
            Measurable measurable = (Measurable) list.get(i9);
            List list3 = list2;
            int iIntValue = ((Number) list2.get(i9)).intValue();
            int i12 = i7;
            long j2 = intIntPairArr[i9].packedValue;
            int i13 = (int) (j2 & 4294967295L);
            if (iIntValue == 1) {
                i = iArr2[i13];
            } else {
                int i14 = (iIntValue + i13) - 1;
                i = (iArr3[i14] + iArr2[i14]) - iArr3[i13];
            }
            if (i < 0) {
                i = 0;
            }
            int[] iArr4 = iArr3;
            Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.Constraints$default(i, i, 0, iMax, 4));
            int iMax2 = placeableMo549measureBRTryo0.height;
            int[] iArr5 = iArr2;
            int i15 = (int) (j2 >> 32);
            if (i15 != i11) {
                i8 += i10;
                i11 = i15;
            } else {
                iMax2 = Math.max(i10, iMax2);
            }
            i10 = iMax2;
            arrayList.add(placeableMo549measureBRTryo0);
            i9++;
            list2 = list3;
            iArr2 = iArr5;
            iArr3 = iArr4;
            i7 = i12;
        }
        SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 = new SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0();
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$0 = arrayList;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$1 = intIntPairArr;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$3 = iMo52roundToPx0680j_42;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$4 = iArr3;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i7, i8 + i10, null, spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0, 4, null);
    }
}
