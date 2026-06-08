package com.android.systemui.keyguard.shared.transition;

import com.android.systemui.keyguard.shared.model.KeyguardState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionAnimationCallbackDelegator implements KeyguardTransitionAnimationCallback {
    public KeyguardTransitionAnimationCallback delegate;

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public final void onAnimationCanceled(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationCanceled(keyguardState, keyguardState2);
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public final void onAnimationEnded(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationEnded(keyguardState, keyguardState2);
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public final void onAnimationStarted(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationStarted(keyguardState, keyguardState2);
        }
    }
}
