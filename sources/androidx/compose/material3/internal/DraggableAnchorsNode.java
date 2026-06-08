package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableAnchorsNode extends Modifier.Node implements LayoutModifierNode {
    public Function2 anchors;
    public boolean didLookahead;
    public Orientation orientation;
    public AnchoredDraggableState state;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        if (!measureScope.isLookingAhead() || !this.didLookahead) {
            Pair pair = (Pair) this.anchors.invoke(IntSize.m760boximpl((((long) placeableMo549measureBRTryo0.height) & 4294967295L) | (((long) placeableMo549measureBRTryo0.width) << 32)), Constraints.m717boximpl(j));
            AnchoredDraggableState anchoredDraggableState = this.state;
            MapDraggableAnchors mapDraggableAnchors = (MapDraggableAnchors) pair.getFirst();
            Object second = pair.getSecond();
            if (!Intrinsics.areEqual(anchoredDraggableState.getAnchors(), mapDraggableAnchors)) {
                anchoredDraggableState.anchors$delegate.setValue(mapDraggableAnchors);
                MutexImpl mutexImpl = anchoredDraggableState.dragMutex.mutex;
                boolean zTryLock = mutexImpl.tryLock();
                if (zTryLock) {
                    try {
                        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = anchoredDraggableState.anchoredDragScope;
                        float fPositionOf = anchoredDraggableState.getAnchors().positionOf(second);
                        if (!Float.isNaN(fPositionOf)) {
                            AnchoredDraggableState$anchoredDragScope$1.dragTo$default(anchoredDraggableState$anchoredDragScope$1, fPositionOf);
                            anchoredDraggableState.setDragTarget(null);
                        }
                        anchoredDraggableState.setCurrentValue(second);
                    } finally {
                        mutexImpl.unlock(null);
                    }
                }
                if (!zTryLock) {
                    anchoredDraggableState.setDragTarget(second);
                }
            }
        }
        this.didLookahead = measureScope.isLookingAhead() || this.didLookahead;
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        DraggableAnchorsNode$$ExternalSyntheticLambda0 draggableAnchorsNode$$ExternalSyntheticLambda0 = new DraggableAnchorsNode$$ExternalSyntheticLambda0();
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$0 = measureScope;
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$1 = this;
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, draggableAnchorsNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.didLookahead = false;
    }
}
