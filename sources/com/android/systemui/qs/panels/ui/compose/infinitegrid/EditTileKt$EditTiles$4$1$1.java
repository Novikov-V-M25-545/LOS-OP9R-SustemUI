package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileKt$EditTiles$4$1$1 implements PointerInputEventHandler {
    public /* synthetic */ int $index;
    public /* synthetic */ MutableSelectionState $selectionState;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$EditTiles$4$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ int $index;
        public /* synthetic */ MutableSelectionState $selectionState;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((Offset) obj).packedValue;
            MutableSelectionState mutableSelectionState = this.$selectionState;
            int i = this.$index;
            if (mutableSelectionState.getPlacementEnabled()) {
                TileSpec selection = mutableSelectionState.getSelection();
                if (selection != null) {
                    PlacementEvent.PlaceToIndex placeToIndex = new PlacementEvent.PlaceToIndex();
                    placeToIndex.movingSpec = selection;
                    placeToIndex.targetIndex = i;
                    VarHandle.storeStoreFence();
                    mutableSelectionState.placementEvent$delegate.setValue(placeToIndex);
                }
                mutableSelectionState.setPlacementEnabled(false);
            } else if (mutableSelectionState.getSelection() != null) {
                mutableSelectionState.unSelect();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        MutableSelectionState mutableSelectionState = this.$selectionState;
        int i = this.$index;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$selectionState = mutableSelectionState;
        anonymousClass1.$index = i;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, anonymousClass1, continuation, 7);
        return objDetectTapGestures$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
