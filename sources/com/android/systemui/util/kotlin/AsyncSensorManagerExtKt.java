package com.android.systemui.util.kotlin;

import android.hardware.Sensor;
import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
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
public abstract class AsyncSensorManagerExtKt {

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.AsyncSensorManagerExtKt$observeTriggerSensor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Sensor $sensor;
        final /* synthetic */ AsyncSensorManager $this_observeTriggerSensor;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AsyncSensorManager asyncSensorManager, Sensor sensor, Continuation continuation) {
            super(2, continuation);
            this.$this_observeTriggerSensor = asyncSensorManager;
            this.$sensor = sensor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_observeTriggerSensor, this.$sensor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.hardware.TriggerEventListener, com.android.systemui.util.kotlin.AsyncSensorManagerExtKt$observeTriggerSensor$1$callback$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final AsyncSensorManager asyncSensorManager = this.$this_observeTriggerSensor;
                final Sensor sensor = this.$sensor;
                ?? r4 = new TriggerEventListener() { // from class: com.android.systemui.util.kotlin.AsyncSensorManagerExtKt$observeTriggerSensor$1$callback$1
                    @Override // android.hardware.TriggerEventListener
                    public final void onTrigger(TriggerEvent triggerEvent) {
                        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Unit.INSTANCE);
                        if (atomicBoolean.getAndSet(false)) {
                            AtomicBoolean atomicBoolean2 = atomicBoolean;
                            AsyncSensorManager asyncSensorManager2 = asyncSensorManager;
                            Sensor sensor2 = sensor;
                            if (atomicBoolean2.compareAndSet(false, true)) {
                                asyncSensorManager2.requestTriggerSensor(this, sensor2);
                            }
                        }
                    }
                };
                AsyncSensorManager asyncSensorManager2 = this.$this_observeTriggerSensor;
                Sensor sensor2 = this.$sensor;
                if (atomicBoolean.compareAndSet(false, true)) {
                    asyncSensorManager2.requestTriggerSensor(r4, sensor2);
                }
                AsyncSensorManager asyncSensorManager3 = this.$this_observeTriggerSensor;
                Sensor sensor3 = this.$sensor;
                AsyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0 asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0 = new AsyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0();
                asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0.f$0 = atomicBoolean;
                asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0.f$1 = asyncSensorManager3;
                asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0.f$2 = r4;
                asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0.f$3 = sensor3;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, asyncSensorManagerExtKt$observeTriggerSensor$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public static final Flow observeTriggerSensor(AsyncSensorManager asyncSensorManager, Sensor sensor) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(asyncSensorManager, sensor, null));
    }
}
