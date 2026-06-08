package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideTextIfDoesNotFitNode extends Modifier.Node implements LayoutModifierNode {
    public float endPadding;
    public float maxTextWidth;
    public float startPadding;
    public String text;
    public TextMeasurer textMeasurer;
    public TextStyle textStyle;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float fM739constructorimpl = Dp.m739constructorimpl(this.startPadding + this.endPadding);
        int iMin = Math.min(measureScope.mo52roundToPx0680j_4(this.maxTextWidth), Constraints.m726getMaxWidthimpl(j) - measureScope.mo52roundToPx0680j_4(fM739constructorimpl));
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
        int i = iMin < iM728getMinWidthimpl ? iM728getMinWidthimpl : iMin;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, i, 0, 0, 13, null));
        if (((int) (TextMeasurer.m671measurewNUYSr0$default(this.textMeasurer, this.text, this.textStyle, 1012).size >> 32)) > i) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        int i2 = placeableMo549measureBRTryo0.height;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(fM739constructorimpl) + placeableMo549measureBRTryo0.width;
        HideTextIfDoesNotFitNode$$ExternalSyntheticLambda0 hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0 = new HideTextIfDoesNotFitNode$$ExternalSyntheticLambda0();
        hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMo52roundToPx0680j_4, i2, null, hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0, 4, null);
    }
}
