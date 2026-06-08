package com.android.systemui.mediaprojection.appselector.view;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $endX;
    public /* synthetic */ int $endY;
    public /* synthetic */ Ref$ObjectRef $rootCandidate;
    public /* synthetic */ int $startX;
    public /* synthetic */ int $startY;
    public /* synthetic */ SurfaceControl.Transaction $t;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = ((this.$endX - r0) * animatedFraction) + this.$startX;
        float f2 = ((this.$endY - r1) * animatedFraction) + this.$startY;
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(1, 0.25f, animatedFraction, 0.25f);
        SurfaceControl.Transaction transaction = this.$t;
        transaction.getClass();
        transaction.setPosition(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), f, f2).setScale(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), fM, fM).setAlpha(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), animatedFraction).apply();
    }
}
