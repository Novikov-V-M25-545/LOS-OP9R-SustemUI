package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.GridCells$Fixed;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ GridCells$Fixed f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ PaddingValuesImpl f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        TileKt.TileLazyGrid(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(3073));
        return Unit.INSTANCE;
    }
}
