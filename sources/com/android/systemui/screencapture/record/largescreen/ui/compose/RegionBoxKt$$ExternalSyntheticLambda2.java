package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.f$0, MathKt.roundToInt(this.f$1), MathKt.roundToInt(this.f$2), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
