package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditTileKt$TileGridCell$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onResize;
    final /* synthetic */ ResizingState $resizingState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onResize;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$onResize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation, this.$onResize);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((ResizingState.ResizeOperation.TemporaryResizeOperation) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResizingState.ResizeOperation.TemporaryResizeOperation temporaryResizeOperation = (ResizingState.ResizeOperation.TemporaryResizeOperation) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onResize.invoke(temporaryResizeOperation);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onResize;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$onResize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation, this.$onResize);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((ResizingState.ResizeOperation.FinalResizeOperation) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResizingState.ResizeOperation.FinalResizeOperation finalResizeOperation = (ResizingState.ResizeOperation.FinalResizeOperation) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onResize.invoke(finalResizeOperation);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$2$1(ResizingState resizingState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$resizingState = resizingState;
        this.$onResize = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EditTileKt$TileGridCell$2$1 editTileKt$TileGridCell$2$1 = new EditTileKt$TileGridCell$2$1(this.$resizingState, this.$onResize, continuation);
        editTileKt$TileGridCell$2$1.L$0 = obj;
        return editTileKt$TileGridCell$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditTileKt$TileGridCell$2$1 editTileKt$TileGridCell$2$1 = (EditTileKt$TileGridCell$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        editTileKt$TileGridCell$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ResizingState resizingState = this.$resizingState;
        EditTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0 editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0 = new EditTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0(0);
        editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0.f$0 = resizingState;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(SnapshotStateKt.snapshotFlow(editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0), new AnonymousClass2(null, this.$onResize)), coroutineScope);
        ResizingState resizingState2 = this.$resizingState;
        EditTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0 editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda02 = new EditTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0(1);
        editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda02.f$0 = resizingState2;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(SnapshotStateKt.snapshotFlow(editTileKt$TileGridCell$2$1$$ExternalSyntheticLambda02), new AnonymousClass4(null, this.$onResize)), coroutineScope);
        return Unit.INSTANCE;
    }
}
