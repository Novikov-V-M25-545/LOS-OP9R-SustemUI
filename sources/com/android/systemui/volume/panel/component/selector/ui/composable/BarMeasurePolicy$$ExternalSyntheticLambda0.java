package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BarMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable placeable2 = this.f$1;
        Placeable placeable3 = this.f$2;
        Placeable placeable4 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.placeRelative(placeable, 0, 0, RadioButtonBarComponent.ButtonsBackground.getZIndex());
        placementScope.placeRelative(placeable2, 0, 0, RadioButtonBarComponent.Indicator.getZIndex());
        placementScope.placeRelative(placeable3, 0, 0, RadioButtonBarComponent.Buttons.getZIndex());
        placementScope.placeRelative(placeable4, 0, placeable.height, RadioButtonBarComponent.Labels.getZIndex());
        return Unit.INSTANCE;
    }
}
