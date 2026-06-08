package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardInteractor$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ ShadeRepository $shadeRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$special$$inlined$flatMapLatest$3(Continuation continuation, ShadeRepository shadeRepository, KeyguardInteractor keyguardInteractor) {
        super(3, continuation);
        this.$shadeRepository$inlined = shadeRepository;
        this.this$0 = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardInteractor$special$$inlined$flatMapLatest$3 keyguardInteractor$special$$inlined$flatMapLatest$3 = new KeyguardInteractor$special$$inlined$flatMapLatest$3((Continuation) obj3, this.$shadeRepository$inlined, this.this$0);
        keyguardInteractor$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        keyguardInteractor$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return keyguardInteractor$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SafeFlow safeFlowCombineTransform = FlowKt.combineTransform(FlowKt.onStart(((ShadeRepositoryImpl) this.$shadeRepository$inlined).legacyShadeExpansion, new KeyguardInteractor$keyguardTranslationY$1$1(2, null)), FlowKt.onStart(this.this$0.keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GONE), new KeyguardInteractor$keyguardTranslationY$1$2(2, null)), new KeyguardInteractor$keyguardTranslationY$1$3(((Number) obj2).intValue(), null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, safeFlowCombineTransform, this) == coroutineSingletons) {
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
