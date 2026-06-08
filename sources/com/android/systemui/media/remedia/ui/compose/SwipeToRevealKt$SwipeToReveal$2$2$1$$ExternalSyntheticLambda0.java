package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        boolean z = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            placementScope.place(placeable, z ? 0 : ((int) (coordinates.mo551getSizeYbymL2g() >> 32)) - placeable.getMeasuredWidth(), 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
