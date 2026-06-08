package com.android.wm.shell.shared.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.shared.animation.WindowAnimator;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MinimizeAnimator {
    public static final WindowAnimator.BoundsAnimationParams minimizeBoundsAnimationDef;

    static {
        minimizeBoundsAnimationDef = new WindowAnimator.BoundsAnimationParams(200L, Interpolators.STANDARD_ACCELERATE, DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() ? WindowAnimator.BoundsAnimationParams.AnimationBounds.START : WindowAnimator.BoundsAnimationParams.AnimationBounds.END, 10);
    }

    public static final Animator create(Context context, TransitionInfo.Change change, SurfaceControl.Transaction transaction, Function1 function1, InteractionJankMonitor interactionJankMonitor, Handler handler, Duration duration) {
        ValueAnimator valueAnimatorCreateBoundsAnimator = WindowAnimator.createBoundsAnimator(context.getResources().getDisplayMetrics(), minimizeBoundsAnimationDef, change, transaction);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        MinimizeAnimator$create$alphaAnimator$1$1 minimizeAnimator$create$alphaAnimator$1$1 = new MinimizeAnimator$create$alphaAnimator$1$1();
        minimizeAnimator$create$alphaAnimator$1$1.$transaction = transaction;
        minimizeAnimator$create$alphaAnimator$1$1.$change = change;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(minimizeAnimator$create$alphaAnimator$1$1);
        MinimizeAnimator$create$listener$1 minimizeAnimator$create$listener$1 = new MinimizeAnimator$create$listener$1();
        minimizeAnimator$create$listener$1.$interactionJankMonitor = interactionJankMonitor;
        minimizeAnimator$create$listener$1.$change = change;
        minimizeAnimator$create$listener$1.$context = context;
        minimizeAnimator$create$listener$1.$animationHandler = handler;
        minimizeAnimator$create$listener$1.$onAnimFinish = function1;
        VarHandle.storeStoreFence();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(duration.toMillis());
        animatorSet.playTogether(valueAnimatorCreateBoundsAnimator, valueAnimatorOfFloat);
        animatorSet.addListener(minimizeAnimator$create$listener$1);
        return animatorSet;
    }
}
