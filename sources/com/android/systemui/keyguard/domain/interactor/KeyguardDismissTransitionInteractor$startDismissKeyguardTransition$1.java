package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.util.Log;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $onAlreadyGone;
    final /* synthetic */ String $reason;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardDismissTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1(KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, String str, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardDismissTransitionInteractor;
        this.$reason = str;
        this.$onAlreadyGone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1(this.this$0, this.$reason, this.$onAlreadyGone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardState keyguardState = this.this$0.repository.currentTransitionInfo.to;
            int iOrdinal = keyguardState.ordinal();
            TransitionInteractor transitionInteractor = iOrdinal != 1 ? iOrdinal != 10 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? null : this.this$0.fromLockscreenTransitionInteractor : this.this$0.fromPrimaryBouncerTransitionInteractor : this.this$0.fromAlternateBouncerTransitionInteractor : this.this$0.fromAodTransitionInteractor : this.this$0.fromOccludedTransitionInteractor : this.this$0.fromDozingTransitionInteractor;
            ValueAnimator defaultAnimatorForTransitionsToState = transitionInteractor != null ? transitionInteractor.getDefaultAnimatorForTransitionsToState(KeyguardState.GONE) : null;
            KeyguardState keyguardState2 = KeyguardState.GONE;
            if (keyguardState == keyguardState2 || defaultAnimatorForTransitionsToState == null) {
                Log.i(KeyguardDismissTransitionInteractor.TAG, "Can't transition to GONE from " + keyguardState + "; ignoring startDismissKeyguardTransition.");
                Function0 function0 = this.$onAlreadyGone;
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl = this.this$0.repository;
                TransitionInfo transitionInfo = new TransitionInfo("KeyguardDismissTransitionInteractor".concat(!StringsKt.isBlank(this.$reason) ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m("(", this.$reason, ")") : ""), keyguardState, keyguardState2, defaultAnimatorForTransitionsToState, TransitionModeOnCanceled.LAST_VALUE);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (keyguardTransitionRepositoryImpl.startTransition(transitionInfo, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
