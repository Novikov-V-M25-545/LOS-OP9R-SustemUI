package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor$listenForLockscreenToGone$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $transitionId;
    int label;
    final /* synthetic */ FromLockscreenTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2(FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromLockscreenTransitionInteractor;
        this.$transitionId = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2(this.this$0, this.$transitionId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlow = this.this$0.transitionInteractor.transitionState;
            Ref$ObjectRef ref$ObjectRef = this.$transitionId;
            FromLockscreenTransitionInteractor$listenForLockscreenToGone$1.AnonymousClass2 anonymousClass2 = new FromLockscreenTransitionInteractor$listenForLockscreenToGone$1.AnonymousClass2(6);
            anonymousClass2.this$0 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            this.label = 1;
            FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2$invokeSuspend$$inlined$filter$1$2 fromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2$invokeSuspend$$inlined$filter$1$2 = new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2$invokeSuspend$$inlined$filter$1$2();
            fromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass2;
            VarHandle.storeStoreFence();
            Object objCollect = stateFlow.collect(fromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCollect = unit;
            }
            if (objCollect == coroutineSingletons) {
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
