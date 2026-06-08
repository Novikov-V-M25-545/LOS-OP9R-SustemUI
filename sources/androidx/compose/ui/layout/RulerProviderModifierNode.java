package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.TraversableNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RulerProviderModifierNode extends Modifier.Node implements LayoutModifierNode, TraversableNode {
    public InsetsListener insetsListener;
    public int previousGeneration;
    public Function1 rulerLambda;

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo549measureBRTryo0.width, placeableMo549measureBRTryo0.height, null, this.rulerLambda, new Function1() { // from class: androidx.compose.ui.layout.RulerProviderModifierNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Placeable.PlacementScope) obj).place(placeableMo549measureBRTryo0, 0, 0, 0.0f);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }
}
