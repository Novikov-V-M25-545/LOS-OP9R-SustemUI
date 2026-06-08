package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.DragAndDropState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda54 implements Function2 {
    public /* synthetic */ LazyGridItemScopeImpl f$0;
    public /* synthetic */ TileGridCell f$1;
    public /* synthetic */ Modifier f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$2;
    public /* synthetic */ DragAndDropState f$3;
    public /* synthetic */ MutableSelectionState f$4;
    public /* synthetic */ LazyGridState f$5;
    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda11 f$6;
    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda31 f$7;
    public /* synthetic */ CoroutineScope f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyGridItemScopeImpl lazyGridItemScopeImpl = this.f$0;
        TileGridCell tileGridCell = this.f$1;
        int i = this.f$2;
        DragAndDropState dragAndDropState = this.f$3;
        MutableSelectionState mutableSelectionState = this.f$4;
        LazyGridState lazyGridState = this.f$5;
        EditTileKt$$ExternalSyntheticLambda11 editTileKt$$ExternalSyntheticLambda11 = this.f$6;
        EditTileKt$$ExternalSyntheticLambda31 editTileKt$$ExternalSyntheticLambda31 = this.f$7;
        CoroutineScope coroutineScope = this.f$8;
        int i2 = this.f$9;
        Modifier modifier = this.f$10;
        int i3 = this.f$11;
        ((Integer) obj2).getClass();
        EditTileKt.TileGridCell(lazyGridItemScopeImpl, tileGridCell, i, dragAndDropState, mutableSelectionState, lazyGridState, editTileKt$$ExternalSyntheticLambda11, editTileKt$$ExternalSyntheticLambda31, coroutineScope, i2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
