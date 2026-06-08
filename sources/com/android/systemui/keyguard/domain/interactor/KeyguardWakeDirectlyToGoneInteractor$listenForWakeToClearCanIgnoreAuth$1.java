package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardWakeDirectlyToGoneInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardWakeDirectlyToGoneInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowIsInTransitionWhere = this.this$0.transitionInteractor.isInTransitionWhere(new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$$ExternalSyntheticLambda0(1), new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$$ExternalSyntheticLambda0(2));
            KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = this.this$0;
            KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1.AnonymousClass5 anonymousClass5 = new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1.AnonymousClass5(i2);
            anonymousClass5.this$0 = keyguardWakeDirectlyToGoneInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowIsInTransitionWhere.collect(anonymousClass5, this) == coroutineSingletons) {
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
