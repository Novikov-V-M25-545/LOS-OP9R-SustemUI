package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1 aODPromotedNotificationInteractor$canShowPrivateNotificationContent$1 = new AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1(4, (Continuation) obj4);
        aODPromotedNotificationInteractor$canShowPrivateNotificationContent$1.Z$0 = zBooleanValue;
        aODPromotedNotificationInteractor$canShowPrivateNotificationContent$1.Z$1 = zBooleanValue2;
        aODPromotedNotificationInteractor$canShowPrivateNotificationContent$1.L$0 = (BiometricUnlockModel) obj3;
        return aODPromotedNotificationInteractor$canShowPrivateNotificationContent$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r4.Z$0
            boolean r1 = r4.Z$1
            java.lang.Object r2 = r4.L$0
            com.android.systemui.keyguard.shared.model.BiometricUnlockModel r2 = (com.android.systemui.keyguard.shared.model.BiometricUnlockModel) r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r4.label
            if (r4 != 0) goto L2c
            kotlin.ResultKt.throwOnFailure(r5)
            if (r0 == 0) goto L26
            if (r1 != 0) goto L26
            com.android.systemui.keyguard.shared.model.BiometricUnlockMode$Companion r4 = com.android.systemui.keyguard.shared.model.BiometricUnlockMode.Companion
            com.android.systemui.keyguard.shared.model.BiometricUnlockMode r5 = r2.mode
            r4.getClass()
            java.util.Set r4 = com.android.systemui.keyguard.shared.model.BiometricUnlockMode.dismissesKeyguardModes
            boolean r4 = r4.contains(r5)
            if (r4 != 0) goto L26
            r4 = 1
            goto L27
        L26:
            r4 = 0
        L27:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
