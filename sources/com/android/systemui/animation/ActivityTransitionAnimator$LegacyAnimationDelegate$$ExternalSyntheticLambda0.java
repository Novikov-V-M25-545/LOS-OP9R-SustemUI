package com.android.systemui.animation;

import android.view.RemoteAnimationTarget;
import android.window.TransitionInfo;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((ActivityTransitionAnimator.LegacyAnimationDelegate) this.f$0).resolveAnimatedWindow((RemoteAnimationTarget[]) this.f$1, null);
            case 1:
                return Boolean.valueOf((((ActivityTransitionAnimator.AnimationDelegateInternal) this.f$0).reparent || ((ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1) this.f$1).$$delegate_0.isBelowAnimatingWindow()) ? false : true);
            default:
                return ((ActivityTransitionAnimator.TransitionAnimationDelegate) this.f$0).resolveAnimatedWindow((TransitionInfo) this.f$1, null);
        }
    }
}
