package com.android.systemui.haptics.msdl.qs;

import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TileHapticsViewModel$interactionHapticsState$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TileHapticsViewModel$interactionHapticsState$1 tileHapticsViewModel$interactionHapticsState$1 = new TileHapticsViewModel$interactionHapticsState$1(2, continuation);
        tileHapticsViewModel$interactionHapticsState$1.L$0 = obj;
        return tileHapticsViewModel$interactionHapticsState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileHapticsViewModel$interactionHapticsState$1) create((TileHapticsViewModel.TileInteractionState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TileHapticsViewModel.TileInteractionState tileInteractionState = (TileHapticsViewModel.TileInteractionState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return tileInteractionState == TileHapticsViewModel.TileInteractionState.LONG_CLICKED ? TileHapticsViewModel.TileHapticsState.LONG_PRESS : TileHapticsViewModel.TileHapticsState.NO_HAPTICS;
    }
}
