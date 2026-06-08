package com.android.systemui.keyguard.shared.transition;

import com.android.systemui.keyguard.shared.model.KeyguardState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface KeyguardTransitionAnimationCallback {
    void onAnimationCanceled(KeyguardState keyguardState, KeyguardState keyguardState2);

    void onAnimationEnded(KeyguardState keyguardState, KeyguardState keyguardState2);

    void onAnimationStarted(KeyguardState keyguardState, KeyguardState keyguardState2);
}
