package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.domain.model.BiometricOperationInfo;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptSelectorInteractorImpl$special$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptSelectorInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptSelectorInteractorImpl$special$$inlined$combine$1$3(PromptSelectorInteractorImpl promptSelectorInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptSelectorInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptSelectorInteractorImpl$special$$inlined$combine$1$3 promptSelectorInteractorImpl$special$$inlined$combine$1$3 = new PromptSelectorInteractorImpl$special$$inlined$combine$1$3(this.this$0, (Continuation) obj3);
        promptSelectorInteractorImpl$special$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        promptSelectorInteractorImpl$special$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return promptSelectorInteractorImpl$special$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BiometricPromptRequest.Biometric biometric;
        String string;
        String string2;
        String string3;
        String string4;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            BiometricModalities biometricModalities = (BiometricModalities) objArr[5];
            String str = (String) obj6;
            Integer num = (Integer) obj4;
            Long l = (Long) obj3;
            PromptInfo promptInfo = (PromptInfo) obj2;
            if (promptInfo == null || num == null || l == null || str == null) {
                biometric = null;
            } else {
                int iIntValue = num.intValue();
                BiometricUserInfo biometricUserInfo = new BiometricUserInfo(iIntValue, this.this$0.credentialInteractor.userManager.getCredentialOwnerProfile(num.intValue()), iIntValue);
                BiometricOperationInfo biometricOperationInfo = new BiometricOperationInfo(l.longValue());
                CharSequence title = promptInfo.getTitle();
                String str2 = (title == null || (string4 = title.toString()) == null) ? "" : string4;
                CharSequence subtitle = promptInfo.getSubtitle();
                String str3 = (subtitle == null || (string3 = subtitle.toString()) == null) ? "" : string3;
                CharSequence description = promptInfo.getDescription();
                biometric = new BiometricPromptRequest.Biometric(str2, str3, (description == null || (string2 = description.toString()) == null) ? "" : string2, promptInfo.getContentView(), biometricUserInfo, biometricOperationInfo, promptInfo.isShowEmergencyCallButton());
                biometric.modalities = biometricModalities;
                biometric.opPackageName = str;
                biometric.logoBitmap = promptInfo.getLogo();
                biometric.logoDescription = promptInfo.getLogoDescription();
                CharSequence negativeButtonText = promptInfo.getNegativeButtonText();
                if (negativeButtonText == null || (string = negativeButtonText.toString()) == null) {
                    string = "";
                }
                biometric.negativeButtonText = string;
                biometric.componentNameForConfirmDeviceCredentialActivity = promptInfo.getRealCallerForConfirmDeviceCredentialActivity();
                biometric.allowBackgroundAuthentication = promptInfo.isAllowBackgroundAuthentication();
                biometric.fallbackOptions = promptInfo.getFallbackOptions();
                VarHandle.storeStoreFence();
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(biometric, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
