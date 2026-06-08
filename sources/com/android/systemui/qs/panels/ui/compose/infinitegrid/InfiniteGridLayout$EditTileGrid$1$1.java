package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class InfiniteGridLayout$EditTileGrid$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $currentTiles$delegate;
    final /* synthetic */ State $largeTiles$delegate;
    final /* synthetic */ EditTileListState $listState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteGridLayout$EditTileGrid$1$1(EditTileListState editTileListState, State state, State state2, Continuation continuation) {
        super(2, continuation);
        this.$listState = editTileListState;
        this.$currentTiles$delegate = state;
        this.$largeTiles$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InfiniteGridLayout$EditTileGrid$1$1(this.$listState, this.$currentTiles$delegate, this.$largeTiles$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InfiniteGridLayout$EditTileGrid$1$1 infiniteGridLayout$EditTileGrid$1$1 = (InfiniteGridLayout$EditTileGrid$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        infiniteGridLayout$EditTileGrid$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EditTileListState editTileListState = this.$listState;
        List list = (List) this.$currentTiles$delegate.getValue();
        Set set = (Set) this.$largeTiles$delegate.getValue();
        editTileListState.largeTilesSpecs = set;
        List gridCells = editTileListState.toGridCells(list, set);
        SnapshotStateList snapshotStateList = editTileListState._tiles;
        snapshotStateList.clear();
        snapshotStateList.addAll(gridCells);
        return Unit.INSTANCE;
    }
}
