package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricStatusInteractorImpl$sfpsAuthenticationReason$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ BiometricStatusInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(BiometricStatusInteractorImpl biometricStatusInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricStatusInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricStatusInteractorImpl$sfpsAuthenticationReason$1 biometricStatusInteractorImpl$sfpsAuthenticationReason$1 = new BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(this.this$0, (Continuation) obj3);
        biometricStatusInteractorImpl$sfpsAuthenticationReason$1.L$0 = (AuthenticationReason) obj;
        biometricStatusInteractorImpl$sfpsAuthenticationReason$1.L$1 = (FingerprintSensorType) obj2;
        return biometricStatusInteractorImpl$sfpsAuthenticationReason$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r3.equals("com.android.settings.biometrics.fingerprint.FingerprintSettings") != false) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            com.android.systemui.biometrics.shared.model.AuthenticationReason r0 = (com.android.systemui.biometrics.shared.model.AuthenticationReason) r0
            java.lang.Object r1 = r3.L$1
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r1 = (com.android.systemui.biometrics.shared.model.FingerprintSensorType) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r3.label
            if (r2 != 0) goto L58
            kotlin.ResultKt.throwOnFailure(r4)
            r1.getClass()
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r4 = com.android.systemui.biometrics.shared.model.FingerprintSensorType.POWER_BUTTON
            if (r1 != r4) goto L55
            com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractorImpl r3 = r3.this$0
            android.app.ActivityTaskManager r3 = r3.activityTaskManager
            com.android.systemui.biometrics.shared.model.AuthenticationReason$DeviceEntryAuthentication r4 = com.android.systemui.biometrics.shared.model.AuthenticationReason.DeviceEntryAuthentication.INSTANCE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r4 == 0) goto L25
            goto L55
        L25:
            com.android.systemui.biometrics.shared.model.AuthenticationReason$SettingsAuthentication r4 = new com.android.systemui.biometrics.shared.model.AuthenticationReason$SettingsAuthentication
            com.android.systemui.biometrics.shared.model.AuthenticationReason$SettingsOperations r1 = com.android.systemui.biometrics.shared.model.AuthenticationReason.SettingsOperations.OTHER
            r4.<init>(r1)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r4 == 0) goto L54
            r4 = 1
            java.util.List r3 = r3.getTasks(r4)
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            android.app.ActivityManager$RunningTaskInfo r3 = (android.app.ActivityManager.RunningTaskInfo) r3
            if (r3 == 0) goto L49
            android.content.ComponentName r3 = r3.topActivity
            if (r3 == 0) goto L49
            java.lang.String r3 = r3.getClassName()
            if (r3 != 0) goto L4b
        L49:
            java.lang.String r3 = ""
        L4b:
            java.lang.String r4 = "com.android.settings.biometrics.fingerprint.FingerprintSettings"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L54
            goto L55
        L54:
            return r0
        L55:
            com.android.systemui.biometrics.shared.model.AuthenticationReason$NotRunning r3 = com.android.systemui.biometrics.shared.model.AuthenticationReason.NotRunning.INSTANCE
            return r3
        L58:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractorImpl$sfpsAuthenticationReason$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
