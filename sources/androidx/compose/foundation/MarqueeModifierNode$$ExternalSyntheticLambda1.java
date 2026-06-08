package androidx.compose.foundation;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MarqueeModifierNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ MarqueeModifierNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        MarqueeModifierNode marqueeModifierNode = this.f$1;
        Placeable.PlacementScope.placeWithLayer$default((Placeable.PlacementScope) obj, placeable, MathKt.roundToInt(marqueeModifierNode.getDirection() * (-((Number) marqueeModifierNode.offset.internalState.value$delegate.getValue()).floatValue())), 0, null, 12);
        return Unit.INSTANCE;
    }
}
