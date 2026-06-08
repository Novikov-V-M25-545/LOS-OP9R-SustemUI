package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleHeaderKt$HalfOverlappingReversedRow$1$1 implements MeasurePolicy {
    public static final BundleHeaderKt$HalfOverlappingReversedRow$1$1 INSTANCE = new BundleHeaderKt$HalfOverlappingReversedRow$1$1();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((Measurable) list.get(i2)).mo549measureBRTryo0(j));
        }
        if (arrayList.isEmpty()) {
            return MeasureScope.layout$default(measureScope, Constraints.m728getMinWidthimpl(j), Constraints.m727getMinHeightimpl(j), null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            i3 += ((Placeable) arrayList.get(i4)).width / 2;
        }
        int i5 = (((Placeable) CollectionsKt.first((List) arrayList)).width / 2) + i3;
        if (!arrayList.isEmpty()) {
            int i6 = ((Placeable) arrayList.get(0)).height;
            int i7 = 1;
            int size3 = arrayList.size() - 1;
            if (1 <= size3) {
                while (true) {
                    int i8 = ((Placeable) arrayList.get(i7)).height;
                    if (i8 > i6) {
                        i6 = i8;
                    }
                    if (i7 == size3) {
                        break;
                    }
                    i7++;
                }
            }
            i = i6;
        }
        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(i5, j);
        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(i, j);
        BundleHeaderKt$$ExternalSyntheticLambda3 bundleHeaderKt$$ExternalSyntheticLambda3 = new BundleHeaderKt$$ExternalSyntheticLambda3(2);
        bundleHeaderKt$$ExternalSyntheticLambda3.f$0 = arrayList;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM735constrainWidthK40F9xA, iM734constrainHeightK40F9xA, null, bundleHeaderKt$$ExternalSyntheticLambda3, 4, null);
    }
}
