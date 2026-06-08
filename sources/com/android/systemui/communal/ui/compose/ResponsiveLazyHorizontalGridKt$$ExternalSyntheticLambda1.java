package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ OverscrollEffect f$10;
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda42 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ PaddingValuesImpl f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ FlingBehavior f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Modifier modifier = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        Function1 function1 = this.f$3;
        PaddingValuesImpl paddingValuesImpl = this.f$4;
        boolean z = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        FlingBehavior flingBehavior = this.f$8;
        boolean z2 = this.f$9;
        OverscrollEffect overscrollEffect = this.f$10;
        CommunalHubKt$$ExternalSyntheticLambda42 communalHubKt$$ExternalSyntheticLambda42 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        ResponsiveLazyHorizontalGridKt.m959ResponsiveLazyHorizontalGridhW5Ac_0(f, modifier, lazyGridState, function1, paddingValuesImpl, z, f2, f3, flingBehavior, z2, overscrollEffect, communalHubKt$$ExternalSyntheticLambda42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
