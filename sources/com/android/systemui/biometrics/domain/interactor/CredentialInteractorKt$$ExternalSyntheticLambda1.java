package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CredentialInteractorKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        int i2;
        switch (this.$r8$classId) {
            case 0:
                UserType userType = (UserType) this.f$0;
                Context context = this.f$1;
                int iOrdinal = userType.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.failed_attempts_now_wiping_device;
                } else if (iOrdinal == 1) {
                    i = R.string.failed_attempts_now_wiping_profile;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.string.failed_attempts_now_wiping_user;
                }
                return context.getString(i);
            default:
                BiometricPromptRequest.Credential credential = (BiometricPromptRequest.Credential) this.f$0;
                Context context2 = this.f$1;
                if (credential instanceof BiometricPromptRequest.Credential.Pin) {
                    i2 = R.string.biometric_dialog_last_pin_attempt_before_wipe_profile;
                } else if (credential instanceof BiometricPromptRequest.Credential.Pattern) {
                    i2 = R.string.biometric_dialog_last_pattern_attempt_before_wipe_profile;
                } else {
                    if (!(credential instanceof BiometricPromptRequest.Credential.Password)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = R.string.biometric_dialog_last_password_attempt_before_wipe_profile;
                }
                return context2.getString(i2);
        }
    }
}
