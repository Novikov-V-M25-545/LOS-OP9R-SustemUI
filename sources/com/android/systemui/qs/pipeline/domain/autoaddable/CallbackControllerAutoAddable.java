package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CallbackControllerAutoAddable implements AutoAddable {
    public final CallbackController controller;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.CallbackControllerAutoAddable$autoAddSignal$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CallbackControllerAutoAddable.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object callback = CallbackControllerAutoAddable.this.getCallback(producerScope);
                CallbackControllerAutoAddable.this.controller.addCallback(callback);
                CallbackControllerAutoAddable callbackControllerAutoAddable = CallbackControllerAutoAddable.this;
                CallbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 callbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 = new CallbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0();
                callbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0.f$0 = callbackControllerAutoAddable;
                callbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0.f$1 = callback;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, callbackControllerAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public CallbackControllerAutoAddable(CallbackController callbackController) {
        this.controller = callbackController;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return new AutoAddTracking.IfNotAdded(getSpec());
    }

    public abstract Object getCallback(ProducerScope producerScope);

    public abstract TileSpec getSpec();

    public final void sendAdd(ProducerScope producerScope) {
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new AutoAddSignal.Add(getSpec(), -1));
    }
}
