package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ LayoutDirection f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f;
        float fIntBitsToFloat;
        GridDragDropState gridDragDropState = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        ((PointerInputChange) obj).consume();
        long j = ((Offset) obj2).packedValue;
        GridDragDropStateV2 gridDragDropStateV2 = gridDragDropState.dragDropState;
        gridDragDropStateV2.getClass();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = gridDragDropStateV2.draggingItemDraggedDelta$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = gridDragDropStateV2.currentDragPositionOnScreen$delegate;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        if (LayoutDirection.Ltr != layoutDirection) {
            fIntBitsToFloat2 = -fIntBitsToFloat2;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
        parcelableSnapshotMutableState.setValue(Offset.m379boximpl(Offset.m384plusMKHz9U(((Offset) parcelableSnapshotMutableState.getValue()).packedValue, jFloatToRawIntBits)));
        parcelableSnapshotMutableState2.setValue(Offset.m379boximpl(Offset.m384plusMKHz9U(((Offset) parcelableSnapshotMutableState2.getValue()).packedValue, jFloatToRawIntBits)));
        BufferedChannel bufferedChannel = gridDragDropStateV2.scrollChannel;
        long j2 = ((Offset) parcelableSnapshotMutableState2.getValue()).packedValue;
        LazyGridState lazyGridState = gridDragDropStateV2.state;
        Orientation orientation = lazyGridState.getLayoutInfo().orientation;
        Orientation orientation2 = Orientation.Horizontal;
        float fIntBitsToFloat3 = orientation == orientation2 ? Float.intBitsToFloat((int) (j2 >> 32)) : Float.intBitsToFloat((int) (j2 & 4294967295L));
        if (orientation == orientation2) {
            f = lazyGridState.getLayoutInfo().viewportEndOffset;
            fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        } else {
            f = lazyGridState.getLayoutInfo().viewportEndOffset;
            fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        }
        float f2 = f - fIntBitsToFloat;
        float f3 = gridDragDropStateV2.autoScrollThreshold;
        bufferedChannel.mo2676trySendJP2dKIU(Float.valueOf(f2 < f3 ? gridDragDropStateV2.columnWidth - (-lazyGridState.getLayoutInfo().viewportStartOffset) : fIntBitsToFloat3 < f3 ? -(gridDragDropStateV2.columnWidth - lazyGridState.getLayoutInfo().afterContentPadding) : 0.0f));
        return Unit.INSTANCE;
    }
}
