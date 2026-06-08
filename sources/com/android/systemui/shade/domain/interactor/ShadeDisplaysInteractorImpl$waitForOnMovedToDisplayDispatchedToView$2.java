package com.android.systemui.shade.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newDisplayId;
    int label;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $newDisplayId;
        int label;
        final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shadeDisplaysInteractorImpl;
            this.$newDisplayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$newDisplayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                if (shadeDisplaysWaitInteractor.waitForOnMovedToDisplayDispatchedToView(i2, "ShadeDisplaysInteractor", this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shadeDisplaysInteractorImpl;
        this.$newDisplayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2(this.this$0, this.$newDisplayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplaysInteractorImpl$waitForOnMovedToDisplayDispatchedToView$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = ShadeDisplaysInteractorImpl.WAIT_TIMEOUT;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$newDisplayId, null);
            this.label = 1;
            obj = TimeoutKt.m2671withTimeoutOrNullKLykuaI(j, anonymousClass1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Unit) obj) == null) {
            this.this$0.logBuffer.log("ShadeDisplaysInteractor", LogLevel.ERROR, "Timed out while waiting for onMovedToDisplay to be dispatched to the shade root view", null);
        }
        return Unit.INSTANCE;
    }
}
