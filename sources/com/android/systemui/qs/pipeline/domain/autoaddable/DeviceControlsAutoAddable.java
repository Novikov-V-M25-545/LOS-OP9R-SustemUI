package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl$setCallback$1;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Optional;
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
public final class DeviceControlsAutoAddable implements AutoAddable {
    public final DeviceControlsControllerImpl deviceControlsController;
    public final TileSpec spec = TileSpec.Companion.create("controls");
    public final String description = "DeviceControlsAutoAddable (" + AutoAddTracking.Always.INSTANCE + ")";

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.DeviceControlsAutoAddable$autoAddSignal$1, reason: invalid class name */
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
            AnonymousClass1 anonymousClass1 = DeviceControlsAutoAddable.this.new AnonymousClass1(continuation);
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
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceControlsAutoAddable deviceControlsAutoAddable = DeviceControlsAutoAddable.this;
                DeviceControlsAutoAddable$autoAddSignal$1$callback$1 deviceControlsAutoAddable$autoAddSignal$1$callback$1 = new DeviceControlsAutoAddable$autoAddSignal$1$callback$1();
                deviceControlsAutoAddable$autoAddSignal$1$callback$1.this$0 = deviceControlsAutoAddable;
                deviceControlsAutoAddable$autoAddSignal$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceControlsControllerImpl deviceControlsControllerImpl = deviceControlsAutoAddable.deviceControlsController;
                ControlsComponent controlsComponent = deviceControlsControllerImpl.controlsComponent;
                if (controlsComponent.featureEnabled) {
                    deviceControlsControllerImpl.removeCallback();
                    deviceControlsControllerImpl.callback = deviceControlsAutoAddable$autoAddSignal$1$callback$1;
                    if (deviceControlsControllerImpl.secureSettings.getInt(1, "controls_enabled") == 0) {
                        deviceControlsControllerImpl.fireControlsUpdate();
                    } else {
                        Optional optional = controlsComponent.controlsController;
                        DeviceControlsControllerImpl$setCallback$1 deviceControlsControllerImpl$setCallback$1 = new DeviceControlsControllerImpl$setCallback$1(i2);
                        deviceControlsControllerImpl$setCallback$1.this$0 = deviceControlsControllerImpl;
                        VarHandle.storeStoreFence();
                        optional.ifPresent(deviceControlsControllerImpl$setCallback$1);
                        Optional optional2 = controlsComponent.controlsListingController;
                        DeviceControlsControllerImpl$setCallback$1 deviceControlsControllerImpl$setCallback$12 = new DeviceControlsControllerImpl$setCallback$1(0);
                        deviceControlsControllerImpl$setCallback$12.this$0 = deviceControlsControllerImpl;
                        VarHandle.storeStoreFence();
                        optional2.ifPresent(deviceControlsControllerImpl$setCallback$12);
                    }
                } else {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new AutoAddSignal.Remove(deviceControlsAutoAddable.spec));
                }
                DeviceControlsAutoAddable deviceControlsAutoAddable2 = DeviceControlsAutoAddable.this;
                DeviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 deviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 = new DeviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0();
                deviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0.f$0 = deviceControlsAutoAddable2;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public DeviceControlsAutoAddable(DeviceControlsControllerImpl deviceControlsControllerImpl) {
        this.deviceControlsController = deviceControlsControllerImpl;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final Flow autoAddSignal(int i) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final AutoAddTracking getAutoAddTracking() {
        return AutoAddTracking.Always.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public final String getDescription() {
        return this.description;
    }
}
