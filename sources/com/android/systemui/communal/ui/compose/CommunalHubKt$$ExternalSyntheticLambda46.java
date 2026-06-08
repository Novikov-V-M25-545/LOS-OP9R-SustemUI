package com.android.systemui.communal.ui.compose;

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
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda46 implements Function2 {
    public /* synthetic */ PaddingValuesImpl f$0;
    public /* synthetic */ LazyGridState f$1;
    public /* synthetic */ GridDragDropState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda42 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PaddingValuesImpl paddingValuesImpl = this.f$0;
        LazyGridState lazyGridState = this.f$1;
        GridDragDropState gridDragDropState = this.f$2;
        Function1 function1 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        Modifier modifier = this.f$6;
        CommunalHubKt$$ExternalSyntheticLambda42 communalHubKt$$ExternalSyntheticLambda42 = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        CommunalHubKt.m951HorizontalGridWrappertOXsyB8(paddingValuesImpl, lazyGridState, gridDragDropState, function1, f, f2, modifier, communalHubKt$$ExternalSyntheticLambda42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
