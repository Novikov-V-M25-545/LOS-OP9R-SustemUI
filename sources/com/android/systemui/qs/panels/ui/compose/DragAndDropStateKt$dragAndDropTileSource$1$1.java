package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DragAndDropStateKt$dragAndDropTileSource$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $dragState$delegate;
    final /* synthetic */ DragType $dragType;
    final /* synthetic */ Function0 $onDragStart;
    final /* synthetic */ SizedTile $sizedTile;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragAndDropStateKt$dragAndDropTileSource$1$1(SizedTile sizedTile, DragType dragType, Function0 function0, State state, Continuation continuation) {
        super(2, continuation);
        this.$sizedTile = sizedTile;
        this.$dragType = dragType;
        this.$onDragStart = function0;
        this.$dragState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragAndDropStateKt$dragAndDropTileSource$1$1 dragAndDropStateKt$dragAndDropTileSource$1$1 = new DragAndDropStateKt$dragAndDropTileSource$1$1(this.$sizedTile, this.$dragType, this.$onDragStart, this.$dragState$delegate, continuation);
        dragAndDropStateKt$dragAndDropTileSource$1$1.L$0 = obj;
        return dragAndDropStateKt$dragAndDropTileSource$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragAndDropStateKt$dragAndDropTileSource$1$1) create((LegacyDragAndDropSourceNode.AnonymousClass1.C00001) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LegacyDragAndDropSourceNode.AnonymousClass1.C00001 c00001 = (LegacyDragAndDropSourceNode.AnonymousClass1.C00001) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SizedTile sizedTile = this.$sizedTile;
            DragType dragType = this.$dragType;
            Function0 function0 = this.$onDragStart;
            State state = this.$dragState$delegate;
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0();
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$0 = sizedTile;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$1 = dragType;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$2 = function0;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$3 = c00001;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$4 = state;
            VarHandle.storeStoreFence();
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1();
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1.f$0 = state;
            VarHandle.storeStoreFence();
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2();
            this.L$0 = null;
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGesturesAfterLongPress(c00001, dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0, dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1, new DragGestureDetectorKt$$ExternalSyntheticLambda0(1), dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2, this) == coroutineSingletons) {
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
