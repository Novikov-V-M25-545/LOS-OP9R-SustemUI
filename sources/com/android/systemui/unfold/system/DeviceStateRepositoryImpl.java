package com.android.systemui.unfold.system;

import com.android.systemui.unfold.updates.FoldProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceStateRepositoryImpl {
    public Executor executor;
    public FoldProvider foldProvider;

    /* JADX INFO: renamed from: com.android.systemui.unfold.system.DeviceStateRepositoryImpl$isFolded$1, reason: invalid class name */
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
            AnonymousClass1 anonymousClass1 = DeviceStateRepositoryImpl.this.new AnonymousClass1(continuation);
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
                DeviceStateRepositoryImpl$isFolded$1$callback$1 deviceStateRepositoryImpl$isFolded$1$callback$1 = new DeviceStateRepositoryImpl$isFolded$1$callback$1();
                deviceStateRepositoryImpl$isFolded$1$callback$1.$$this$callbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceStateRepositoryImpl deviceStateRepositoryImpl = DeviceStateRepositoryImpl.this;
                deviceStateRepositoryImpl.foldProvider.registerCallback(deviceStateRepositoryImpl$isFolded$1$callback$1, deviceStateRepositoryImpl.executor);
                DeviceStateRepositoryImpl deviceStateRepositoryImpl2 = DeviceStateRepositoryImpl.this;
                DeviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0 deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0 = new DeviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0();
                deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0.f$0 = deviceStateRepositoryImpl2;
                deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0.f$1 = deviceStateRepositoryImpl$isFolded$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public final Flow isFolded() {
        return FlowKt.buffer$default(FlowKt.callbackFlow(new AnonymousClass1(null)), -1, 2);
    }
}
