package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CarrierConfigCoreStartable implements CoreStartable {
    public final CarrierConfigRepositoryImpl carrierConfigRepository;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigCoreStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CarrierConfigCoreStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            CarrierConfigRepositoryImpl carrierConfigRepositoryImpl = CarrierConfigCoreStartable.this.carrierConfigRepository;
            this.label = 1;
            carrierConfigRepositoryImpl.isListening = true;
            CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 = carrierConfigRepositoryImpl.carrierConfigStream;
            CarrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2 carrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2 = new CarrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2();
            carrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2.this$0 = carrierConfigRepositoryImpl;
            VarHandle.storeStoreFence();
            Object objCollect = carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1.collect(carrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    public CarrierConfigCoreStartable(CarrierConfigRepositoryImpl carrierConfigRepositoryImpl, CoroutineScope coroutineScope) {
        this.carrierConfigRepository = carrierConfigRepositoryImpl;
        this.scope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
