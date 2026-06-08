package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface KeyguardSecurityCallback {
    default void onAttemptLockoutStart(long j) {
    }

    default void onCancelClicked() {
    }

    default void onUserInput() {
    }

    default void reset() {
    }

    default void showCurrentSecurityScreen() {
    }

    default void userActivity() {
    }

    default void dismiss(int i, KeyguardSecurityModel.SecurityMode securityMode) {
    }

    default void reportUnlockAttempt(int i, int i2, boolean z) {
    }
}
