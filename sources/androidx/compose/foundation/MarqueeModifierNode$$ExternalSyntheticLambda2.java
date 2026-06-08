package androidx.compose.foundation;

import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MarqueeModifierNode$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ MarqueeSpacing$Companion$$ExternalSyntheticLambda0 f$0;
    public /* synthetic */ MarqueeModifierNode f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = this.f$0;
        MarqueeModifierNode marqueeModifierNode = this.f$1;
        Density density = DelegatableNodeKt.requireLayoutNode(marqueeModifierNode).density;
        marqueeModifierNode.contentWidth$delegate.getIntValue();
        int intValue = marqueeModifierNode.containerWidth$delegate.getIntValue();
        marqueeSpacing$Companion$$ExternalSyntheticLambda0.getClass();
        return Integer.valueOf(MathKt.roundToInt(0.33333334f * intValue));
    }
}
