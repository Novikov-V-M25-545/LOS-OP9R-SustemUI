package com.android.systemui.biometrics.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptCredentialInteractor {
    public final StateFlowImpl _verificationError;
    public final CoroutineDispatcher bgDispatcher;
    public final CredentialInteractorImpl credentialInteractor;
    public final ReadonlyStateFlow credentialKind;
    public final PromptRepositoryImpl$special$$inlined$map$1 fallbackOptions;
    public final PromptCredentialInteractor$special$$inlined$map$1 isCredentialOnly;
    public final Flow isShowing;
    public final Flow prompt;
    public final PromptCredentialInteractor$special$$inlined$map$1 showTitleOnly;
    public final ReadonlyStateFlow verificationError;

    public PromptCredentialInteractor(CoroutineDispatcher coroutineDispatcher, PromptRepositoryImpl promptRepositoryImpl, CredentialInteractorImpl credentialInteractorImpl) {
        this.bgDispatcher = coroutineDispatcher;
        this.credentialInteractor = credentialInteractorImpl;
        ReadonlyStateFlow readonlyStateFlow = promptRepositoryImpl.modalities;
        PromptCredentialInteractor$special$$inlined$map$1 promptCredentialInteractor$special$$inlined$map$1 = new PromptCredentialInteractor$special$$inlined$map$1(0);
        promptCredentialInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isCredentialOnly = promptCredentialInteractor$special$$inlined$map$1;
        this.isShowing = promptRepositoryImpl.isShowing;
        ReadonlyStateFlow readonlyStateFlow2 = promptRepositoryImpl.promptInfo;
        PromptCredentialInteractor$special$$inlined$map$1 promptCredentialInteractor$special$$inlined$map$12 = new PromptCredentialInteractor$special$$inlined$map$1(1);
        promptCredentialInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.showTitleOnly = promptCredentialInteractor$special$$inlined$map$12;
        this.fallbackOptions = promptRepositoryImpl.fallbackOptions;
        ReadonlyStateFlow readonlyStateFlow3 = promptRepositoryImpl.promptKind;
        this.credentialKind = readonlyStateFlow3;
        this.prompt = FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlow2, promptRepositoryImpl.challenge, promptRepositoryImpl.userId, readonlyStateFlow3, new PromptCredentialInteractor$prompt$1(this, null)));
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._verificationError = stateFlowImplMutableStateFlow;
        this.verificationError = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public static final BiometricUserInfo access$userInfo(PromptCredentialInteractor promptCredentialInteractor, int i, boolean z) {
        UserInfo profileParent;
        CredentialInteractorImpl credentialInteractorImpl = promptCredentialInteractor.credentialInteractor;
        int credentialOwnerProfile = credentialInteractorImpl.userManager.getCredentialOwnerProfile(i);
        int credentialOwnerProfile2 = (!z || (profileParent = credentialInteractorImpl.userManager.getProfileParent(i)) == null) ? credentialInteractorImpl.userManager.getCredentialOwnerProfile(i) : profileParent.id;
        return new BiometricUserInfo(i, credentialOwnerProfile, credentialOwnerProfile2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$verifyCredential(com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r6, com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential r7, com.android.internal.widget.LockscreenCredential r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1 r0 = (com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1 r0 = new com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 7
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r6 = r0.L$1
            com.android.internal.widget.LockscreenCredential r6 = (com.android.internal.widget.LockscreenCredential) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r6 = (com.android.systemui.biometrics.domain.model.BiometricPromptRequest.Credential) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6c
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 == 0) goto L77
            boolean r9 = r8.isNone()
            if (r9 == 0) goto L48
            goto L77
        L48:
            com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl r9 = r6.credentialInteractor
            r9.getClass()
            com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl$verifyCredential$1 r2 = new com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl$verifyCredential$1
            r2.<init>(r7, r9, r8, r5)
            kotlinx.coroutines.flow.SafeFlow r7 = kotlinx.coroutines.flow.FlowKt.flow(r2)
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$finalStatus$1 r8 = new com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$verifyCredential$finalStatus$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 r6 = kotlinx.coroutines.flow.FlowKt.onEach(r7, r8)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.lastOrNull(r6, r0)
            if (r9 != r1) goto L6c
            return r1
        L6c:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r9 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r9
            if (r9 != 0) goto L76
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error r6 = new com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error
            r6.<init>(r5, r3)
            return r6
        L76:
            return r9
        L77:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error r6 = new com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error
            r6.<init>(r5, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor.access$verifyCredential(com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor, com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential, com.android.internal.widget.LockscreenCredential, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static Object checkCredential$default(PromptCredentialInteractor promptCredentialInteractor, BiometricPromptRequest.Credential credential, CharSequence charSequence, List list, byte b, ContinuationImpl continuationImpl, int i) {
        CharSequence charSequence2 = (i & 2) != 0 ? null : charSequence;
        List list2 = (i & 4) != 0 ? null : list;
        if ((i & 8) != 0) {
            b = 3;
        }
        return BuildersKt.withContext(promptCredentialInteractor.bgDispatcher, new PromptCredentialInteractor$checkCredential$2(credential, charSequence2, list2, b, promptCredentialInteractor, null), continuationImpl);
    }
}
