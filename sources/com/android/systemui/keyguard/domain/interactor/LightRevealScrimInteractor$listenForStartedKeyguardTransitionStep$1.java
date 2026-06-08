package com.android.systemui.keyguard.domain.interactor;

import androidx.core.animation.ValueAnimator;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.keyguard.data.repository.LightRevealScrimRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LightRevealScrimInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ LightRevealScrimInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean z;
            TransitionStep transitionStep = (TransitionStep) obj;
            LightRevealScrimInteractor lightRevealScrimInteractor = this.this$0;
            lightRevealScrimInteractor.scrimLogger.d(LightRevealScrimInteractor.TAG, "listenForStartedKeyguardTransitionStep", transitionStep);
            KeyguardState keyguardState = transitionStep.to;
            long j = (keyguardState == KeyguardState.AOD && ((WakefulnessModel) ((PowerInteractor) lightRevealScrimInteractor.powerInteractor.get()).detailedWakefulness.getValue()).lastSleepReason == WakeSleepReason.FOLD) ? 0L : 500L;
            LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl = lightRevealScrimInteractor.repository;
            switch (keyguardState.ordinal()) {
                case 0:
                case 1:
                case 3:
                    z = false;
                    break;
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    z = true;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            ValueAnimator valueAnimator = lightRevealScrimRepositoryImpl.revealAmountAnimator;
            if (!Boolean.valueOf(z).equals(lightRevealScrimRepositoryImpl.willBeOrIsRevealed)) {
                lightRevealScrimRepositoryImpl.willBeOrIsRevealed = Boolean.valueOf(z);
                valueAnimator.setDuration(j);
                if (!z || valueAnimator.mRunning) {
                    valueAnimator.reverse();
                } else {
                    valueAnimator.start(false);
                }
                lightRevealScrimRepositoryImpl.scrimLogger.d(LightRevealScrimRepositoryImpl.TAG, "startRevealAmountAnimator, reveal", Boolean.valueOf(z));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(LightRevealScrimInteractor lightRevealScrimInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lightRevealScrimInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LightRevealScrimInteractor lightRevealScrimInteractor = this.this$0;
            StateFlow stateFlow = lightRevealScrimInteractor.transitionInteractor.startedKeyguardTransitionStep;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = lightRevealScrimInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
