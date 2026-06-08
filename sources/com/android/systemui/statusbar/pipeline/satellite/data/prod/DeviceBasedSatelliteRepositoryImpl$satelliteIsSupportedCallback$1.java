package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceBasedSatelliteRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 = new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(this.this$0, continuation);
        deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1.L$0 = obj;
        return deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.this$0;
            DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 = new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1();
            deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1.this$0 = deviceBasedSatelliteRepositoryImpl;
            deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            try {
                LogBuffer logBuffer = this.this$0.logBuffer;
                logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(7), null));
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl2 = this.this$0;
                deviceBasedSatelliteRepositoryImpl2.satelliteManager.registerForSupportedStateChanged(ExecutorsKt.asExecutor(deviceBasedSatelliteRepositoryImpl2.bgDispatcher), deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1);
                ref$BooleanRef.element = true;
            } catch (Exception e) {
                DeviceBasedSatelliteRepositoryImpl.Companion.access$e(this.this$0.logBuffer, "error registering for supported state change", e);
            }
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl3 = this.this$0;
            DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0(1);
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$1 = deviceBasedSatelliteRepositoryImpl3;
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$2 = deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
