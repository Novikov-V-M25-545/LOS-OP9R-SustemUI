package com.android.systemui.keyguard.data.repository;

import android.animation.ValueAnimator;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionRepositoryImpl$startTransition$2$2$updateListener$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionInfo $info;
    public /* synthetic */ KeyguardTransitionRepositoryImpl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.emitTransition(new TransitionStep(this.$info, ((Float) valueAnimator.getAnimatedValue()).floatValue(), TransitionState.RUNNING), false);
    }
}
