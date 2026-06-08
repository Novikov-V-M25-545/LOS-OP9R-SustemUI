package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BuildScopeImpl$buildEvents$inputNode$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $builder;
    final /* synthetic */ Ref$ObjectRef $emitterAndScope;
    final /* synthetic */ CoalescingMutableEvents $stopEmitter;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$buildEvents$inputNode$1$2$1$1(Function2 function2, Ref$ObjectRef ref$ObjectRef, CoalescingMutableEvents coalescingMutableEvents, Continuation continuation) {
        super(2, continuation);
        this.$builder = function2;
        this.$emitterAndScope = ref$ObjectRef;
        this.$stopEmitter = coalescingMutableEvents;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildScopeImpl$buildEvents$inputNode$1$2$1$1(this.$builder, this.$emitterAndScope, this.$stopEmitter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$buildEvents$inputNode$1$2$1$1) create((BuildScopeImpl$effectScope$1$async$1$scope$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$builder;
            Object obj2 = this.$emitterAndScope.element;
            Object second = (obj2 == null ? null : (Pair) obj2).getSecond();
            this.label = 1;
            if (function2.invoke(second, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CoalescingMutableEvents coalescingMutableEvents = this.$stopEmitter;
        Unit unit = Unit.INSTANCE;
        coalescingMutableEvents.emit(unit);
        return unit;
    }
}
