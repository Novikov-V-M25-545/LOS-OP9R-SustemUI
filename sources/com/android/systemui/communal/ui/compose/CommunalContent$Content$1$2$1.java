package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalContent$Content$1$2$1 implements MeasurePolicy {
    public /* synthetic */ boolean $showLockIconAndChargingStatus;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Measurable measurable = (Measurable) list.get(0);
        boolean z = this.$showLockIconAndChargingStatus;
        Measurable measurable2 = z ? (Measurable) list.get(1) : null;
        Measurable measurable3 = z ? (Measurable) list.get(2) : null;
        long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        Placeable placeableMo549measureBRTryo0 = measurable2 != null ? measurable2.mo549measureBRTryo0(jM719copyZbe2FdA$default) : null;
        IntRect intRect = placeableMo549measureBRTryo0 == null ? null : new IntRect(placeableMo549measureBRTryo0.get(LockIconAlignmentLines.Left), placeableMo549measureBRTryo0.get(LockIconAlignmentLines.Top), placeableMo549measureBRTryo0.get(LockIconAlignmentLines.Right), placeableMo549measureBRTryo0.get(LockIconAlignmentLines.Bottom));
        Placeable placeableMo549measureBRTryo02 = measurable3 != null ? measurable3.mo549measureBRTryo0(jM719copyZbe2FdA$default) : null;
        int iM725getMaxHeightimpl = intRect != null ? Constraints.m725getMaxHeightimpl(j) - intRect.top : 0;
        Placeable placeableMo549measureBRTryo03 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(jM719copyZbe2FdA$default, 0, 0, 0, Constraints.m725getMaxHeightimpl(j) - (iM725getMaxHeightimpl * 2), 7, null));
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(j);
        CommunalContent$Content$1$2$1$$ExternalSyntheticLambda0 communalContent$Content$1$2$1$$ExternalSyntheticLambda0 = new CommunalContent$Content$1$2$1$$ExternalSyntheticLambda0();
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo03;
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$1 = iM725getMaxHeightimpl;
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$2 = intRect;
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$3 = placeableMo549measureBRTryo0;
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$4 = placeableMo549measureBRTryo02;
        communalContent$Content$1$2$1$$ExternalSyntheticLambda0.f$5 = j;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl2, null, communalContent$Content$1$2$1$$ExternalSyntheticLambda0, 4, null);
    }
}
