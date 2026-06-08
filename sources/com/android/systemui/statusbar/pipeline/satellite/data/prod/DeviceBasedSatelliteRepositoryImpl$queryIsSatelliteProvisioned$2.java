package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ SatelliteManager $sm;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2(SatelliteManager satelliteManager, DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceBasedSatelliteRepositoryImpl;
        this.$sm = satelliteManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2(this.$sm, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.this$0;
        SatelliteManager satelliteManager = this.$sm;
        this.L$0 = deviceBasedSatelliteRepositoryImpl;
        this.L$1 = satelliteManager;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl.initCancellability();
        DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1 deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1 = new DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1();
        deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1.this$0 = deviceBasedSatelliteRepositoryImpl;
        deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        LogBuffer logBuffer = deviceBasedSatelliteRepositoryImpl.logBuffer;
        logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$1.INSTANCE, null));
        try {
            satelliteManager.requestIsProvisioned(ExecutorsKt.asExecutor(deviceBasedSatelliteRepositoryImpl.bgDispatcher), deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1);
        } catch (Exception e) {
            DeviceBasedSatelliteRepositoryImpl.Companion.access$e(deviceBasedSatelliteRepositoryImpl.logBuffer, "Exception while calling SatelliteManager.requestIsProvisioned:", e);
            cancellableContinuationImpl.resumeWith(Boolean.FALSE);
        }
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
