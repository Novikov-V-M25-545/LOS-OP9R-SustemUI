package com.android.systemui.shade.domain.interactor;

import android.util.Log;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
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
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeModeInteractorImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ShadeRepository $repository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ShadeModeInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeModeInteractorImpl$special$$inlined$flatMapLatest$1(Continuation continuation, ShadeModeInteractorImpl shadeModeInteractorImpl, ShadeRepository shadeRepository) {
        super(3, continuation);
        this.this$0 = shadeModeInteractorImpl;
        this.$repository$inlined = shadeRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeModeInteractorImpl$special$$inlined$flatMapLatest$1 shadeModeInteractorImpl$special$$inlined$flatMapLatest$1 = new ShadeModeInteractorImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$repository$inlined);
        shadeModeInteractorImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        shadeModeInteractorImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return shadeModeInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
                Log.d("ShadeModeInteractorImpl", "Shade layout is derived from the Dual Shade config");
                flow = this.this$0.shadeConfigRepository.isFullWidthShade;
            } else {
                this.this$0.shadeConfigRepository.getClass();
                Log.d("ShadeModeInteractorImpl", "Shade layout is derived from the legacy config");
                StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.$repository$inlined).legacyUseSplitShade;
                ShadeModeInteractorImpl$isFullWidthShade$lambda$1$$inlined$map$1 shadeModeInteractorImpl$isFullWidthShade$lambda$1$$inlined$map$1 = new ShadeModeInteractorImpl$isFullWidthShade$lambda$1$$inlined$map$1();
                shadeModeInteractorImpl$isFullWidthShade$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
                VarHandle.storeStoreFence();
                flow = shadeModeInteractorImpl$isFullWidthShade$lambda$1$$inlined$map$1;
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
