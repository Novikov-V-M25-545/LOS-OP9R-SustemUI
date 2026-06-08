package com.android.systemui.keyguard.data.repository;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ LightRevealScrimRepositoryImpl this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        Float f = (Float) ((ValueAnimator) animator).getAnimatedValue();
        float fFloatValue = f.floatValue();
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(f);
        if (fFloatValue <= 0.0f || fFloatValue >= 1.0f) {
            this.this$0.scrimLogger.d(LightRevealScrimRepositoryImpl.TAG, "revealAmount", f);
        }
    }
}
