package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextMeasurePolicy implements MeasurePolicy {
    public Function0 placements;
    public Function0 shouldMeasureLinks;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        ArrayList arrayList3 = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (!(((Measurable) obj).getParentData() instanceof TextRangeLayoutModifier)) {
                arrayList3.add(obj);
            }
        }
        List list2 = (List) this.placements.invoke();
        if (list2 != null) {
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size2 = list2.size();
            int i2 = 0;
            while (i2 < size2) {
                Rect rect = (Rect) list2.get(i2);
                if (rect != null) {
                    float f = rect.top;
                    arrayList2 = arrayList4;
                    pair = new Pair(((Measurable) arrayList3.get(i2)).mo549measureBRTryo0(ConstraintsKt.Constraints$default(0, (int) Math.floor(rect.right - r11), 0, (int) Math.floor(rect.bottom - f), 5)), IntOffset.m748boximpl((((long) Math.round(rect.left)) << 32) | (((long) Math.round(f)) & 4294967295L)));
                } else {
                    arrayList2 = arrayList4;
                    pair = null;
                }
                ArrayList arrayList5 = arrayList2;
                if (pair != null) {
                    arrayList5.add(pair);
                }
                i2++;
                arrayList4 = arrayList5;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        ArrayList arrayList6 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Object obj2 = list.get(i3);
            if (((Measurable) obj2).getParentData() instanceof TextRangeLayoutModifier) {
                arrayList6.add(obj2);
            }
        }
        List listAccess$measureWithTextRangeMeasureConstraints = BasicTextKt.access$measureWithTextRangeMeasureConstraints(arrayList6, this.shouldMeasureLinks);
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        TextMeasurePolicy$$ExternalSyntheticLambda0 textMeasurePolicy$$ExternalSyntheticLambda0 = new TextMeasurePolicy$$ExternalSyntheticLambda0();
        textMeasurePolicy$$ExternalSyntheticLambda0.f$0 = arrayList;
        textMeasurePolicy$$ExternalSyntheticLambda0.f$1 = listAccess$measureWithTextRangeMeasureConstraints;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, textMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }
}
