package com.android.compose.gesture;

import androidx.compose.ui.layout.Placeable;
import com.android.mechanics.MotionValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverscrollToDismissNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ OverscrollToDismissNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        OverscrollToDismissNode overscrollToDismissNode = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        MotionValue motionValue = overscrollToDismissNode.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        placementScope.place(placeable, (int) (motionValue.impl.getComputedOutput() * overscrollToDismissNode.overscrollSign), 0, 0.0f);
        return Unit.INSTANCE;
    }
}
