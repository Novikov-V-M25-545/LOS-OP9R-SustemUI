package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ BatteryMeasurePolicy f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair pair;
        Pair pair2;
        MeasureScope measureScope = this.f$0;
        Placeable placeable = this.f$1;
        Placeable placeable2 = this.f$2;
        float f = this.f$3;
        Placeable placeable3 = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (measureScope.getLayoutDirection() == LayoutDirection.Rtl) {
            if (placeable != null) {
                pair2 = new Pair(Integer.valueOf(MathKt.roundToInt(placeable.width * 0.8f)), placeable);
            } else if (placeable2 != null) {
                pair2 = new Pair(Integer.valueOf(MathKt.roundToInt(f) + placeable2.width), placeable2);
            } else {
                pair2 = new Pair(0, null);
            }
            int iIntValue = ((Number) pair2.component1()).intValue();
            Placeable placeable4 = (Placeable) pair2.component2();
            placementScope.place(placeable3, iIntValue, 0, 0.0f);
            if (placeable4 != null) {
                placementScope.place(placeable4, 0, MathKt.roundToInt((placeable3.height - placeable4.height) / 2.0f), 0.0f);
            }
        } else {
            placementScope.place(placeable3, 0, 0, 0.0f);
            if (placeable != null) {
                pair = new Pair(Integer.valueOf(MathKt.roundToInt(placeable3.width - (placeable.width * 0.2f))), placeable);
            } else if (placeable2 != null) {
                pair = new Pair(Integer.valueOf(MathKt.roundToInt(f) + placeable3.width), placeable2);
            } else {
                pair = new Pair(0, null);
            }
            int iIntValue2 = ((Number) pair.component1()).intValue();
            Placeable placeable5 = (Placeable) pair.component2();
            if (placeable5 != null) {
                placementScope.place(placeable5, iIntValue2, MathKt.roundToInt((placeable3.height - placeable5.height) / 2.0f), 0.0f);
            }
        }
        return Unit.INSTANCE;
    }
}
