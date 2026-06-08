package com.android.systemui.topwindoweffects;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1 extends AnimatorListenerAdapter {
    public /* synthetic */ TopLevelWindowEffects$$ExternalSyntheticLambda2 $onNaturallyCompletedAction;
    public boolean wasCancelled;

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel() {
        this.wasCancelled = true;
    }

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd$1(Animator animator) {
        if (this.wasCancelled) {
            return;
        }
        this.$onNaturallyCompletedAction.invoke();
    }
}
