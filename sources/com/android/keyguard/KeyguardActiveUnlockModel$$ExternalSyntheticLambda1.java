package com.android.keyguard;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardActiveUnlockModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ KeyguardActiveUnlockModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardActiveUnlockModel keyguardActiveUnlockModel = this.f$0;
        return Arrays.asList(KeyguardListenModelKt.DATE_FORMAT.format(Long.valueOf(keyguardActiveUnlockModel.timeMillis)), String.valueOf(keyguardActiveUnlockModel.timeMillis), String.valueOf(keyguardActiveUnlockModel.userId), String.valueOf(keyguardActiveUnlockModel.listening), String.valueOf(keyguardActiveUnlockModel.awakeKeyguard), String.valueOf(keyguardActiveUnlockModel.authInterruptActive), String.valueOf(keyguardActiveUnlockModel.fpLockedOut), String.valueOf(keyguardActiveUnlockModel.primaryAuthRequired), String.valueOf(keyguardActiveUnlockModel.switchingUser), String.valueOf(keyguardActiveUnlockModel.triggerActiveUnlockForAssistant), String.valueOf(keyguardActiveUnlockModel.userCanDismissLockScreen));
    }
}
