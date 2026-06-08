package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CredentialViewModel$isCredentialAllowed$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CredentialViewModel$isCredentialAllowed$1 credentialViewModel$isCredentialAllowed$1 = new CredentialViewModel$isCredentialAllowed$1(3, (Continuation) obj3);
        credentialViewModel$isCredentialAllowed$1.L$0 = (BiometricPromptRequest.Credential) obj;
        credentialViewModel$isCredentialAllowed$1.L$1 = (WatchRangingState) obj2;
        return credentialViewModel$isCredentialAllowed$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r0 = (com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential) r0
            java.lang.Object r1 = r3.L$1
            com.android.systemui.biometrics.shared.model.WatchRangingState r1 = (com.android.systemui.biometrics.shared.model.WatchRangingState) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r3.label
            if (r3 != 0) goto L27
            kotlin.ResultKt.throwOnFailure(r4)
            if (r0 == 0) goto L21
            boolean r3 = r0.credentialRequested
            r4 = 1
            if (r3 != r4) goto L21
            com.android.systemui.biometrics.shared.model.WatchRangingState r3 = com.android.systemui.biometrics.shared.model.WatchRangingState.WATCH_RANGING_SUCCESSFUL
            if (r1 == r3) goto L22
            boolean r3 = r0.credentialAllowed
            if (r3 == 0) goto L21
            goto L22
        L21:
            r4 = 0
        L22:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            return r3
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$isCredentialAllowed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
