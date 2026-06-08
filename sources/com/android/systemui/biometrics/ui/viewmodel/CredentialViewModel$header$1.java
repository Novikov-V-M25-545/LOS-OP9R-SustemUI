package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CredentialViewModel$header$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ CredentialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialViewModel$header$1(CredentialViewModel credentialViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = credentialViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        CredentialViewModel$header$1 credentialViewModel$header$1 = new CredentialViewModel$header$1(this.this$0, (Continuation) obj5);
        credentialViewModel$header$1.L$0 = (BiometricPromptRequest.Credential) obj;
        credentialViewModel$header$1.Z$0 = zBooleanValue;
        credentialViewModel$header$1.Z$1 = zBooleanValue2;
        credentialViewModel$header$1.L$1 = (PromptKind) obj4;
        return credentialViewModel$header$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        BiometricPromptRequest.Credential credential = (BiometricPromptRequest.Credential) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        PromptKind promptKind = (PromptKind) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            BiometricUserInfo biometricUserInfo = credential.userInfo;
            return new BiometricPromptHeaderViewModelImpl(credential, biometricUserInfo, credential.title, z ? "" : credential.subtitle, credential.contentView == null ? credential.description : "", !z ? credential.contentView : null, CredentialViewModelKt.access$asLockIcon(biometricUserInfo.deviceCredentialOwnerId, this.this$0.applicationContext), credential.showEmergencyCallButton);
        }
        BiometricUserInfo biometricUserInfo2 = credential.userInfo;
        Context context = this.this$0.applicationContext;
        PromptKind.Pin pin = PromptKind.Pin.INSTANCE;
        boolean zAreEqual = Intrinsics.areEqual(promptKind, pin);
        PromptKind.Password password = PromptKind.Password.INSTANCE;
        PromptKind.Pattern pattern = PromptKind.Pattern.INSTANCE;
        if (zAreEqual) {
            i = R.string.biometric_dialog_enter_pin;
        } else if (Intrinsics.areEqual(promptKind, pattern)) {
            i = R.string.biometric_dialog_enter_pattern;
        } else {
            Intrinsics.areEqual(promptKind, password);
            i = R.string.biometric_dialog_enter_password;
        }
        String string = context.getString(i);
        Context context2 = this.this$0.applicationContext;
        if (Intrinsics.areEqual(promptKind, pin)) {
            i2 = R.string.biometric_dialog_recovery_pin;
        } else if (Intrinsics.areEqual(promptKind, pattern)) {
            i2 = R.string.biometric_dialog_recovery_pattern;
        } else {
            Intrinsics.areEqual(promptKind, password);
            i2 = R.string.biometric_dialog_recovery_password;
        }
        return new BiometricPromptHeaderViewModelImpl(credential, biometricUserInfo2, string, "", context2.getString(i2), null, CredentialViewModelKt.access$asLockIcon(credential.userInfo.deviceCredentialOwnerId, this.this$0.applicationContext), credential.showEmergencyCallButton);
    }
}
