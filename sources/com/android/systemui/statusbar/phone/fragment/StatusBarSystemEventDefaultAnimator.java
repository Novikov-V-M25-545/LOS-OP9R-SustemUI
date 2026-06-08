package com.android.systemui.statusbar.phone.fragment;

import android.content.res.Resources;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerKt;
import com.android.systemui.util.animation.AnimationUtil$Companion;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarSystemEventDefaultAnimator implements SystemStatusAnimationCallback {
    public boolean isAnimationRunning;
    public final Function1 onAlphaChanged;
    public final Function1 onTranslationXChanged;
    public final int translationXIn;
    public final int translationXOut;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static AnimatorSet getDefaultStatusBarAnimationForChipEnter(int i, Function1 function1, Function1 function12) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(MathKt.roundToLong((23 * 1000.0f) / 60.0f));
            valueAnimatorOfFloat.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_OUT);
            StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 = new StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1(1);
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$setX = function1;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$targetTranslation = i;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$this_apply = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(MathKt.roundToLong((8 * 1000.0f) / 60.0f));
            valueAnimatorOfFloat2.setInterpolator(null);
            StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1 statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1 = new StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1(1);
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1.$setAlpha = function12;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1.$this_apply = valueAnimatorOfFloat2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            return animatorSet;
        }

        public static AnimatorSet getDefaultStatusBarAnimationForChipExit(int i, Function1 function1, Function1 function12) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(AnimationUtil$Companion.getFrames(23));
            valueAnimatorOfFloat.setStartDelay(AnimationUtil$Companion.getFrames(7));
            valueAnimatorOfFloat.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_IN);
            StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 = new StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1(0);
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$setX = function1;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$targetTranslation = i;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1.$this_apply = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(AnimationUtil$Companion.getFrames(5));
            valueAnimatorOfFloat2.setStartDelay(AnimationUtil$Companion.getFrames(11));
            valueAnimatorOfFloat2.setInterpolator(null);
            StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1 statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1 = new StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1(0);
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1.$setAlpha = function12;
            statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1.$this_apply = valueAnimatorOfFloat2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(statusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$alphaIn$1$1);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            return animatorSet;
        }
    }

    public StatusBarSystemEventDefaultAnimator(Resources resources, Function1 function1, Function1 function12, boolean z) {
        this.onAlphaChanged = function1;
        this.onTranslationXChanged = function12;
        this.isAnimationRunning = z;
        this.translationXIn = resources.getDimensionPixelSize(R.dimen.ongoing_appops_chip_animation_in_status_bar_translation_x);
        this.translationXOut = resources.getDimensionPixelSize(R.dimen.ongoing_appops_chip_animation_out_status_bar_translation_x);
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationBegin() {
        this.isAnimationRunning = true;
        return Companion.getDefaultStatusBarAnimationForChipEnter(this.translationXIn, this.onTranslationXChanged, this.onAlphaChanged);
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationFinish(boolean z) {
        int i = this.translationXOut;
        Float fValueOf = Float.valueOf(i);
        Function1 function1 = this.onTranslationXChanged;
        function1.invoke(fValueOf);
        AnimatorSet defaultStatusBarAnimationForChipExit = Companion.getDefaultStatusBarAnimationForChipExit(i, function1, this.onAlphaChanged);
        StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1 statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1 = new StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1(0);
        statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        defaultStatusBarAnimationForChipExit.addListener(statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1);
        StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1 statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$12 = new StatusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$1(1);
        statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$12.this$0 = this;
        VarHandle.storeStoreFence();
        defaultStatusBarAnimationForChipExit.addListener(statusBarSystemEventDefaultAnimator$onSystemEventAnimationFinish$$inlined$doOnEnd$12);
        return defaultStatusBarAnimationForChipExit;
    }
}
