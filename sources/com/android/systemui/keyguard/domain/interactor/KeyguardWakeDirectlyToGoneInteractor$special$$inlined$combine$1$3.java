package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ KeyguardInteractor $keyguardInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3(KeyguardInteractor keyguardInteractor, Continuation continuation) {
        super(3, continuation);
        this.$keyguardInteractor$inlined = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3 keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3(this.$keyguardInteractor$inlined, (Continuation) obj3);
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r10.L$1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r10.label
            r4 = 1
            if (r3 == 0) goto L1e
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8e
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            r3 = r1[r11]
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r5 = r1[r4]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = 2
            r6 = r1[r6]
            com.android.systemui.keyguard.shared.model.BiometricUnlockModel r6 = (com.android.systemui.keyguard.shared.model.BiometricUnlockModel) r6
            r7 = 3
            r7 = r1[r7]
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r8 = 4
            r8 = r1[r8]
            com.android.systemui.keyguard.shared.model.KeyguardState r8 = (com.android.systemui.keyguard.shared.model.KeyguardState) r8
            r9 = 5
            r1 = r1[r9]
            com.android.systemui.keyguard.shared.model.TransitionStep r1 = (com.android.systemui.keyguard.shared.model.TransitionStep) r1
            if (r3 == 0) goto L7b
            if (r5 != 0) goto L7b
            com.android.systemui.keyguard.shared.model.BiometricUnlockMode$Companion r3 = com.android.systemui.keyguard.shared.model.BiometricUnlockMode.Companion
            com.android.systemui.keyguard.shared.model.BiometricUnlockMode r5 = r6.mode
            r3.getClass()
            java.util.Set r3 = com.android.systemui.keyguard.shared.model.BiometricUnlockMode.wakeAndUnlockModes
            boolean r3 = r3.contains(r5)
            if (r3 != 0) goto L7b
            if (r7 != 0) goto L7b
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = com.android.systemui.keyguard.shared.model.KeyguardState.DREAMING
            if (r8 != r3) goto L73
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r3 = r10.$keyguardInteractor$inlined
            kotlinx.coroutines.flow.StateFlowImpl r3 = r3.isKeyguardDismissible
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L7b
        L73:
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            if (r8 != r3) goto L7c
            com.android.systemui.keyguard.shared.model.KeyguardState r1 = r1.to
            if (r1 != r3) goto L7c
        L7b:
            r11 = r4
        L7c:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r1 = 0
            r10.L$0 = r1
            r10.L$1 = r1
            r10.label = r4
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L8e
            return r2
        L8e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
