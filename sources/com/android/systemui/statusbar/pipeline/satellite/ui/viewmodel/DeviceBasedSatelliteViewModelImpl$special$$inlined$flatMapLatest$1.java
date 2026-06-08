package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ LogBuffer $logBuffer$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1(LogBuffer logBuffer, Continuation continuation) {
        super(3, continuation);
        this.$logBuffer$inlined = logBuffer;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 = new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1(this.$logBuffer$inlined, (Continuation) obj3);
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0067, code lost:
    
        if (kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r7, r12) == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r0, r13, r12) != r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r12.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r12.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L2b
            if (r3 == r5) goto L1f
            if (r3 != r4) goto L17
            kotlin.ResultKt.throwOnFailure(r13)
            goto L88
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1f:
            java.lang.Object r0 = r12.L$3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r0 = r12.L$2
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6a
        L2b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r13 = r1.booleanValue()
            if (r13 == 0) goto L71
            com.android.systemui.log.LogBuffer r1 = r12.$logBuffer$inlined
            com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 r7 = com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2.INSTANCE
            java.lang.String r8 = "DeviceBasedSatelliteViewModel"
            com.android.systemui.log.core.LogMessage r3 = r1.obtain(r8, r3, r7, r6)
            long r7 = com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl.DELAY_DURATION
            int r9 = kotlin.time.Duration.$r8$clinit
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS
            long r9 = kotlin.time.Duration.m2665toLongimpl(r7, r9)
            r11 = r3
            com.android.systemui.log.LogMessageImpl r11 = (com.android.systemui.log.LogMessageImpl) r11
            r11.long1 = r9
            r1.commit(r3)
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r0
            r12.L$3 = r6
            r12.Z$0 = r13
            r13 = 0
            r12.I$0 = r13
            r12.label = r5
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r7, r12)
            if (r13 != r2) goto L6a
            goto L87
        L6a:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r13 = kotlinx.coroutines.flow.FlowKt.flowOf(r13)
            goto L77
        L71:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r13 = kotlinx.coroutines.flow.FlowKt.flowOf(r13)
        L77:
            r12.L$0 = r6
            r12.L$1 = r6
            r12.L$2 = r6
            r12.L$3 = r6
            r12.label = r4
            java.lang.Object r12 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r13, r12)
            if (r12 != r2) goto L88
        L87:
            return r2
        L88:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
