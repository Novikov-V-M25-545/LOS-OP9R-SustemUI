package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThumbNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ ThumbNode f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        ThumbNode thumbNode = this.f$1;
        float fFloatValue = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Animatable animatable = thumbNode.offsetAnim;
        if (animatable != null) {
            fFloatValue = ((Number) animatable.internalState.value$delegate.getValue()).floatValue();
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (int) fFloatValue, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
