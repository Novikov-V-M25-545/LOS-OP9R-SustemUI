package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HideTextIfDoesNotFitNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ HideTextIfDoesNotFitNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Placeable.PlacementScope.placeRelative$default(placementScope, this.f$0, placementScope.mo52roundToPx0680j_4(this.f$1.startPadding), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
