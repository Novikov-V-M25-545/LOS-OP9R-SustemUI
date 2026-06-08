package androidx.compose.foundation;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollNode f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Placeable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScrollNode scrollNode = this.f$0;
        int i = this.f$1;
        Placeable placeable = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int intValue = scrollNode.state.value$delegate.getIntValue();
        if (intValue < 0) {
            intValue = 0;
        }
        if (intValue <= i) {
            i = intValue;
        }
        int i2 = -i;
        boolean z = scrollNode.isVertical;
        int i3 = z ? 0 : i2;
        int i4 = z ? i2 : 0;
        placementScope.motionFrameOfReferencePlacement = true;
        Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable, i3, i4, 0.0f, (Function1) null, 12, (Object) null);
        placementScope.motionFrameOfReferencePlacement = false;
        return Unit.INSTANCE;
    }
}
