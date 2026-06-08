package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SubList;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$DefaultEditTileGrid$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ EditTileListState $listState;
    final /* synthetic */ Function1 $onEditAction;
    final /* synthetic */ MutableSelectionState $selectionState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$DefaultEditTileGrid$3$1(MutableSelectionState mutableSelectionState, EditTileListState editTileListState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$selectionState = mutableSelectionState;
        this.$listState = editTileListState;
        this.$onEditAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$DefaultEditTileGrid$3$1(this.$selectionState, this.$listState, this.$onEditAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditTileKt$DefaultEditTileGrid$3$1 editTileKt$DefaultEditTileGrid$3$1 = (EditTileKt$DefaultEditTileGrid$3$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        editTileKt$DefaultEditTileGrid$3$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        int size;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PlacementEvent placementEvent = (PlacementEvent) this.$selectionState.placementEvent$delegate.getValue();
        if (placementEvent != null) {
            EditTileListState editTileListState = this.$listState;
            Function1 function1 = this.$onEditAction;
            SnapshotStateList snapshotStateList = editTileListState._tiles;
            List listTileSpecs = editTileListState.tileSpecs();
            if (placementEvent instanceof PlacementEvent.PlaceToTileSpec) {
                size = listTileSpecs.indexOf(((PlacementEvent.PlaceToTileSpec) placementEvent).targetSpec);
            } else {
                if (!(placementEvent instanceof PlacementEvent.PlaceToIndex)) {
                    throw new NoWhenBranchMatchedException();
                }
                PlacementEvent.PlaceToIndex placeToIndex = (PlacementEvent.PlaceToIndex) placementEvent;
                int i = placeToIndex.targetIndex;
                if (i >= snapshotStateList.size()) {
                    size = ((ArrayList) listTileSpecs).size();
                } else if (i <= 0) {
                    size = 0;
                } else {
                    ListIterator listIterator = ((SubList) snapshotStateList.subList(i, snapshotStateList.size())).listIterator(0);
                    while (true) {
                        SubList.AnonymousClass1 anonymousClass1 = (SubList.AnonymousClass1) listIterator;
                        if (!anonymousClass1.hasNext()) {
                            next = null;
                            break;
                        }
                        next = anonymousClass1.next();
                        if (((GridCell) next) instanceof TileGridCell) {
                            break;
                        }
                    }
                    TileGridCell tileGridCell = next instanceof TileGridCell ? (TileGridCell) next : null;
                    if (tileGridCell == null) {
                        size = ((ArrayList) listTileSpecs).size();
                    } else {
                        int iIndexOf = listTileSpecs.indexOf(tileGridCell.tile.tileSpec);
                        size = listTileSpecs.indexOf(placeToIndex.movingSpec) < iIndexOf ? iIndexOf - 1 : iIndexOf;
                    }
                }
            }
            Integer num = new Integer(size);
            Integer num2 = num.intValue() != -1 ? num : null;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                TileSpec movingSpec = placementEvent.getMovingSpec();
                EditAction.InsertTile insertTile = new EditAction.InsertTile();
                insertTile.tileSpec = movingSpec;
                insertTile.position = iIntValue;
                VarHandle.storeStoreFence();
                function1.invoke(insertTile);
            }
        }
        return Unit.INSTANCE;
    }
}
