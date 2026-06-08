package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RowColumnMeasurePolicyKt {
    public static final MeasureResult measure(RowColumnMeasurePolicy rowColumnMeasurePolicy, int i, int i2, int i3, int i4, int i5, MeasureScope measureScope, List list, Placeable[] placeableArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        float f;
        long j;
        int i10;
        int i11;
        int i12;
        List list2 = list;
        long j2 = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = i6;
        int iMax = 0;
        int i15 = 0;
        int i16 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i14 < i7) {
            Measurable measurable = (Measurable) list2.get(i14);
            float weight = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable));
            if (weight > 0.0f) {
                f2 += weight;
                i15++;
                j = j2;
                i10 = i14;
            } else {
                int i17 = i3 - i16;
                Placeable placeableMo549measureBRTryo0 = placeableArr[i14];
                j = j2;
                if (placeableMo549measureBRTryo0 == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i10 = i14;
                        i11 = i15;
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i10 = i14;
                        i11 = i15;
                        i12 = i17 < 0 ? 0 : i17;
                    }
                    placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(rowColumnMeasurePolicy.mo107createConstraintsxF2OJ5Q(0, i12, i4, false));
                } else {
                    i10 = i14;
                    i11 = i15;
                }
                Placeable placeable = placeableMo549measureBRTryo0;
                int iMainAxisSize = rowColumnMeasurePolicy.mainAxisSize(placeable);
                int iCrossAxisSize = rowColumnMeasurePolicy.crossAxisSize(placeable);
                iArr2[i10 - i6] = iMainAxisSize;
                int i18 = i17 - iMainAxisSize;
                if (i18 < 0) {
                    i18 = 0;
                }
                iMin = Math.min(i5, i18);
                i16 += iMainAxisSize + iMin;
                iMax = Math.max(iMax, iCrossAxisSize);
                placeableArr[i10] = placeable;
                i15 = i11;
            }
            i14 = i10 + 1;
            j2 = j;
        }
        long j3 = j2;
        int i19 = i15;
        if (i19 == 0) {
            i16 -= iMin;
            i9 = 0;
        } else {
            long j4 = ((long) (i19 - 1)) * j3;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i16)) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            for (int i20 = i6; i20 < i7; i20++) {
                jRound -= (long) Math.round(RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData((Measurable) list2.get(i20))) * f3);
            }
            int i21 = i6;
            int i22 = iMax;
            int i23 = 0;
            while (i21 < i7) {
                if (placeableArr[i21] == null) {
                    Measurable measurable2 = (Measurable) list2.get(i21);
                    f = f3;
                    RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(measurable2);
                    float weight2 = RowColumnImplKt.getWeight(rowColumnParentData);
                    if (weight2 <= 0.0f) {
                        InlineClassHelperKt.throwIllegalStateException("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    long j5 = jRound - ((long) iSignum);
                    int iMax2 = Math.max(0, Math.round(weight2 * f) + iSignum);
                    Placeable placeableMo549measureBRTryo02 = measurable2.mo549measureBRTryo0(rowColumnMeasurePolicy.mo107createConstraintsxF2OJ5Q((!(rowColumnParentData != null ? rowColumnParentData.fill : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int iMainAxisSize2 = rowColumnMeasurePolicy.mainAxisSize(placeableMo549measureBRTryo02);
                    int iCrossAxisSize2 = rowColumnMeasurePolicy.crossAxisSize(placeableMo549measureBRTryo02);
                    iArr2[i21 - i6] = iMainAxisSize2;
                    i23 += iMainAxisSize2;
                    int iMax3 = Math.max(i22, iCrossAxisSize2);
                    placeableArr[i21] = placeableMo549measureBRTryo02;
                    i22 = iMax3;
                    jRound = j5;
                } else {
                    f = f3;
                }
                i21++;
                list2 = list;
                f3 = f;
            }
            i9 = (int) (((long) i23) + j4);
            int i24 = i3 - i16;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i24) {
                i9 = i24;
            }
            iMax = i22;
        }
        int i25 = i9 + i16;
        if (i25 < 0) {
            i25 = 0;
        }
        int iMax4 = Math.max(i25, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr3 = new int[i13];
        rowColumnMeasurePolicy.populateMainAxisPositions(iMax4, iArr2, iArr3, measureScope);
        return rowColumnMeasurePolicy.placeHelper(placeableArr, measureScope, iArr3, iMax4, iMax5, iArr, i8, i6, i7);
    }
}
