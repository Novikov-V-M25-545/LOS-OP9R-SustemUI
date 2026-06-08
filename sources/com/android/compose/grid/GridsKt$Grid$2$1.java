package com.android.compose.grid;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridsKt$Grid$2$1 implements MeasurePolicy {
    public /* synthetic */ float $horizontalSpacing;
    public /* synthetic */ int $primarySpaces;
    public /* synthetic */ GridsKt$Grid$sizeCache$1$1 $sizeCache;
    public /* synthetic */ float $verticalSpacing;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        float f = this.$verticalSpacing;
        float f2 = this.$horizontalSpacing;
        int i = this.$primarySpaces;
        GridsKt$Grid$sizeCache$1$1 gridsKt$Grid$sizeCache$1$1 = this.$sizeCache;
        int size = list.size();
        int iCeil = (int) Math.ceil(size / i);
        if (gridsKt$Grid$sizeCache$1$1.rowHeights.length != iCeil) {
            int[] iArr = new int[iCeil];
            for (int i2 = 0; i2 < iCeil; i2++) {
                iArr[i2] = 0;
            }
            gridsKt$Grid$sizeCache$1$1.rowHeights = iArr;
        } else {
            for (int i3 = 0; i3 < iCeil; i3++) {
                gridsKt$Grid$sizeCache$1$1.rowHeights[i3] = 0;
            }
        }
        if (gridsKt$Grid$sizeCache$1$1.columnWidths.length != i) {
            int[] iArr2 = new int[i];
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = 0;
            }
            gridsKt$Grid$sizeCache$1$1.columnWidths = iArr2;
        } else {
            for (int i5 = 0; i5 < i; i5++) {
                gridsKt$Grid$sizeCache$1$1.columnWidths[i5] = 0;
            }
        }
        int iRoundToInt = MathKt.roundToInt(measureScope.mo58toPx0680j_4(f2) * (i - 1));
        int iRoundToInt2 = MathKt.roundToInt(measureScope.mo58toPx0680j_4(f) * (iCeil - 1));
        long jConstraints$default = ConstraintsKt.Constraints$default(0, Constraints.m726getMaxWidthimpl(j) != Integer.MAX_VALUE ? (Constraints.m726getMaxWidthimpl(j) - iRoundToInt) / i : Integer.MAX_VALUE, 0, Constraints.m725getMaxHeightimpl(j) != Integer.MAX_VALUE ? (Constraints.m725getMaxHeightimpl(j) - iRoundToInt2) / iCeil : Integer.MAX_VALUE, 5);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size2 = list.size();
        int i6 = 0;
        while (i6 < size2) {
            int i7 = i6 % i;
            int i8 = i6 / i;
            Placeable placeableMo549measureBRTryo0 = ((Measurable) list.get(i6)).mo549measureBRTryo0(jConstraints$default);
            int i9 = iRoundToInt;
            int[] iArr3 = gridsKt$Grid$sizeCache$1$1.rowHeights;
            iArr3[i8] = Math.max(iArr3[i8], placeableMo549measureBRTryo0.height);
            int[] iArr4 = gridsKt$Grid$sizeCache$1$1.columnWidths;
            iArr4[i7] = Math.max(iArr4[i7], placeableMo549measureBRTryo0.width);
            listBuilderCreateListBuilder.add(placeableMo549measureBRTryo0);
            i6++;
            iRoundToInt = i9;
        }
        int i10 = iRoundToInt;
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        int length = gridsKt$Grid$sizeCache$1$1.columnWidths.length;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += gridsKt$Grid$sizeCache$1$1.columnWidths[i11];
        }
        int length2 = gridsKt$Grid$sizeCache$1$1.rowHeights.length;
        for (int i12 = 0; i12 < length2; i12++) {
            iRoundToInt2 += gridsKt$Grid$sizeCache$1$1.rowHeights[i12];
        }
        GridsKt$Grid$2$1$$ExternalSyntheticLambda0 gridsKt$Grid$2$1$$ExternalSyntheticLambda0 = new GridsKt$Grid$2$1$$ExternalSyntheticLambda0();
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$0 = iCeil;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$1 = i;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$2 = f;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$3 = size;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$4 = listBuilderBuild;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$5 = f2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i10, iRoundToInt2, null, gridsKt$Grid$2$1$$ExternalSyntheticLambda0, 4, null);
    }
}
