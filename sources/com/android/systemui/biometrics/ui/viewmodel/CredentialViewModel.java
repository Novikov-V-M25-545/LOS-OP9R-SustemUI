package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialViewModel {
    public final StateFlowImpl _animateContents;
    public final StateFlowImpl _remainingAttempts;
    public final SharedFlowImpl _validatedAttestation;
    public final ReadonlyStateFlow animateContents;
    public final Context applicationContext;
    public final CredentialViewModel$special$$inlined$map$2 biometricsRequested;
    public final StateFlowImpl currentView;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 errorMessage;
    public final PromptRepositoryImpl$special$$inlined$map$1 fallbackOptions;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 header;
    public final CredentialViewModel$special$$inlined$map$2 inputBoxContentDescription;
    public final CredentialViewModel$special$$inlined$map$2 inputFlags;
    public final PromptCredentialInteractor$special$$inlined$map$1 isBackButtonVisible;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isCredentialAllowed;
    public final ReadonlyStateFlow isShadeInteracted;
    public final MSDLPlayer msdlPlayer;
    public final PromptCredentialInteractor promptCredentialInteractor;
    public final PromptSelectorInteractorImpl promptSelectorInteractor;
    public final ReadonlyStateFlow remainingAttempts;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 showFallbackButton;
    public final CredentialViewModel$special$$inlined$map$2 stealthMode;
    public final ReadonlySharedFlow validatedAttestation;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CredentialViewModel.this.checkCredential(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends ContinuationImpl {
        byte B$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CredentialViewModel.this.checkCredential(null, (byte) 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CredentialViewModel.this.checkCredential(null, this);
        }
    }

    public CredentialViewModel(Context context, PromptCredentialInteractor promptCredentialInteractor, ShadeInteractor shadeInteractor, PromptSelectorInteractorImpl promptSelectorInteractorImpl, MSDLPlayer mSDLPlayer) {
        this.applicationContext = context;
        this.promptCredentialInteractor = promptCredentialInteractor;
        this.promptSelectorInteractor = promptSelectorInteractorImpl;
        this.msdlPlayer = mSDLPlayer;
        Flow flow = promptCredentialInteractor.prompt;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flow, promptSelectorInteractorImpl.watchRangingState, new CredentialViewModel$isCredentialAllowed$1(3, null));
        this.isCredentialAllowed = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        CredentialViewModel$special$$inlined$map$2 credentialViewModel$special$$inlined$map$2 = new CredentialViewModel$special$$inlined$map$2(1);
        credentialViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.header = FlowKt.combine(credentialViewModel$special$$inlined$map$2, promptCredentialInteractor.showTitleOnly, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, promptCredentialInteractor.credentialKind, new CredentialViewModel$header$1(this, null));
        this.isShadeInteracted = ((ShadeInteractorImpl) shadeInteractor).isUserInteracting;
        this.isBackButtonVisible = promptCredentialInteractor.isCredentialOnly;
        CredentialViewModel$special$$inlined$map$2 credentialViewModel$special$$inlined$map$22 = new CredentialViewModel$special$$inlined$map$2(0);
        credentialViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.inputFlags = credentialViewModel$special$$inlined$map$22;
        CredentialViewModel$special$$inlined$map$2 credentialViewModel$special$$inlined$map$23 = new CredentialViewModel$special$$inlined$map$2(2);
        credentialViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.inputBoxContentDescription = credentialViewModel$special$$inlined$map$23;
        CredentialViewModel$special$$inlined$map$2 credentialViewModel$special$$inlined$map$24 = new CredentialViewModel$special$$inlined$map$2(3);
        credentialViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.stealthMode = credentialViewModel$special$$inlined$map$24;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._animateContents = stateFlowImplMutableStateFlow;
        this.animateContents = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.errorMessage = FlowKt.flowCombine(promptCredentialInteractor.verificationError, flow, new CredentialViewModel$errorMessage$1(this, null));
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._validatedAttestation = sharedFlowImplMutableSharedFlow$default;
        this.validatedAttestation = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(new RemainingAttempts());
        this._remainingAttempts = stateFlowImplMutableStateFlow2;
        this.remainingAttempts = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        CredentialViewModel$special$$inlined$map$2 credentialViewModel$special$$inlined$map$25 = new CredentialViewModel$special$$inlined$map$2(4);
        credentialViewModel$special$$inlined$map$25.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.biometricsRequested = credentialViewModel$special$$inlined$map$25;
        this.currentView = promptSelectorInteractorImpl.currentView;
        PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$1 = promptCredentialInteractor.fallbackOptions;
        this.fallbackOptions = promptRepositoryImpl$special$$inlined$map$1;
        this.showFallbackButton = FlowKt.flowCombine(credentialViewModel$special$$inlined$map$25, promptRepositoryImpl$special$$inlined$map$1, new CredentialViewModel$showFallbackButton$1(3, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r10.checkCredential((com.android.systemui.biometrics.domain.interactor.CredentialStatus) r13, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkCredential(java.lang.CharSequence r11, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r8 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L4d
            if (r1 == r2) goto L3d
            if (r1 != r8) goto L35
            java.lang.Object r10 = r6.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r10 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r10
            java.lang.Object r10 = r6.L$0
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L7c
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            java.lang.Object r10 = r6.L$2
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel r10 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel) r10
            java.lang.Object r11 = r6.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r11 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r11
            java.lang.Object r11 = r6.L$0
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6b
        L4d:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl r12 = (com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl) r12
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r12 = r12.request
            r6.L$0 = r9
            r6.L$1 = r9
            r6.L$2 = r10
            r6.label = r2
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r1 = r10.promptCredentialInteractor
            r4 = 0
            r5 = 0
            r7 = 12
            r3 = r11
            r2 = r12
            java.lang.Object r13 = com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor.checkCredential$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L6b
            goto L7b
        L6b:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r13 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r13
            r6.L$0 = r9
            r6.L$1 = r9
            r6.L$2 = r9
            r6.label = r8
            java.lang.Object r10 = r10.checkCredential(r13, r6)
            if (r10 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(java.lang.CharSequence, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (r10.checkCredential((com.android.systemui.biometrics.domain.interactor.CredentialStatus) r14, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkCredential(java.util.List r11, byte r12, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass2
            if (r0 == 0) goto L14
            r0 = r14
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2 r0 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2 r0 = new com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$2
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r8 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L4f
            if (r1 == r2) goto L3d
            if (r1 != r8) goto L35
            java.lang.Object r10 = r6.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r10 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r10
            java.lang.Object r10 = r6.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L81
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            byte r12 = r6.B$0
            java.lang.Object r10 = r6.L$2
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel r10 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel) r10
            java.lang.Object r11 = r6.L$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r11 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r11
            java.lang.Object r11 = r6.L$0
            java.util.List r11 = (java.util.List) r11
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6e
        L4f:
            kotlin.ResultKt.throwOnFailure(r14)
            com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl r13 = (com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl) r13
            com.android.systemui.biometrics.domain.model.BiometricPromptRequest$Credential r13 = r13.request
            byte r5 = (byte) r12
            r6.L$0 = r9
            r6.L$1 = r9
            r6.L$2 = r10
            r6.B$0 = r12
            r6.label = r2
            com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor r1 = r10.promptCredentialInteractor
            r3 = 0
            r7 = 2
            r4 = r11
            r2 = r13
            java.lang.Object r14 = com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor.checkCredential$default(r1, r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L6e
            goto L80
        L6e:
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r14 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r14
            r6.L$0 = r9
            r6.L$1 = r9
            r6.L$2 = r9
            r6.B$0 = r12
            r6.label = r8
            java.lang.Object r10 = r10.checkCredential(r14, r6)
            if (r10 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(java.util.List, byte, com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r8.emit(r9, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r8.emit(null, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        if (r8.emit(null, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkCredential(com.android.systemui.biometrics.domain.interactor.CredentialStatus r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$3 r0 = (com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$3 r0 = new com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel$checkCredential$3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            kotlinx.coroutines.flow.StateFlowImpl r5 = r8._remainingAttempts
            r6 = 3
            r7 = 0
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L46
            if (r2 == r3) goto L3d
            if (r2 != r6) goto L35
            java.lang.Object r8 = r0.L$0
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r8 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto La6
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r8 = r0.L$0
            r9 = r8
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r9 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L81
        L46:
            java.lang.Object r8 = r0.L$0
            com.android.systemui.biometrics.domain.interactor.CredentialStatus r8 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L66
        L4e:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r9 instanceof com.android.systemui.biometrics.domain.interactor.CredentialStatus$Success$Verified
            kotlinx.coroutines.flow.SharedFlowImpl r8 = r8._validatedAttestation
            if (r10 == 0) goto L72
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Success$Verified r9 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus$Success$Verified) r9
            byte[] r9 = r9.hat
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L66
            goto La5
        L66:
            com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts r8 = new com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts
            r8.<init>()
            r5.getClass()
            r5.updateState(r7, r8)
            goto Lb1
        L72:
            boolean r10 = r9 instanceof com.android.systemui.biometrics.domain.interactor.CredentialStatus.Fail.Error
            if (r10 == 0) goto L97
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r8 = r8.emit(r7, r0)
            if (r8 != r1) goto L81
            goto La5
        L81:
            com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts r8 = new com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts
            com.android.systemui.biometrics.domain.interactor.CredentialStatus$Fail$Error r9 = (com.android.systemui.biometrics.domain.interactor.CredentialStatus.Fail.Error) r9
            java.lang.Integer r10 = r9.remainingAttempts
            java.lang.String r9 = r9.urgentMessage
            if (r9 != 0) goto L8d
            java.lang.String r9 = ""
        L8d:
            r8.<init>(r10, r9)
            r5.getClass()
            r5.updateState(r7, r8)
            goto Lb1
        L97:
            boolean r9 = r9 instanceof com.android.systemui.biometrics.domain.interactor.CredentialStatus.Fail.Throttled
            if (r9 == 0) goto Lb4
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = r8.emit(r7, r0)
            if (r8 != r1) goto La6
        La5:
            return r1
        La6:
            com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts r8 = new com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts
            r8.<init>()
            r5.getClass()
            r5.updateState(r7, r8)
        Lb1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lb4:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel.checkCredential(com.android.systemui.biometrics.domain.interactor.CredentialStatus, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
