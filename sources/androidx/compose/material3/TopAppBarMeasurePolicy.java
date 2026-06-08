package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TopAppBarMeasurePolicy implements MeasurePolicy {
    public float height;
    public FloatProducer scrolledOffset;
    public Alignment.Horizontal titleHorizontalAlignment;
    public Arrangement.Vertical titleVerticalArrangement;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Integer numValueOf;
        int iMo52roundToPx0680j_4 = intrinsicMeasureScope.mo52roundToPx0680j_4(this.height);
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((Measurable) list.get(0)).maxIntrinsicHeight(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((Measurable) list.get(i2)).maxIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(iMo52roundToPx0680j_4, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        int size = list.size();
        int iMaxIntrinsicWidth = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iMaxIntrinsicWidth += ((Measurable) list.get(i2)).maxIntrinsicWidth(i);
        }
        return iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iM726getMaxWidthimpl;
        MeasureScope measureScope2 = measureScope;
        int size = list.size();
        int i = 0;
        while (i < size) {
            Measurable measurable = (Measurable) list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "navigationIcon")) {
                Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "actionIcons")) {
                        Placeable placeableMo549measureBRTryo02 = measurable2.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                        if (Constraints.m726getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                            iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
                        } else {
                            iM726getMaxWidthimpl = (Constraints.m726getMaxWidthimpl(j) - placeableMo549measureBRTryo0.width) - placeableMo549measureBRTryo02.width;
                            if (iM726getMaxWidthimpl < 0) {
                                iM726getMaxWidthimpl = 0;
                            }
                        }
                        int i3 = iM726getMaxWidthimpl;
                        int size3 = list.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Measurable measurable3 = (Measurable) list.get(i4);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "title")) {
                                Placeable placeableMo549measureBRTryo03 = measurable3.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, i3, 0, 0, 12, null));
                                HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.LastBaseline;
                                if (placeableMo549measureBRTryo03.get(horizontalAlignmentLine) != Integer.MIN_VALUE) {
                                    placeableMo549measureBRTryo03.get(horizontalAlignmentLine);
                                }
                                float fInvoke = this.scrolledOffset.invoke();
                                int iRoundToInt = Float.isNaN(fInvoke) ? 0 : MathKt.roundToInt(fInvoke);
                                int iMax = Math.max(measureScope2.mo52roundToPx0680j_4(this.height), placeableMo549measureBRTryo03.height);
                                if (Constraints.m725getMaxHeightimpl(j) != Integer.MAX_VALUE) {
                                    int i5 = iMax + iRoundToInt;
                                    iMax = i5 >= 0 ? i5 : 0;
                                }
                                int iM726getMaxWidthimpl2 = Constraints.m726getMaxWidthimpl(j);
                                TopAppBarMeasurePolicy$$ExternalSyntheticLambda0 topAppBarMeasurePolicy$$ExternalSyntheticLambda0 = new TopAppBarMeasurePolicy$$ExternalSyntheticLambda0();
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$1 = iMax;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo03;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$3 = placeableMo549measureBRTryo02;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$4 = j;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$5 = measureScope2;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$6 = this;
                                VarHandle.storeStoreFence();
                                return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl2, iMax, null, topAppBarMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
                            }
                            i4++;
                            measureScope2 = measureScope;
                        }
                        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                    i2++;
                    measureScope2 = measureScope;
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i++;
            measureScope2 = measureScope;
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Integer numValueOf;
        int iMo52roundToPx0680j_4 = intrinsicMeasureScope.mo52roundToPx0680j_4(this.height);
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((Measurable) list.get(0)).minIntrinsicHeight(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((Measurable) list.get(i2)).minIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(iMo52roundToPx0680j_4, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        int size = list.size();
        int iMinIntrinsicWidth = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iMinIntrinsicWidth += ((Measurable) list.get(i2)).minIntrinsicWidth(i);
        }
        return iMinIntrinsicWidth;
    }
}
