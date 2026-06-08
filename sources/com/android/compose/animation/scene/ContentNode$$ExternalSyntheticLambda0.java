package com.android.compose.animation.scene;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentNode f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentNode contentNode = this.f$0;
        Placeable placeable = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (!contentNode.isInvisible) {
            placementScope.place(placeable, 0, 0, contentNode.zIndex);
        }
        return Unit.INSTANCE;
    }
}
