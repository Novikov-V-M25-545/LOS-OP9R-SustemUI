package com.android.mechanics.compose.modifier;

import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FadeContentRevealNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ FadeContentRevealNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        FadeContentRevealNode fadeContentRevealNode = this.f$1;
        FadeContentRevealNode$$ExternalSyntheticLambda2 fadeContentRevealNode$$ExternalSyntheticLambda2 = new FadeContentRevealNode$$ExternalSyntheticLambda2(1);
        fadeContentRevealNode$$ExternalSyntheticLambda2.f$0 = fadeContentRevealNode;
        VarHandle.storeStoreFence();
        Placeable.PlacementScope.m571placeWithLayeraW9wM$default((Placeable.PlacementScope) obj, placeable, 0L, fadeContentRevealNode$$ExternalSyntheticLambda2, 2);
        return Unit.INSTANCE;
    }
}
