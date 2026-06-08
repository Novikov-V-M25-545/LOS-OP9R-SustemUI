package com.android.systemui.communal.domain.interactor;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ CommunalSceneTransitionInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ CommunalSceneTransitionInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            WithPrev withPrev = (WithPrev) obj;
            CommunalSceneTransitionInteractor communalSceneTransitionInteractor = this.this$0;
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) withPrev.previousValue;
            ObservableTransitionState observableTransitionState2 = (ObservableTransitionState) withPrev.newValue;
            if (observableTransitionState2 instanceof ObservableTransitionState.Idle) {
                Object objAccess$handleIdle = CommunalSceneTransitionInteractor.access$handleIdle(communalSceneTransitionInteractor, observableTransitionState, (ObservableTransitionState.Idle) observableTransitionState2, continuation);
                if (objAccess$handleIdle == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objAccess$handleIdle;
                }
            } else {
                if (!(observableTransitionState2 instanceof ObservableTransitionState.Transition)) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objAccess$handleTransition = CommunalSceneTransitionInteractor.access$handleTransition(communalSceneTransitionInteractor, observableTransitionState, (ObservableTransitionState.Transition) observableTransitionState2, continuation);
                if (objAccess$handleTransition == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objAccess$handleTransition;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1(CommunalSceneTransitionInteractor communalSceneTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalSceneTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SafeFlow safeFlowPairwise = FlowKt.pairwise(this.this$0.sceneInteractor.transitionState, new ObservableTransitionState.Idle(CommunalScenes.Blank));
            CommunalSceneTransitionInteractor communalSceneTransitionInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = communalSceneTransitionInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (safeFlowPairwise.collect(anonymousClass1, this) == coroutineSingletons) {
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
