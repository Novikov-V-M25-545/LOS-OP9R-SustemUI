package com.android.systemui.deviceentry.ui.binder;

import com.android.systemui.util.sensors.AsyncSensorManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LiftToRunFaceAuthBinder$init$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LiftToRunFaceAuthBinder this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.binder.LiftToRunFaceAuthBinder$init$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ LiftToRunFaceAuthBinder this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Boolean bool = (Boolean) obj;
            boolean zBooleanValue = bool.booleanValue();
            LiftToRunFaceAuthBinder liftToRunFaceAuthBinder = this.this$0;
            AsyncSensorManager asyncSensorManager = liftToRunFaceAuthBinder.asyncSensorManager;
            LiftToRunFaceAuthBinder$listener$1 liftToRunFaceAuthBinder$listener$1 = liftToRunFaceAuthBinder.listener;
            StateFlowImpl stateFlowImpl = liftToRunFaceAuthBinder.isListening;
            if (liftToRunFaceAuthBinder.pickupSensor != null && zBooleanValue != ((Boolean) stateFlowImpl.getValue()).booleanValue()) {
                stateFlowImpl.updateState(null, bool);
                if (zBooleanValue) {
                    asyncSensorManager.requestTriggerSensor(liftToRunFaceAuthBinder$listener$1, liftToRunFaceAuthBinder.pickupSensor);
                } else {
                    asyncSensorManager.cancelTriggerSensor(liftToRunFaceAuthBinder$listener$1, liftToRunFaceAuthBinder.pickupSensor);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiftToRunFaceAuthBinder$init$1(LiftToRunFaceAuthBinder liftToRunFaceAuthBinder, Continuation continuation) {
        super(2, continuation);
        this.this$0 = liftToRunFaceAuthBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LiftToRunFaceAuthBinder$init$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LiftToRunFaceAuthBinder$init$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LiftToRunFaceAuthBinder liftToRunFaceAuthBinder = this.this$0;
            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = liftToRunFaceAuthBinder.listenForPickupSensor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = liftToRunFaceAuthBinder;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(anonymousClass1, this) == coroutineSingletons) {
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
