package com.android.systemui.unfold.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
        super(1, continuation);
        this.this$0 = foldableDisplaySwitchTrackingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
            this.label = 1;
            if (FoldableDisplaySwitchTrackingInteractor.access$waitForGoToSleepWithScreenOff(foldableDisplaySwitchTrackingInteractor, this) == coroutineSingletons) {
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
