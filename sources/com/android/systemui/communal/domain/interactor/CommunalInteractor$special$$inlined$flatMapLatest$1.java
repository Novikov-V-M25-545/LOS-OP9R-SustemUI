package com.android.systemui.communal.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SceneInteractor $sceneInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, SceneInteractor sceneInteractor, CommunalInteractor communalInteractor) {
        super(3, continuation);
        this.$sceneInteractor$inlined = sceneInteractor;
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalInteractor$special$$inlined$flatMapLatest$1 communalInteractor$special$$inlined$flatMapLatest$1 = new CommunalInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$sceneInteractor$inlined, this.this$0);
        communalInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow stateFlow = this.$sceneInteractor$inlined.currentScene;
                CommunalInteractor$special$$inlined$map$2 communalInteractor$special$$inlined$map$2 = new CommunalInteractor$special$$inlined$map$2(1);
                communalInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                flow = communalInteractor$special$$inlined$map$2;
            } else {
                ReadonlyStateFlow readonlyStateFlow = this.this$0.desiredScene;
                CommunalInteractor$isCommunalShowing$lambda$6$$inlined$map$2 communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2 = new CommunalInteractor$isCommunalShowing$lambda$6$$inlined$map$2(0);
                communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                flow = communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
