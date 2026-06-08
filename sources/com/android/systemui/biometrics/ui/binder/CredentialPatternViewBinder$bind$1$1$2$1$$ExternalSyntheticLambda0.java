package com.android.systemui.biometrics.ui.binder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternView;
import com.android.systemui.biometrics.domain.interactor.CredentialStatus;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModelKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CredentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ CredentialViewModel f$0;
    public /* synthetic */ LockPatternView f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ CredentialHeaderViewModel f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CredentialViewModel credentialViewModel = this.f$0;
        LockPatternView lockPatternView = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        CredentialHeaderViewModel credentialHeaderViewModel = this.f$3;
        List list = (List) obj;
        byte bByteValue = ((Byte) obj2).byteValue();
        if (list.size() < 4) {
            PromptCredentialInteractor promptCredentialInteractor = credentialViewModel.promptCredentialInteractor;
            CredentialStatus.Fail.Error error = new CredentialStatus.Fail.Error(CredentialViewModelKt.asBadCredentialErrorMessage(credentialViewModel.applicationContext, Reflection.getOrCreateKotlinClass(BiometricPromptRequest.Credential.Pattern.class)), 6);
            StateFlowImpl stateFlowImpl = promptCredentialInteractor._verificationError;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, error);
        } else {
            lockPatternView.setEnabled(false);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CredentialPatternViewBinder$bind$1$1$2$1$1$1(credentialViewModel, list, bByteValue, credentialHeaderViewModel, null), 7);
        }
        return Unit.INSTANCE;
    }
}
