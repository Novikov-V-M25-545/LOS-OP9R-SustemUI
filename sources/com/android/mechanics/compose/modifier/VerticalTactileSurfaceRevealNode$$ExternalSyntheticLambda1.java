package com.android.mechanics.compose.modifier;

import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ VerticalTactileSurfaceRevealNode f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode = this.f$2;
        VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2(1);
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2.f$0 = verticalTactileSurfaceRevealNode;
        VarHandle.storeStoreFence();
        Placeable.PlacementScope.m571placeWithLayeraW9wM$default((Placeable.PlacementScope) obj, placeable, 0L, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda2, 2);
        return Unit.INSTANCE;
    }
}
