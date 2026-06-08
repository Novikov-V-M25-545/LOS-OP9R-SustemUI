package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LightRevealScrimInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightRevealScrimInteractor$special$$inlined$flatMapLatest$1(LightRevealScrimInteractor lightRevealScrimInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = lightRevealScrimInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LightRevealScrimInteractor$special$$inlined$flatMapLatest$1 lightRevealScrimInteractor$special$$inlined$flatMapLatest$1 = new LightRevealScrimInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        lightRevealScrimInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lightRevealScrimInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return lightRevealScrimInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowTransformLatest;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.transitionInteractor;
                Edge.Companion companion = Edge.Companion;
                SceneKey sceneKey = Scenes.Gone;
                KeyguardState keyguardState = KeyguardState.AOD;
                flowTransformLatest = FlowKt.transformLatest(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardTransitionInteractor.isInTransition(Edge.Companion.create((ContentKey) sceneKey, keyguardState), new Edge.StateToState(KeyguardState.GONE, keyguardState)), this.this$0.transitionInteractor.isInTransition(new Edge.StateToState(KeyguardState.OCCLUDED, keyguardState), null)})), new LightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1(this.this$0, null));
            } else {
                flowTransformLatest = FlowKt.flowOf(new Float(1.0f));
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLatest, this) == coroutineSingletons) {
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
