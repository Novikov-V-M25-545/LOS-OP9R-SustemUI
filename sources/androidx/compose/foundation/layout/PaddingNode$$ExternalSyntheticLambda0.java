package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PaddingNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PaddingNode f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaddingNode paddingNode = this.f$0;
        Placeable placeable = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (paddingNode.rtlAware) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, placementScope.mo52roundToPx0680j_4(paddingNode.start), placementScope.mo52roundToPx0680j_4(paddingNode.top), 0.0f, 4, null);
        } else {
            placementScope.place(placeable, placementScope.mo52roundToPx0680j_4(paddingNode.start), placementScope.mo52roundToPx0680j_4(paddingNode.top), 0.0f);
        }
        return Unit.INSTANCE;
    }
}
