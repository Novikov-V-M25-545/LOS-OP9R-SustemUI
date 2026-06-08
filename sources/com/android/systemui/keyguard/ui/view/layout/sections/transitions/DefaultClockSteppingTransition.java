package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.ViewGroup;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPositionAnimationArgs;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultClockSteppingTransition extends Transition {
    public static final String[] TRANSITION_PROPERTIES = {"DefaultClockSteppingTransition:boundsLeft", "DefaultClockSteppingTransition:xInWindow"};
    public ClockController clock;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.view.layout.sections.transitions.DefaultClockSteppingTransition$createAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ int $direction;
        public /* synthetic */ int $fromLeft;
        public /* synthetic */ DefaultClockSteppingTransition this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.clock.getLargeClock().getAnimations().onPositionAnimated(new ClockPositionAnimationArgs(this.$fromLeft, this.$direction, valueAnimator.getAnimatedFraction()));
        }
    }

    public static void captureValues(TransitionValues transitionValues) {
        transitionValues.values.put("DefaultClockSteppingTransition:boundsLeft", Integer.valueOf(transitionValues.view.getLeft()));
        int[] iArr = new int[2];
        transitionValues.view.getLocationInWindow(iArr);
        transitionValues.values.put("DefaultClockSteppingTransition:xInWindow", Integer.valueOf(iArr[0]));
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        int iIntValue = ((Integer) transitionValues.values.get("DefaultClockSteppingTransition:boundsLeft")).intValue();
        int i = ((Integer) transitionValues2.values.get("DefaultClockSteppingTransition:xInWindow")).intValue() - ((Integer) transitionValues.values.get("DefaultClockSteppingTransition:xInWindow")).intValue() > 0 ? 1 : -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$fromLeft = iIntValue;
        anonymousClass1.$direction = i;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        return valueAnimatorOfFloat;
    }

    @Override // android.transition.Transition
    public final String[] getTransitionProperties() {
        return TRANSITION_PROPERTIES;
    }
}
