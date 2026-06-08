package com.android.compose.animation.scene.effect;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Velocity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GestureEffect implements OverscrollEffect {
    public OverscrollEffect delegate;
    public boolean shouldFling;

    /* JADX INFO: renamed from: com.android.compose.animation.scene.effect.GestureEffect$ensureApplyToFlingIsCalled$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Velocity.m775boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Velocity.m775boximpl(0L);
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public final Object mo24applyToFlingBMRW4eQ(long j, Function2 function2, ContinuationImpl continuationImpl) {
        if (this.shouldFling) {
            this.shouldFling = false;
            Object objMo24applyToFlingBMRW4eQ = this.delegate.mo24applyToFlingBMRW4eQ(j, function2, continuationImpl);
            if (objMo24applyToFlingBMRW4eQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objMo24applyToFlingBMRW4eQ;
            }
        } else {
            Object objInvoke = function2.invoke(Velocity.m775boximpl(j), continuationImpl);
            if (objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objInvoke;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public final long mo25applyToScrollRhakbz0(long j, int i, Function1 function1) {
        this.shouldFling = true;
        return this.delegate.mo25applyToScrollRhakbz0(j, i, function1);
    }

    public final Object ensureApplyToFlingIsCalled(Continuation continuation) {
        Object objMo24applyToFlingBMRW4eQ = mo24applyToFlingBMRW4eQ(0L, new AnonymousClass2(2, null), (ContinuationImpl) continuation);
        return objMo24applyToFlingBMRW4eQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objMo24applyToFlingBMRW4eQ : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final Modifier getEffectModifier() {
        return this.delegate.getEffectModifier();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final DelegatableNode getNode() {
        return this.delegate.getNode();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return this.delegate.isInProgress();
    }
}
