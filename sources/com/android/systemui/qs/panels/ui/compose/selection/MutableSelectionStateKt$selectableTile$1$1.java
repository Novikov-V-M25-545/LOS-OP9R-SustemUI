package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.common.ui.compose.gestures.EagerTapKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MutableSelectionStateKt$selectableTile$1$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableInteractionSource $interactionSource;
    public /* synthetic */ MutableSelectionState $selectionState;
    public /* synthetic */ TileSpec $tileSpec;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        MutableInteractionSource mutableInteractionSource = this.$interactionSource;
        MutableSelectionState mutableSelectionState = this.$selectionState;
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0.f$0 = mutableSelectionState;
        VarHandle.storeStoreFence();
        TileSpec tileSpec = this.$tileSpec;
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1.f$0 = mutableSelectionState;
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1.f$1 = tileSpec;
        VarHandle.storeStoreFence();
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2.f$0 = mutableSelectionState;
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2.f$1 = tileSpec;
        VarHandle.storeStoreFence();
        Object objDetectEagerTapGestures = EagerTapKt.detectEagerTapGestures(pointerInputScope, mutableInteractionSource, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2, continuation);
        return objDetectEagerTapGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectEagerTapGestures : Unit.INSTANCE;
    }
}
