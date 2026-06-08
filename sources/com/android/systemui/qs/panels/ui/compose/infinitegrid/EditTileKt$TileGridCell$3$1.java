package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState$$ExternalSyntheticLambda3;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$TileGridCell$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TileGridCell $cell;
    final /* synthetic */ LazyGridState $gridState;
    final /* synthetic */ int $largeTilesSpan;
    final /* synthetic */ ResizingState $resizingState;
    final /* synthetic */ int $tilePadding;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ int $largeTilesSpan;
        public /* synthetic */ ResizingState $resizingState;
        public /* synthetic */ int $tilePadding;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            int iIntValue = ((Number) pair.component2()).intValue();
            ResizingState resizingState = this.$resizingState;
            int i = this.$largeTilesSpan;
            int i2 = this.$tilePadding;
            resizingState.getClass();
            int i3 = (i - 1) * i2;
            int i4 = zBooleanValue ? iIntValue : (iIntValue - i3) / i;
            if (zBooleanValue) {
                iIntValue = (iIntValue * i) + i3;
            }
            AnchoredDraggableState anchoredDraggableState = resizingState.anchoredDraggableState;
            ResizingState$$ExternalSyntheticLambda3 resizingState$$ExternalSyntheticLambda3 = new ResizingState$$ExternalSyntheticLambda3();
            resizingState$$ExternalSyntheticLambda3.f$0 = i4;
            resizingState$$ExternalSyntheticLambda3.f$1 = iIntValue;
            VarHandle.storeStoreFence();
            AnchoredDraggableState.updateAnchors$default(anchoredDraggableState, AnchoredDraggableKt.DraggableAnchors(resizingState$$ExternalSyntheticLambda3));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$3$1(LazyGridState lazyGridState, TileGridCell tileGridCell, ResizingState resizingState, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.$gridState = lazyGridState;
        this.$cell = tileGridCell;
        this.$resizingState = resizingState;
        this.$largeTilesSpan = i;
        this.$tilePadding = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$TileGridCell$3$1(this.$gridState, this.$cell, this.$resizingState, this.$largeTilesSpan, this.$tilePadding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$TileGridCell$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyGridState lazyGridState = this.$gridState;
            EditTileKt$$ExternalSyntheticLambda45 editTileKt$$ExternalSyntheticLambda45 = new EditTileKt$$ExternalSyntheticLambda45(1);
            editTileKt$$ExternalSyntheticLambda45.f$0 = lazyGridState;
            VarHandle.storeStoreFence();
            SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(editTileKt$$ExternalSyntheticLambda45);
            TileGridCell tileGridCell = this.$cell;
            EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1 editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1 = new EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1();
            editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSnapshotFlow;
            editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.$cell$inlined = tileGridCell;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1));
            ResizingState resizingState = this.$resizingState;
            int i2 = this.$largeTilesSpan;
            int i3 = this.$tilePadding;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$resizingState = resizingState;
            anonymousClass3.$largeTilesSpan = i2;
            anonymousClass3.$tilePadding = i3;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
