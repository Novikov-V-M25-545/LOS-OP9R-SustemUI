package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridDragDropStateKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyGridItemScopeImpl f$0;
    public /* synthetic */ GridDragDropState f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LazyGridItemScopeImpl lazyGridItemScopeImpl = this.f$0;
                GridDragDropState gridDragDropState = this.f$1;
                Object obj3 = this.f$2;
                boolean z = this.f$3;
                boolean z2 = this.f$4;
                Modifier modifier = this.f$5;
                Function3 function3 = this.f$6;
                int i = this.f$7;
                ((Integer) obj2).getClass();
                GridDragDropStateKt.DraggableItem(lazyGridItemScopeImpl, gridDragDropState, obj3, z, z2, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                LazyGridItemScopeImpl lazyGridItemScopeImpl2 = this.f$0;
                GridDragDropState gridDragDropState2 = this.f$1;
                Object obj4 = this.f$2;
                boolean z3 = this.f$3;
                boolean z4 = this.f$4;
                Modifier modifier2 = this.f$5;
                Function3 function32 = this.f$6;
                int i2 = this.f$7;
                ((Integer) obj2).getClass();
                GridDragDropStateKt.DraggableItem(lazyGridItemScopeImpl2, gridDragDropState2, obj4, z3, z4, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
