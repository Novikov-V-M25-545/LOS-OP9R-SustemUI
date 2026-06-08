package com.android.systemui.communal.ui.compose;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DragAndDropTargetStateKt$rememberDragAndDropTargetState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ DragAndDropTargetState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragAndDropTargetStateKt$rememberDragAndDropTargetState$1$1(DragAndDropTargetState dragAndDropTargetState, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$state = dragAndDropTargetState;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DragAndDropTargetStateKt$rememberDragAndDropTargetState$1$1(this.$state, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragAndDropTargetStateKt$rememberDragAndDropTargetState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        DragAndDropTargetState dragAndDropTargetState = this.$state;
        this.label = 1;
        dragAndDropTargetState.dragDropState.processScrollRequests(this);
        return coroutineSingletons;
    }
}
