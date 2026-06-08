package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.qs.panels.ui.compose.DragType;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$DefaultEditTileGrid$5$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ EditTileListState $listState;
    final /* synthetic */ ScrollState $scrollState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$DefaultEditTileGrid$5$1$1$1(EditTileListState editTileListState, ScrollState scrollState, Continuation continuation) {
        super(2, continuation);
        this.$listState = editTileListState;
        this.$scrollState = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$DefaultEditTileGrid$5$1$1$1(this.$listState, this.$scrollState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$DefaultEditTileGrid$5$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$listState.getDragInProgress() && ((DragType) this.$listState.dragType$delegate.getValue()) == DragType.Add) {
                ScrollState scrollState = this.$scrollState;
                this.label = 1;
                if (ScrollState.animateScrollTo$default(scrollState, 0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
