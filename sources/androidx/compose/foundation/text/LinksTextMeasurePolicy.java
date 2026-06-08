package androidx.compose.foundation.text;

import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LinksTextMeasurePolicy implements MeasurePolicy {
    public Function0 shouldMeasureLinks;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        LinksTextMeasurePolicy$$ExternalSyntheticLambda0 linksTextMeasurePolicy$$ExternalSyntheticLambda0 = new LinksTextMeasurePolicy$$ExternalSyntheticLambda0();
        linksTextMeasurePolicy$$ExternalSyntheticLambda0.f$0 = list;
        linksTextMeasurePolicy$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, linksTextMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }
}
