package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    public PaddingValues paddingValues;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float fMo113calculateLeftPaddingu2uoSUM = this.paddingValues.mo113calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection());
        float fMo115calculateTopPaddingD9Ej5fM = this.paddingValues.mo115calculateTopPaddingD9Ej5fM();
        float fMo114calculateRightPaddingu2uoSUM = this.paddingValues.mo114calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection());
        float fMo112calculateBottomPaddingD9Ej5fM = this.paddingValues.mo112calculateBottomPaddingD9Ej5fM();
        float f = 0;
        if (!((Float.compare(fMo112calculateBottomPaddingD9Ej5fM, Dp.m739constructorimpl(f)) >= 0) & (Float.compare(fMo113calculateLeftPaddingu2uoSUM, Dp.m739constructorimpl(f)) >= 0) & (Float.compare(fMo115calculateTopPaddingD9Ej5fM, Dp.m739constructorimpl(f)) >= 0) & (Float.compare(fMo114calculateRightPaddingu2uoSUM, Dp.m739constructorimpl(f)) >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("Padding must be non-negative");
        }
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(fMo113calculateLeftPaddingu2uoSUM);
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(fMo114calculateRightPaddingu2uoSUM) + iMo52roundToPx0680j_4;
        int iMo52roundToPx0680j_43 = measureScope.mo52roundToPx0680j_4(fMo115calculateTopPaddingD9Ej5fM);
        int iMo52roundToPx0680j_44 = measureScope.mo52roundToPx0680j_4(fMo112calculateBottomPaddingD9Ej5fM) + iMo52roundToPx0680j_43;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(-iMo52roundToPx0680j_42, -iMo52roundToPx0680j_44, j));
        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(placeableMo549measureBRTryo0.width + iMo52roundToPx0680j_42, j);
        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(placeableMo549measureBRTryo0.height + iMo52roundToPx0680j_44, j);
        PaddingValuesModifier$$ExternalSyntheticLambda0 paddingValuesModifier$$ExternalSyntheticLambda0 = new PaddingValuesModifier$$ExternalSyntheticLambda0();
        paddingValuesModifier$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        paddingValuesModifier$$ExternalSyntheticLambda0.f$1 = iMo52roundToPx0680j_4;
        paddingValuesModifier$$ExternalSyntheticLambda0.f$2 = iMo52roundToPx0680j_43;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM735constrainWidthK40F9xA, iM734constrainHeightK40F9xA, null, paddingValuesModifier$$ExternalSyntheticLambda0, 4, null);
    }
}
