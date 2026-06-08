package com.android.systemui.shade;

import com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplayChangePerformanceTracker$waitForOnMovedToDisplayDispatchedToView$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newDisplayId;
    int label;
    final /* synthetic */ ShadeDisplayChangePerformanceTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplayChangePerformanceTracker$waitForOnMovedToDisplayDispatchedToView$2(ShadeDisplayChangePerformanceTracker shadeDisplayChangePerformanceTracker, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shadeDisplayChangePerformanceTracker;
        this.$newDisplayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeDisplayChangePerformanceTracker$waitForOnMovedToDisplayDispatchedToView$2(this.this$0, this.$newDisplayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplayChangePerformanceTracker$waitForOnMovedToDisplayDispatchedToView$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShadeDisplaysWaitInteractor shadeDisplaysWaitInteractor = this.this$0.waitInteractor;
            int i2 = this.$newDisplayId;
            this.label = 1;
            if (shadeDisplaysWaitInteractor.waitForOnMovedToDisplayDispatchedToView(i2, "ShadeDisplayLatency", this) == coroutineSingletons) {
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
