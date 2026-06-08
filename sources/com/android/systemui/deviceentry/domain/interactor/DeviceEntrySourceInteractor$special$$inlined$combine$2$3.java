package com.android.systemui.deviceentry.domain.interactor;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.phone.DozeScrimController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntrySourceInteractor$special$$inlined$combine$2$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ DozeScrimController $dozeScrimController$inlined;
    final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntrySourceInteractor$special$$inlined$combine$2$3(Continuation continuation, KeyguardUpdateMonitor keyguardUpdateMonitor, DozeScrimController dozeScrimController) {
        super(3, continuation);
        this.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
        this.$dozeScrimController$inlined = dozeScrimController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntrySourceInteractor$special$$inlined$combine$2$3 deviceEntrySourceInteractor$special$$inlined$combine$2$3 = new DeviceEntrySourceInteractor$special$$inlined$combine$2$3((Continuation) obj3, this.$keyguardUpdateMonitor$inlined, this.$dozeScrimController$inlined);
        deviceEntrySourceInteractor$special$$inlined$combine$2$3.L$0 = (FlowCollector) obj;
        deviceEntrySourceInteractor$special$$inlined$combine$2$3.L$1 = (Object[]) obj2;
        return deviceEntrySourceInteractor$special$$inlined$combine$2$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r13.L$1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r13.label
            r4 = 1
            if (r3 == 0) goto L1e
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9f
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1e:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = 0
            r3 = r1[r14]
            r5 = r1[r4]
            r6 = 2
            r7 = r1[r6]
            r8 = 3
            r9 = r1[r8]
            r10 = 4
            r10 = r1[r10]
            r11 = 5
            r1 = r1[r11]
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            java.util.Set r9 = (java.util.Set) r9
            com.android.compose.animation.scene.SceneKey r7 = (com.android.compose.animation.scene.SceneKey) r7
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            com.android.keyguard.KeyguardUpdateMonitor r12 = r13.$keyguardUpdateMonitor$inlined
            boolean r10 = r12.isUnlockingWithBiometricAllowed(r10)
            com.android.keyguard.KeyguardUpdateMonitor r12 = r13.$keyguardUpdateMonitor$inlined
            boolean r12 = r12.mDeviceInteractive
            if (r12 != 0) goto L6b
            com.android.systemui.statusbar.phone.DozeScrimController r14 = r13.$dozeScrimController$inlined
            com.android.systemui.statusbar.phone.DozeServiceHost$1 r14 = r14.mPulseCallback
            if (r14 == 0) goto L60
            if (r10 == 0) goto L60
            r14 = r6
            goto L8c
        L60:
            if (r10 != 0) goto L69
            boolean r14 = r5.isSecure
            if (r14 != 0) goto L67
            goto L69
        L67:
            r14 = r8
            goto L8c
        L69:
            r14 = r4
            goto L8c
        L6b:
            if (r10 == 0) goto L77
            com.android.compose.animation.scene.SceneKey r5 = com.android.systemui.scene.shared.model.Scenes.Dream
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r5 == 0) goto L77
            r14 = 6
            goto L8c
        L77:
            if (r1 == 0) goto L7d
            if (r10 == 0) goto L7d
            r14 = 7
            goto L8c
        L7d:
            if (r10 == 0) goto L81
            r14 = r11
            goto L8c
        L81:
            com.android.compose.animation.scene.OverlayKey r1 = com.android.systemui.scene.shared.model.Overlays.Bouncer
            boolean r1 = r9.contains(r1)
            if (r1 != 0) goto L8c
            if (r3 != 0) goto L8c
            goto L67
        L8c:
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r14)
            r14 = 0
            r13.L$0 = r14
            r13.L$1 = r14
            r13.label = r4
            java.lang.Object r13 = r0.emit(r1, r13)
            if (r13 != r2) goto L9f
            return r2
        L9f:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntrySourceInteractor$special$$inlined$combine$2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
