package com.android.systemui.shade.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 = new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1(3, (Continuation) obj3);
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) obj2;
            if (observableTransitionState instanceof ObservableTransitionState.Idle) {
                flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
            } else {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                    throw new NoWhenBranchMatchedException();
                }
                ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
                ContentKey contentKey = transition.toContent;
                ContentKey contentKey2 = transition.fromContent;
                SceneKey sceneKey = Scenes.Shade;
                if ((!Intrinsics.areEqual(contentKey2, sceneKey) || Intrinsics.areEqual(contentKey, Scenes.QuickSettings)) && (!Intrinsics.areEqual(contentKey2, Scenes.QuickSettings) || Intrinsics.areEqual(contentKey, sceneKey))) {
                    flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
                } else {
                    SafeFlow safeFlow = transition.isUserInputOngoing;
                    ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 = new ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1(0);
                    shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = safeFlow;
                    VarHandle.storeStoreFence();
                    flowFlowOf = shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1;
                }
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
