package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 = new DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1(4, (Continuation) obj4);
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.L$0 = (FlowCollector) obj;
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.L$1 = (FingerprintSensorType) obj2;
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.Z$0 = zBooleanValue;
        return deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r0.emit(r8, r7) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r0.emit(r8, r7) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r7.L$1
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r1 = (com.android.systemui.biometrics.shared.model.FingerprintSensorType) r1
            boolean r2 = r7.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r7.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L23
            if (r4 == r6) goto L1f
            if (r4 != r5) goto L17
            goto L1f
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r8 = com.android.systemui.biometrics.shared.model.FingerprintSensorType.POWER_BUTTON
            r4 = 0
            if (r1 != r8) goto L3e
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            r7.L$0 = r4
            r7.L$1 = r4
            r7.Z$0 = r2
            r7.label = r6
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r3) goto L4f
            goto L4e
        L3e:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.L$0 = r4
            r7.L$1 = r4
            r7.Z$0 = r2
            r7.label = r5
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r3) goto L4f
        L4e:
            return r3
        L4f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
