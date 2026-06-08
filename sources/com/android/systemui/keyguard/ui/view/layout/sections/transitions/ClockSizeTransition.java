package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionListenerAdapter;
import android.transition.TransitionSet;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.wm.shell.R;
import com.google.android.material.math.MathUtils;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockSizeTransition extends TransitionSet {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockFaceInTransition extends ClockFaceTransition {
        public static final Interpolator CLOCK_IN_INTERPOLATOR = Interpolators.LINEAR_OUT_SLOW_IN;
        public boolean isLargeClock;
        public float smallClockMoveScale;

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final float getSmallClockMoveScale() {
            return this.smallClockMoveScale;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final boolean isLargeClock() {
            return this.isLargeClock;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockFaceOutTransition extends ClockFaceTransition {
        public static final Interpolator CLOCK_OUT_INTERPOLATOR = Interpolators.LINEAR;
        public boolean isLargeClock;
        public float smallClockMoveScale;

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final float getSmallClockMoveScale() {
            return this.smallClockMoveScale;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.ClockFaceTransition
        public final boolean isLargeClock() {
            return this.isLargeClock;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ClockFaceTransition extends VisibilityBoundsTransition {
        public final KeyguardClockViewModel viewModel;

        public ClockFaceTransition(KeyguardClockViewModel keyguardClockViewModel, LogBuffer logBuffer) {
            super(logBuffer);
            this.viewModel = keyguardClockViewModel;
        }

        public final void addTargets() {
            if (!isLargeClock()) {
                Logger.i$default(this.logger, "Adding small clock", null, 2, null);
                addTarget(ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL());
                if (((Boolean) this.viewModel.shouldDateWeatherBeBelowSmallClock.$$delegate_0.getValue()).booleanValue()) {
                    return;
                }
                addTarget(R.id.date_smartspace_view);
                return;
            }
            ClockController clockController = (ClockController) this.viewModel.currentClock.$$delegate_0.getValue();
            if (clockController != null) {
                Logger logger = this.logger;
                ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(0);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(clockController.getLargeClock().getLayout().getViews()));
                logger.getBuffer().commit(logMessageObtain);
                Iterator it = clockController.getLargeClock().getLayout().getViews().iterator();
                while (it.hasNext()) {
                    addTarget((View) it.next());
                }
            } else {
                Logger.e$default(this.logger, "No large clock set, falling back", null, 2, null);
                addTarget(ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_LARGE());
            }
            if (((Boolean) this.viewModel.shouldDateWeatherBeBelowLargeClock.$$delegate_0.getValue()).booleanValue()) {
                addTarget(R.id.date_smartspace_view_large);
            } else {
                addTarget(R.id.date_smartspace_view);
            }
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public final boolean getCaptureSmartspace() {
            return !isLargeClock();
        }

        public abstract float getSmallClockMoveScale();

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public final void initTargets(VisibilityBoundsTransition.Target target, VisibilityBoundsTransition.Target target2) {
            Rect rect;
            if (target.isVisible == target2.isVisible) {
                return;
            }
            target.bounds.set(target2.bounds);
            if (isLargeClock()) {
                return;
            }
            Rect rect2 = target2.ssBounds;
            if (rect2 == null || (rect = target.ssBounds) == null) {
                Logger.e$default(this.logger, "initTargets: smallClock received no smartspace bounds", null, 2, null);
                return;
            }
            int i = rect2.top;
            rect.getClass();
            int iAbs = (int) Math.abs(getSmallClockMoveScale() * (i - rect.top));
            Rect rect3 = target.bounds;
            Rect rect4 = target2.bounds;
            rect3.top = rect4.top - iAbs;
            rect3.bottom = rect4.bottom - iAbs;
        }

        public abstract boolean isLargeClock();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PredrawAnimationCallback implements ViewTreeObserver.OnPreDrawListener {
        public WeakReference animation;
        public WeakReference callback;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            Function4 function4 = (Function4) this.callback.get();
            if (function4 == null) {
                return true;
            }
            ValueAnimator valueAnimator = (ValueAnimator) this.animation.get();
            function4.invoke("predraw", Float.valueOf(valueAnimator != null ? valueAnimator.getAnimatedFraction() : 1.0f), null, Boolean.FALSE);
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SmartspaceMoveTransition extends VisibilityBoundsTransition {
        public boolean isLargeClock;
        public KeyguardClockViewModel viewModel;

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public final boolean getCaptureSmartspace() {
            return false;
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public final void initTargets(VisibilityBoundsTransition.Target target, VisibilityBoundsTransition.Target target2) {
            if (target.isVisible == target2.isVisible) {
                return;
            }
            Logger logger = this.logger;
            ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(target2.view.getId());
            logger.getBuffer().commit(logMessageObtain);
            if (target.isVisible) {
                target2.bounds.set(target.bounds);
            } else {
                target.bounds.set(target2.bounds);
            }
        }

        @Override // com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition.VisibilityBoundsTransition
        public final void mutateTargets(VisibilityBoundsTransition.Target target) {
            if (target.view.getId() == R.id.date_smartspace_view) {
                boolean z = (((Boolean) this.viewModel.hasCustomWeatherDataDisplay.$$delegate_0.getValue()).booleanValue() && this.isLargeClock) ? false : true;
                target.isVisible = z;
                target.visibility = z ? 0 : 8;
                target.alpha = z ? 1.0f : 0.0f;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class VisibilityBoundsTransition extends Transition {
        public static final String[] TRANSITION_PROPERTIES = {"ClockSizeTransition:Visibility", "ClockSizeTransition:Alpha", "ClockSizeTransition:Bounds", "ClockSizeTransition:SSBounds"};
        public final Logger logger;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Target {
            public float alpha;
            public final Rect bounds;
            public boolean isVisible;
            public final Rect ssBounds;
            public final View view;
            public int visibility;

            public Target(View view, int i, boolean z, float f, Rect rect, Rect rect2) {
                this.view = view;
                this.visibility = i;
                this.isVisible = z;
                this.alpha = f;
                this.bounds = rect;
                this.ssBounds = rect2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Target)) {
                    return false;
                }
                Target target = (Target) obj;
                return Intrinsics.areEqual(this.view, target.view) && this.visibility == target.visibility && this.isVisible == target.isVisible && Float.compare(this.alpha, target.alpha) == 0 && Intrinsics.areEqual(this.bounds, target.bounds) && Intrinsics.areEqual(this.ssBounds, target.ssBounds);
            }

            public final int hashCode() {
                int iHashCode = (this.bounds.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.visibility, this.view.hashCode() * 31, 31), 31, this.isVisible), this.alpha, 31)) * 31;
                Rect rect = this.ssBounds;
                return iHashCode + (rect == null ? 0 : rect.hashCode());
            }

            public final String toString() {
                return "Target(view=" + this.view + ", visibility=" + this.visibility + ", isVisible=" + this.isVisible + ", alpha=" + this.alpha + ", bounds=" + this.bounds + ", ssBounds=" + this.ssBounds + ")";
            }
        }

        public VisibilityBoundsTransition(LogBuffer logBuffer) {
            String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            simpleName.getClass();
            this.logger = new Logger(logBuffer, simpleName);
        }

        public static final void createAnimator$assignAnimValues(VisibilityBoundsTransition visibilityBoundsTransition, Target target, Target target2, String str, float f, Integer num, boolean z) {
            visibilityBoundsTransition.mutateTargets(target2);
            Rect rect = new Rect((int) MathUtils.lerp(target.bounds.left, target2.bounds.left, f), (int) MathUtils.lerp(target.bounds.top, target2.bounds.top, f), (int) MathUtils.lerp(target.bounds.right, target2.bounds.right, f), (int) MathUtils.lerp(target.bounds.bottom, target2.bounds.bottom, f));
            float fLerp = MathUtils.lerp(target.alpha, target2.alpha, f);
            if (z) {
                Logger logger = visibilityBoundsTransition.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(6), null);
                logMessageObtain.setStr1(str);
                logMessageObtain.setStr2(String.valueOf(target2.view));
                logMessageObtain.setInt1((int) (f * 100));
                logMessageObtain.setDouble1(fLerp);
                logMessageObtain.setInt2(num != null ? num.intValue() : 0);
                logMessageObtain.setStr3(String.valueOf(rect));
                logger.getBuffer().commit(logMessageObtain);
            }
            target2.view.setVisibility(num != null ? num.intValue() : 0);
            target2.view.setAlpha(fLerp);
            target2.view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
        }

        @Override // android.transition.Transition
        public final void captureEndValues(TransitionValues transitionValues) {
            captureValues(transitionValues);
        }

        @Override // android.transition.Transition
        public final void captureStartValues(TransitionValues transitionValues) {
            captureValues(transitionValues);
        }

        public final void captureValues(TransitionValues transitionValues) {
            View view = transitionValues.view;
            transitionValues.values.put("ClockSizeTransition:Visibility", Integer.valueOf(view.getVisibility()));
            transitionValues.values.put("ClockSizeTransition:Alpha", Float.valueOf(view.getAlpha()));
            transitionValues.values.put("ClockSizeTransition:Bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            if (getCaptureSmartspace()) {
                View view2 = (View) view.getParent();
                View viewFindViewById = view2.findViewById(R.id.bc_smartspace_view);
                if (viewFindViewById == null) {
                    viewFindViewById = view2.findViewById(R.id.keyguard_slice_view);
                }
                if (viewFindViewById != null) {
                    transitionValues.values.put("ClockSizeTransition:SSBounds", new Rect(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom()));
                    return;
                }
                Logger logger = this.logger;
                ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 = new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(2);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, clockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(view2));
                logger.getBuffer().commit(logMessageObtain);
            }
        }

        @Override // android.transition.Transition
        public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
            int i;
            boolean z;
            float f;
            if (transitionValues == null || transitionValues2 == null) {
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(3), null);
                logMessageObtain.setStr1(String.valueOf(transitionValues));
                logMessageObtain.setStr2(String.valueOf(transitionValues2));
                logger.getBuffer().commit(logMessageObtain);
                return null;
            }
            int iIntValue = ((Integer) transitionValues.values.get("ClockSizeTransition:Visibility")).intValue();
            boolean z2 = iIntValue == 0;
            float fFloatValue = ((Float) transitionValues.values.get("ClockSizeTransition:Alpha")).floatValue();
            int i2 = 4;
            if (!z2) {
                i = iIntValue;
                z = z2;
                f = 0.0f;
            } else if (fFloatValue <= 0.0f) {
                z = false;
                f = fFloatValue;
                i = 4;
            } else {
                i = iIntValue;
                z = z2;
                f = fFloatValue;
            }
            View view = transitionValues.view;
            Rect rect = (Rect) transitionValues.values.get("ClockSizeTransition:Bounds");
            final Target target = new Target(view, i, z, f, rect, (Rect) transitionValues.values.get("ClockSizeTransition:SSBounds"));
            int iIntValue2 = ((Integer) transitionValues2.values.get("ClockSizeTransition:Visibility")).intValue();
            boolean z3 = iIntValue2 == 0;
            View view2 = transitionValues2.view;
            float f2 = z3 ? 1.0f : 0.0f;
            Rect rect2 = (Rect) transitionValues2.values.get("ClockSizeTransition:Bounds");
            final Target target2 = new Target(view2, iIntValue2, z3, f2, rect2, (Rect) transitionValues2.values.get("ClockSizeTransition:SSBounds"));
            initTargets(target, target2);
            mutateTargets(target2);
            if (target.isVisible == target2.isVisible && rect.equals(rect2)) {
                Logger logger2 = this.logger;
                LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.WARNING, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(i2), null);
                logMessageObtain2.setStr1(String.valueOf(view2));
                logMessageObtain2.setInt1(target.visibility);
                logMessageObtain2.setInt2(target2.visibility);
                logMessageObtain2.setStr2(target.alpha + " -> " + target2.alpha);
                logMessageObtain2.setStr3(rect + " -> " + rect2);
                logger2.getBuffer().commit(logMessageObtain2);
                return null;
            }
            final boolean z4 = target.isVisible && !target2.isVisible;
            Logger logger3 = this.logger;
            LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.INFO, new ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(5), null);
            logMessageObtain3.setStr1(String.valueOf(view2));
            logMessageObtain3.setInt1(target.visibility);
            logMessageObtain3.setInt2(target2.visibility);
            logMessageObtain3.setStr2(target.alpha + " -> " + target2.alpha);
            logMessageObtain3.setStr3(rect + " -> " + rect2);
            logger3.getBuffer().commit(logMessageObtain3);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.getClass();
            ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1 clockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1 = new ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1(this, target, target2);
            final PredrawAnimationCallback predrawAnimationCallback = new PredrawAnimationCallback();
            predrawAnimationCallback.callback = new WeakReference(clockSizeTransition$VisibilityBoundsTransition$createAnimator$7$predrawCallback$1);
            predrawAnimationCallback.animation = new WeakReference(valueAnimatorOfFloat);
            VarHandle.storeStoreFence();
            addListener(new TransitionListenerAdapter() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$1
                @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    target2.view.getViewTreeObserver().removeOnPreDrawListener(predrawAnimationCallback);
                }

                @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    target2.view.getViewTreeObserver().addOnPreDrawListener(predrawAnimationCallback);
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.transitions.ClockSizeTransition$VisibilityBoundsTransition$createAnimator$7$listener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ClockSizeTransition.VisibilityBoundsTransition visibilityBoundsTransition = this;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target3 = target;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target4 = target2;
                    ClockSizeTransition.VisibilityBoundsTransition.createAnimator$assignAnimValues(visibilityBoundsTransition, target3, target4, "end", 1.0f, Integer.valueOf(target4.visibility), true);
                    if (z4) {
                        target2.view.setTranslationZ(0.0f);
                    }
                    target2.view.getViewTreeObserver().removeOnPreDrawListener(predrawAnimationCallback);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    ClockSizeTransition.VisibilityBoundsTransition visibilityBoundsTransition = this;
                    ClockSizeTransition.VisibilityBoundsTransition.Target target3 = target;
                    ClockSizeTransition.VisibilityBoundsTransition.createAnimator$assignAnimValues(visibilityBoundsTransition, target3, target2, "start", 0.0f, Integer.valueOf(target3.visibility), true);
                }
            });
            createAnimator$assignAnimValues(this, target, target2, "init", 0.0f, Integer.valueOf(target.visibility), true);
            return valueAnimatorOfFloat;
        }

        public abstract boolean getCaptureSmartspace();

        @Override // android.transition.Transition
        public final String[] getTransitionProperties() {
            return TRANSITION_PROPERTIES;
        }

        public abstract void initTargets(Target target, Target target2);

        public void mutateTargets(Target target) {
        }
    }
}
