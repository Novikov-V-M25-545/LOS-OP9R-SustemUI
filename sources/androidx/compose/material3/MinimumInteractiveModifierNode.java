package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    public Map alignmentLinesCache;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float f = ((Dp) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize)).value;
        float f2 = 0;
        float fM739constructorimpl = Dp.m739constructorimpl(f2);
        if (f < fM739constructorimpl) {
            f = fM739constructorimpl;
        }
        float fM739constructorimpl2 = Dp.m739constructorimpl(f);
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        boolean z = this.isAttached && !Float.isNaN(fM739constructorimpl2) && Float.compare(fM739constructorimpl2, Dp.m739constructorimpl(f2)) > 0;
        int iMo52roundToPx0680j_4 = !Float.isNaN(fM739constructorimpl2) ? measureScope.mo52roundToPx0680j_4(fM739constructorimpl2) : 0;
        int iMax = z ? Math.max(placeableMo549measureBRTryo0.width, iMo52roundToPx0680j_4) : placeableMo549measureBRTryo0.width;
        int iMax2 = z ? Math.max(placeableMo549measureBRTryo0.height, iMo52roundToPx0680j_4) : placeableMo549measureBRTryo0.height;
        if (z) {
            Map linkedHashMap = this.alignmentLinesCache;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.alignmentLinesCache = linkedHashMap;
            }
            VerticalAlignmentLine verticalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveLeftAlignmentLine;
            int iRound = Math.round((iMo52roundToPx0680j_4 - placeableMo549measureBRTryo0.width) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(verticalAlignmentLine, Integer.valueOf(iRound));
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            int iRound2 = Math.round((iMo52roundToPx0680j_4 - placeableMo549measureBRTryo0.height) / 2.0f);
            linkedHashMap.put(horizontalAlignmentLine, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map mapEmptyMap = this.alignmentLinesCache;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        MinimumInteractiveModifierNode$$ExternalSyntheticLambda0 minimumInteractiveModifierNode$$ExternalSyntheticLambda0 = new MinimumInteractiveModifierNode$$ExternalSyntheticLambda0();
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$0 = iMax;
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$2 = iMax2;
        VarHandle.storeStoreFence();
        return measureScope.layout(iMax, iMax2, mapEmptyMap, minimumInteractiveModifierNode$$ExternalSyntheticLambda0);
    }
}
