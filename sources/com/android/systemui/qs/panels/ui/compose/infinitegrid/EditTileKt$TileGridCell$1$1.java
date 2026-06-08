package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import com.android.systemui.qs.panels.ui.compose.selection.QSDragAnchor;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$TileGridCell$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TileGridCell $cell;
    final /* synthetic */ ResizingState $resizingState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$1$1(ResizingState resizingState, TileGridCell tileGridCell, Continuation continuation) {
        super(2, continuation);
        this.$resizingState = resizingState;
        this.$cell = tileGridCell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$TileGridCell$1$1(this.$resizingState, this.$cell, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$TileGridCell$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ResizingState resizingState = this.$resizingState;
            boolean zIsIcon = this.$cell.isIcon();
            this.label = 1;
            Object objAnimateTo$default = AnchoredDraggableKt.animateTo$default(resizingState.anchoredDraggableState, zIsIcon ? QSDragAnchor.Icon : QSDragAnchor.Large, this);
            if (objAnimateTo$default != coroutineSingletons) {
                objAnimateTo$default = unit;
            }
            if (objAnimateTo$default == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
