package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContent$Content$1$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ IntRect f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        IntRect intRect = this.f$2;
        Placeable placeable2 = this.f$3;
        Placeable placeable3 = this.f$4;
        long j = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, 0, i, 0.0f);
        if (intRect != null) {
            placeable2.getClass();
            placementScope.place(placeable2, intRect.left, intRect.top, 0.0f);
        }
        if (placeable3 != null) {
            placementScope.place(placeable3, 0, Constraints.m725getMaxHeightimpl(j) - placeable3.height, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
