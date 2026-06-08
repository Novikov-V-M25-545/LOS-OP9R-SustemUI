package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PaddingNode extends Modifier.Node implements LayoutModifierNode {
    public float bottom;
    public float end;
    public boolean rtlAware;
    public float start;
    public float top;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(this.end) + measureScope.mo52roundToPx0680j_4(this.start);
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(this.bottom) + measureScope.mo52roundToPx0680j_4(this.top);
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(-iMo52roundToPx0680j_4, -iMo52roundToPx0680j_42, j));
        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(placeableMo549measureBRTryo0.width + iMo52roundToPx0680j_4, j);
        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(placeableMo549measureBRTryo0.height + iMo52roundToPx0680j_42, j);
        PaddingNode$$ExternalSyntheticLambda0 paddingNode$$ExternalSyntheticLambda0 = new PaddingNode$$ExternalSyntheticLambda0();
        paddingNode$$ExternalSyntheticLambda0.f$0 = this;
        paddingNode$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM735constrainWidthK40F9xA, iM734constrainHeightK40F9xA, null, paddingNode$$ExternalSyntheticLambda0, 4, null);
    }
}
