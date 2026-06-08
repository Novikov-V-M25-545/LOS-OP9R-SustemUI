package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable placeable2 = this.f$1;
        Placeable placeable3 = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0, 0.0f, 4, null);
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, 0, 0, 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
