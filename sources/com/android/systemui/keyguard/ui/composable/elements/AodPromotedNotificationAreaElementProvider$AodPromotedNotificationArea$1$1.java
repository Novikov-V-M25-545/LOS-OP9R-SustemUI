package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.State;
import com.android.systemui.util.ui.AnimatedValue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $isVisible$delegate;
    final /* synthetic */ MutableTransitionState $transitionState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(MutableTransitionState mutableTransitionState, State state, Continuation continuation) {
        super(2, continuation);
        this.$transitionState = mutableTransitionState;
        this.$isVisible$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(this.$transitionState, this.$isVisible$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1 aodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1 = (AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        aodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableTransitionState mutableTransitionState = this.$transitionState;
        AnimatedValue animatedValue = (AnimatedValue) this.$isVisible$delegate.getValue();
        if (animatedValue instanceof AnimatedValue.Animating) {
            obj2 = ((AnimatedValue.Animating) animatedValue).value;
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj2 = ((AnimatedValue.NotAnimating) animatedValue).value;
        }
        mutableTransitionState.setTargetState(obj2);
        if ((((AnimatedValue) this.$isVisible$delegate.getValue()) instanceof AnimatedValue.Animating) && this.$transitionState.isIdle()) {
            AnimatedValue animatedValue2 = (AnimatedValue) this.$isVisible$delegate.getValue();
            if (animatedValue2 instanceof AnimatedValue.Animating) {
                ((AnimatedValue.Animating) animatedValue2).onStopAnimating.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
