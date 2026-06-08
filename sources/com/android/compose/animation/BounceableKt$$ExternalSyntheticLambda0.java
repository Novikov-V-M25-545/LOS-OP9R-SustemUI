package com.android.compose.animation;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BounceableKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.f$0, -MathKt.roundToInt(this.f$1.element), 0, 0.0f, 4, null);
                break;
            default:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.f$0, 0, -MathKt.roundToInt(this.f$1.element), 0.0f, 4, null);
                break;
        }
        return Unit.INSTANCE;
    }
}
