package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SatelliteManager $sm;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1(SatelliteManager satelliteManager, DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceBasedSatelliteRepositoryImpl;
        this.$sm = satelliteManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1 deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1 = new DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1(this.$sm, this.this$0, continuation);
        deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1.L$0 = obj;
        return deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(1:(3:6|22|23)(2:7|8))(1:9))(3:10|(1:13)|21)|14|24|15|19) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0088, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
    
        com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.Companion.access$e(r10.this$0.logBuffer, "error registering for provisioning state callback", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b2, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r7, r10) == r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L2e
            if (r2 == r4) goto L26
            if (r2 != r3) goto L1e
            java.lang.Object r0 = r10.L$2
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref$BooleanRef) r0
            java.lang.Object r10 = r10.L$1
            android.telephony.satellite.SatelliteProvisionStateCallback r10 = (android.telephony.satellite.SatelliteProvisionStateCallback) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb5
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            java.lang.Object r2 = r10.L$1
            kotlinx.coroutines.channels.ProducerScope r2 = (kotlinx.coroutines.channels.ProducerScope) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4a
        L2e:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r11 = r10.this$0
            android.telephony.satellite.SatelliteManager r2 = r10.$sm
            r10.L$0 = r0
            r10.L$1 = r0
            r10.label = r4
            kotlinx.coroutines.CoroutineDispatcher r6 = r11.bgDispatcher
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2 r7 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2
            r7.<init>(r2, r11, r5)
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r10)
            if (r11 != r1) goto L49
            goto Lb4
        L49:
            r2 = r0
        L4a:
            kotlinx.coroutines.channels.ProducerCoroutine r2 = (kotlinx.coroutines.channels.ProducerCoroutine) r2
            r2.mo2676trySendJP2dKIU(r11)
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1 r11 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r2 = r10.this$0
            r11.<init>()
            r11.this$0 = r2
            r11.$$this$conflatedCallbackFlow = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r6 = r10.this$0     // Catch: java.lang.Exception -> L88
            com.android.systemui.log.LogBuffer r6 = r6.logBuffer     // Catch: java.lang.Exception -> L88
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 r7 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0     // Catch: java.lang.Exception -> L88
            r8 = 9
            r7.<init>(r8)     // Catch: java.lang.Exception -> L88
            java.lang.String r8 = "DeviceBasedSatelliteRepo"
            com.android.systemui.log.core.LogLevel r9 = com.android.systemui.log.core.LogLevel.INFO     // Catch: java.lang.Exception -> L88
            com.android.systemui.log.core.LogMessage r7 = r6.obtain(r8, r9, r7, r5)     // Catch: java.lang.Exception -> L88
            r6.commit(r7)     // Catch: java.lang.Exception -> L88
            android.telephony.satellite.SatelliteManager r6 = r10.$sm     // Catch: java.lang.Exception -> L88
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r7 = r10.this$0     // Catch: java.lang.Exception -> L88
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.bgDispatcher     // Catch: java.lang.Exception -> L88
            java.util.concurrent.Executor r7 = kotlinx.coroutines.ExecutorsKt.asExecutor(r7)     // Catch: java.lang.Exception -> L88
            r6.registerForProvisionStateChanged(r7, r11)     // Catch: java.lang.Exception -> L88
            r2.element = r4     // Catch: java.lang.Exception -> L88
            goto L92
        L88:
            r4 = move-exception
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r6 = r10.this$0
            com.android.systemui.log.LogBuffer r6 = r6.logBuffer
            java.lang.String r7 = "error registering for provisioning state callback"
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.Companion.access$e(r6, r7, r4)
        L92:
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r4 = r10.this$0
            android.telephony.satellite.SatelliteManager r6 = r10.$sm
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$$ExternalSyntheticLambda1 r7 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$$ExternalSyntheticLambda1
            r7.<init>(r3)
            r7.f$0 = r2
            r7.f$3 = r4
            r7.f$1 = r6
            r7.f$2 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.L$0 = r5
            r10.L$1 = r5
            r10.L$2 = r5
            r10.label = r3
            java.lang.Object r10 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r7, r10)
            if (r10 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
