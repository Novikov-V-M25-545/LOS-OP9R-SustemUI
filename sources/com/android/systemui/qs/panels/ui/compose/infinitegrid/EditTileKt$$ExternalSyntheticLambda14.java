package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ MutableSelectionState f$1;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ MutableState f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditTileListState editTileListState = this.f$0;
        MutableSelectionState mutableSelectionState = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        Function1 function1 = this.f$4;
        MutableState mutableState = this.f$5;
        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj;
        EditTileKt$$ExternalSyntheticLambda31 editTileKt$$ExternalSyntheticLambda31 = new EditTileKt$$ExternalSyntheticLambda31(1);
        editTileKt$$ExternalSyntheticLambda31.f$0 = function1;
        VarHandle.storeStoreFence();
        EditTileKt$$ExternalSyntheticLambda11 editTileKt$$ExternalSyntheticLambda11 = new EditTileKt$$ExternalSyntheticLambda11(1);
        editTileKt$$ExternalSyntheticLambda11.f$2 = mutableState;
        editTileKt$$ExternalSyntheticLambda11.f$1 = editTileListState;
        editTileKt$$ExternalSyntheticLambda11.f$0 = function1;
        VarHandle.storeStoreFence();
        SnapshotStateList snapshotStateList = editTileListState.tiles;
        EditTileKt$$ExternalSyntheticLambda17 editTileKt$$ExternalSyntheticLambda17 = new EditTileKt$$ExternalSyntheticLambda17(1);
        EditTileKt$$ExternalSyntheticLambda38 editTileKt$$ExternalSyntheticLambda38 = new EditTileKt$$ExternalSyntheticLambda38();
        int size = snapshotStateList.size();
        EditTileKt$EditTile$3$1$1 editTileKt$EditTile$3$1$1 = new EditTileKt$EditTile$3$1$1(1);
        editTileKt$EditTile$3$1$1.$colors = editTileKt$$ExternalSyntheticLambda17;
        editTileKt$EditTile$3$1$1.$progress = snapshotStateList;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$2 editTileKt$EditTiles$$inlined$itemsIndexed$2 = new EditTileKt$EditTiles$$inlined$itemsIndexed$2();
        editTileKt$EditTiles$$inlined$itemsIndexed$2.$span = editTileKt$$ExternalSyntheticLambda38;
        editTileKt$EditTiles$$inlined$itemsIndexed$2.$items = snapshotStateList;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$3 editTileKt$EditTiles$$inlined$itemsIndexed$3 = new EditTileKt$EditTiles$$inlined$itemsIndexed$3();
        editTileKt$EditTiles$$inlined$itemsIndexed$3.$items = snapshotStateList;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$4 editTileKt$EditTiles$$inlined$itemsIndexed$4 = new EditTileKt$EditTiles$$inlined$itemsIndexed$4();
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$items = snapshotStateList;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$listState$inlined = editTileListState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$selectionState$inlined = mutableSelectionState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$gridState$inlined = lazyGridState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$onResize$inlined = editTileKt$$ExternalSyntheticLambda11;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$onRemoveTile$inlined = editTileKt$$ExternalSyntheticLambda31;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$coroutineScope$inlined = coroutineScope;
        VarHandle.storeStoreFence();
        lazyGridIntervalContent.items(size, editTileKt$EditTile$3$1$1, editTileKt$EditTiles$$inlined$itemsIndexed$2, editTileKt$EditTiles$$inlined$itemsIndexed$3, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, editTileKt$EditTiles$$inlined$itemsIndexed$4));
        return Unit.INSTANCE;
    }
}
