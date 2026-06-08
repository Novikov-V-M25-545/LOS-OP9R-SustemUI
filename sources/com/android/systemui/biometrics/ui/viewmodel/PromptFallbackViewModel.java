package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$3;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptFallbackViewModel {
    public final PromptSelectorInteractorImpl$special$$inlined$map$3 credentialKind;
    public final PromptFallbackViewModel$special$$inlined$map$1 credentialKindIcon;
    public final PromptFallbackViewModel$special$$inlined$map$1 credentialKindText;
    public final PromptRepositoryImpl$special$$inlined$map$1 fallbackOptions;
    public final PromptFallbackViewModel$special$$inlined$map$1 icCredentialButtonEnabled;
    public final PromptFallbackViewModel$special$$inlined$map$1 icCredentialSubtitle;
    public final PromptFallbackViewModel$special$$inlined$map$1 icShowFooter;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 showCredential;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 showManageIdentityCheck;
    public final ReadonlySharedFlow watchRangingState;

    public PromptFallbackViewModel(PromptSelectorInteractorImpl promptSelectorInteractorImpl) {
        ReadonlySharedFlow readonlySharedFlow = promptSelectorInteractorImpl.watchRangingState;
        this.watchRangingState = readonlySharedFlow;
        this.fallbackOptions = promptSelectorInteractorImpl.fallbackOptions;
        Flow flow = promptSelectorInteractorImpl.isIdentityCheckActive;
        Flow flow2 = promptSelectorInteractorImpl.isCredentialAllowed;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$3 = promptSelectorInteractorImpl.credentialKind;
        this.credentialKind = promptSelectorInteractorImpl$special$$inlined$map$3;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$1 = new PromptFallbackViewModel$special$$inlined$map$1(0);
        promptFallbackViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        this.icCredentialButtonEnabled = promptFallbackViewModel$special$$inlined$map$1;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$12 = new PromptFallbackViewModel$special$$inlined$map$1(1);
        promptFallbackViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        this.icCredentialSubtitle = promptFallbackViewModel$special$$inlined$map$12;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$13 = new PromptFallbackViewModel$special$$inlined$map$1(2);
        promptFallbackViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        this.icShowFooter = promptFallbackViewModel$special$$inlined$map$13;
        this.showCredential = FlowKt.flowCombine(flow2, flow, new PromptFallbackViewModel$showCredential$1(3, null));
        this.showManageIdentityCheck = FlowKt.flowCombine(flow2, flow, new PromptFallbackViewModel$showManageIdentityCheck$1(3, null));
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$14 = new PromptFallbackViewModel$special$$inlined$map$1(3);
        promptFallbackViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$3;
        VarHandle.storeStoreFence();
        this.credentialKindIcon = promptFallbackViewModel$special$$inlined$map$14;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$15 = new PromptFallbackViewModel$special$$inlined$map$1(4);
        promptFallbackViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$3;
        VarHandle.storeStoreFence();
        this.credentialKindText = promptFallbackViewModel$special$$inlined$map$15;
    }
}
