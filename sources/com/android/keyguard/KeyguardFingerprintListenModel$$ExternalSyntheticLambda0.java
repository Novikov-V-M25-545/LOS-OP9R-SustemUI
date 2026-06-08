package com.android.keyguard;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardFingerprintListenModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardFingerprintListenModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardFingerprintListenModel keyguardFingerprintListenModel = this.f$0;
        return Arrays.asList(KeyguardListenModelKt.DATE_FORMAT.format(Long.valueOf(keyguardFingerprintListenModel.timeMillis)), String.valueOf(keyguardFingerprintListenModel.timeMillis), String.valueOf(keyguardFingerprintListenModel.userId), String.valueOf(keyguardFingerprintListenModel.listening), String.valueOf(keyguardFingerprintListenModel.allowOnCurrentOccludingActivity), String.valueOf(keyguardFingerprintListenModel.alternateBouncerShowing), String.valueOf(keyguardFingerprintListenModel.biometricEnabledForUser), String.valueOf(keyguardFingerprintListenModel.biometricPromptShowing), String.valueOf(keyguardFingerprintListenModel.bouncerIsOrWillShow), String.valueOf(keyguardFingerprintListenModel.canSkipBouncer), String.valueOf(keyguardFingerprintListenModel.credentialAttempted), String.valueOf(keyguardFingerprintListenModel.deviceInteractive), String.valueOf(keyguardFingerprintListenModel.dreaming), String.valueOf(keyguardFingerprintListenModel.fingerprintDisabled), String.valueOf(keyguardFingerprintListenModel.fingerprintLockedOut), String.valueOf(keyguardFingerprintListenModel.goingToSleep), String.valueOf(keyguardFingerprintListenModel.keyguardGoingAway), String.valueOf(keyguardFingerprintListenModel.keyguardIsVisible), String.valueOf(keyguardFingerprintListenModel.keyguardOccluded), String.valueOf(keyguardFingerprintListenModel.occludingAppRequestingFp), String.valueOf(keyguardFingerprintListenModel.shouldListenForFingerprintAssistant), String.valueOf(keyguardFingerprintListenModel.strongerAuthRequired), String.valueOf(keyguardFingerprintListenModel.switchingUser), String.valueOf(keyguardFingerprintListenModel.systemUser), String.valueOf(keyguardFingerprintListenModel.udfps), String.valueOf(keyguardFingerprintListenModel.userDoesNotHaveTrust), String.valueOf(keyguardFingerprintListenModel.communalShowing));
    }
}
