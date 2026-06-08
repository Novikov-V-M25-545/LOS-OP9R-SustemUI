package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Ref$IntRef f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Placeable placeable2 = this.f$3;
        int i3 = this.f$4;
        Ref$IntRef ref$IntRef = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i, i2, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i3, ref$IntRef.element, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
