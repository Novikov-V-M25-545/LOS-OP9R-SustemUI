package com.android.compose.modifiers;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PaddingModifier$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PaddingModifier f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaddingModifier paddingModifier = this.f$0;
        Placeable placeable = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        paddingModifier.getClass();
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeable, i, i2, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
