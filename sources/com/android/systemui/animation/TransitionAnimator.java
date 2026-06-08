package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.util.FloatProperty;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import android.view.animation.Interpolator;
import android.window.WindowAnimationState;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionAnimator {
    public static final Companion Companion = null;
    public static final SpringParams DEFAULT_SPRING_PARAMS;
    public static final PorterDuffXfermode SRC_MODE = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public final float[] cornerRadii;
    public final Interpolators interpolators;
    public final Executor mainExecutor;
    public final Interpolators springInterpolators;
    public final SpringParams springParams;
    public final Companion springTimings;
    public final Timings timings;
    public final int[] transitionContainerLocation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Animation {
        void cancel();

        void start();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static float getProgressInternal(float f, float f2, float f3, float f4) {
            return MathUtils.constrain(((f2 * f) - f3) / f4, 0.0f, 1.0f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InterpolatedAnimation implements Animation {
        public Animator animator;

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void cancel() {
            this.animator.cancel();
        }

        public final Animator getAnimator() {
            return this.animator;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void start() {
            this.animator.start();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Interpolators {
        public final Interpolator contentAfterFadeInInterpolator;
        public final Interpolator contentBeforeFadeOutInterpolator;
        public final Interpolator positionInterpolator;
        public final Interpolator positionXInterpolator;

        public Interpolators(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, Interpolator interpolator4) {
            this.positionInterpolator = interpolator;
            this.positionXInterpolator = interpolator2;
            this.contentBeforeFadeOutInterpolator = interpolator3;
            this.contentAfterFadeInInterpolator = interpolator4;
        }

        public static Interpolators copy$default(Interpolators interpolators, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, int i) {
            Interpolator interpolator4 = interpolators.positionInterpolator;
            if ((i & 2) != 0) {
                interpolator = interpolators.positionXInterpolator;
            }
            if ((i & 4) != 0) {
                interpolator2 = interpolators.contentBeforeFadeOutInterpolator;
            }
            if ((i & 8) != 0) {
                interpolator3 = interpolators.contentAfterFadeInInterpolator;
            }
            interpolators.getClass();
            return new Interpolators(interpolator4, interpolator, interpolator2, interpolator3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Interpolators)) {
                return false;
            }
            Interpolators interpolators = (Interpolators) obj;
            return Intrinsics.areEqual(this.positionInterpolator, interpolators.positionInterpolator) && Intrinsics.areEqual(this.positionXInterpolator, interpolators.positionXInterpolator) && Intrinsics.areEqual(this.contentBeforeFadeOutInterpolator, interpolators.contentBeforeFadeOutInterpolator) && Intrinsics.areEqual(this.contentAfterFadeInInterpolator, interpolators.contentAfterFadeInInterpolator);
        }

        public final int hashCode() {
            return this.contentAfterFadeInInterpolator.hashCode() + ((this.contentBeforeFadeOutInterpolator.hashCode() + ((this.positionXInterpolator.hashCode() + (this.positionInterpolator.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "Interpolators(positionInterpolator=" + this.positionInterpolator + ", positionXInterpolator=" + this.positionXInterpolator + ", contentBeforeFadeOutInterpolator=" + this.contentBeforeFadeOutInterpolator + ", contentAfterFadeInInterpolator=" + this.contentAfterFadeInInterpolator + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MultiSpringAnimation implements Animation {
        public TransitionAnimator$createSpringAnimation$6 onAnimationStart;
        public SpringAnimation springScale;
        public SpringState springState;
        public SpringAnimation springX;
        public SpringAnimation springY;
        public long startFrameTime;

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void cancel() {
            this.springX.cancel();
            this.springY.cancel();
            this.springScale.cancel();
        }

        public final SpringAnimation getSpringScale() {
            return this.springScale;
        }

        public final SpringAnimation getSpringX() {
            return this.springX;
        }

        public final SpringAnimation getSpringY() {
            return this.springY;
        }

        public final void initAndStartSprings(long j) {
            SpringAnimation springAnimation = this.springX;
            long j2 = this.startFrameTime;
            springAnimation.doAnimationFrame(j2);
            this.springY.doAnimationFrame(j2);
            this.springScale.doAnimationFrame(j2);
            this.springX.doAnimationFrame(j);
            this.springY.doAnimationFrame(j);
            this.springScale.doAnimationFrame(j);
            this.springX.start();
            this.springY.start();
            this.springScale.start();
        }

        public final boolean isDone() {
            SpringState springState = this.springState;
            return springState.isCenterXDone && springState.isCenterYDone && springState.isScaleDone;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void start() {
            this.onAnimationStart.run();
            if (this.startFrameTime < 0) {
                this.springX.start();
                this.springY.start();
                this.springScale.start();
                return;
            }
            try {
                initAndStartSprings(Choreographer.getInstance().getFrameTime());
            } catch (IllegalStateException unused) {
                Choreographer choreographer = Choreographer.getInstance();
                TransitionAnimator$MultiSpringAnimation$start$2 transitionAnimator$MultiSpringAnimation$start$2 = new TransitionAnimator$MultiSpringAnimation$start$2();
                transitionAnimator$MultiSpringAnimation$start$2.this$0 = this;
                VarHandle.storeStoreFence();
                choreographer.postFrameCallback(transitionAnimator$MultiSpringAnimation$start$2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpringParams {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SpringParams) && Float.compare(450.0f, 450.0f) == 0 && Float.compare(0.965f, 0.965f) == 0 && Float.compare(400.0f, 400.0f) == 0 && Float.compare(0.95f, 0.95f) == 0 && Float.compare(500.0f, 500.0f) == 0 && Float.compare(0.99f, 0.99f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(0.99f) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(450.0f) * 31, 0.965f, 31), 400.0f, 31), 0.95f, 31), 500.0f, 31);
        }

        public final String toString() {
            return "SpringParams(centerXStiffness=450.0, centerXDampingRatio=0.965, centerYStiffness=400.0, centerYDampingRatio=0.95, scaleStiffness=500.0, scaleDampingRatio=0.99)";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    abstract class SpringProperty {
        public static final /* synthetic */ SpringProperty[] $VALUES;
        public static final CENTER_X CENTER_X;
        public static final CENTER_Y CENTER_Y;
        public static final SCALE SCALE;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class CENTER_X extends SpringProperty {
            public CENTER_X() {
                super("CENTER_X", 0);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final float get(SpringState springState) {
                return springState.centerX;
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final void setValue(SpringState springState, float f) {
                springState.centerX = f;
                springState.isCenterXUpdated = true;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class CENTER_Y extends SpringProperty {
            public CENTER_Y() {
                super("CENTER_Y", 1);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final float get(SpringState springState) {
                return springState.centerY;
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final void setValue(SpringState springState, float f) {
                springState.centerY = f;
                springState.isCenterYUpdated = true;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class SCALE extends SpringProperty {
            public SCALE() {
                super("SCALE", 2);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final float get(SpringState springState) {
                return springState.scale;
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public final void setValue(SpringState springState, float f) {
                springState.scale = f;
                springState.isScaleUpdated = true;
            }
        }

        static {
            CENTER_X center_x = new CENTER_X();
            CENTER_X = center_x;
            CENTER_Y center_y = new CENTER_Y();
            CENTER_Y = center_y;
            SCALE scale = new SCALE();
            SCALE = scale;
            SpringProperty[] springPropertyArr = {center_x, center_y, scale};
            $VALUES = springPropertyArr;
            EnumEntriesKt.enumEntries(springPropertyArr);
        }

        public static SpringProperty valueOf(String str) {
            return (SpringProperty) Enum.valueOf(SpringProperty.class, str);
        }

        public static SpringProperty[] values() {
            return (SpringProperty[]) $VALUES.clone();
        }

        public abstract float get(SpringState springState);

        public abstract void setValue(SpringState springState, float f);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpringState {
        public float centerX;
        public float centerY;
        public boolean isCenterXDone;
        public boolean isCenterXUpdated;
        public boolean isCenterYDone;
        public boolean isCenterYUpdated;
        public boolean isScaleDone;
        public boolean isScaleUpdated;
        public float scale;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Timings {
        public final long contentAfterFadeInDelay;
        public final long contentAfterFadeInDuration;
        public final long contentBeforeFadeOutDelay;
        public final long contentBeforeFadeOutDuration;
        public final long totalDuration;

        public Timings(long j, long j2, long j3, long j4, long j5) {
            this.totalDuration = j;
            this.contentBeforeFadeOutDelay = j2;
            this.contentBeforeFadeOutDuration = j3;
            this.contentAfterFadeInDelay = j4;
            this.contentAfterFadeInDuration = j5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timings)) {
                return false;
            }
            Timings timings = (Timings) obj;
            return this.totalDuration == timings.totalDuration && this.contentBeforeFadeOutDelay == timings.contentBeforeFadeOutDelay && this.contentBeforeFadeOutDuration == timings.contentBeforeFadeOutDuration && this.contentAfterFadeInDelay == timings.contentAfterFadeInDelay && this.contentAfterFadeInDuration == timings.contentAfterFadeInDuration;
        }

        public final int hashCode() {
            return Long.hashCode(this.contentAfterFadeInDuration) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.totalDuration) * 31, 31, this.contentBeforeFadeOutDelay), 31, this.contentBeforeFadeOutDuration), 31, this.contentAfterFadeInDelay);
        }

        public final String toString() {
            return "Timings(totalDuration=" + this.totalDuration + ", contentBeforeFadeOutDelay=" + this.contentBeforeFadeOutDelay + ", contentBeforeFadeOutDuration=" + this.contentBeforeFadeOutDuration + ", contentAfterFadeInDelay=" + this.contentAfterFadeInDelay + ", contentAfterFadeInDuration=" + this.contentAfterFadeInDuration + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.animation.TransitionAnimator$onAnimationEnd$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TransitionAnimator$$ExternalSyntheticLambda3 $onEnd;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onEnd.invoke();
        }
    }

    static {
        SpringParams springParams = new SpringParams();
        VarHandle.storeStoreFence();
        DEFAULT_SPRING_PARAMS = springParams;
    }

    public TransitionAnimator(Executor executor, Timings timings, Interpolators interpolators, Interpolators interpolators2, int i) {
        Companion companion = (i & 8) != 0 ? null : ActivityTransitionAnimator.SPRING_TIMINGS;
        interpolators2 = (i & 16) != 0 ? null : interpolators2;
        this.mainExecutor = executor;
        this.timings = timings;
        this.interpolators = interpolators;
        this.springTimings = companion;
        this.springInterpolators = interpolators2;
        this.springParams = DEFAULT_SPRING_PARAMS;
        this.transitionContainerLocation = new int[2];
        this.cornerRadii = new float[8];
        if ((companion == null) != (interpolators2 == null)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public static boolean checkVisibility(Timings timings, float f, boolean z) {
        if (z) {
            return Companion.getProgressInternal((float) timings.totalDuration, f, (float) timings.contentBeforeFadeOutDelay, (float) timings.contentBeforeFadeOutDuration) < 1.0f;
        }
        return Companion.getProgressInternal((float) timings.totalDuration, f, (float) timings.contentAfterFadeInDelay, (float) timings.contentAfterFadeInDuration) > 0.0f;
    }

    public static final void createSpringAnimation$updateProgress(State state, Ref$ObjectRef ref$ObjectRef, Ref$BooleanRef ref$BooleanRef, TransitionAnimator transitionAnimator, Controller controller, GradientDrawable gradientDrawable, View view, ViewGroupOverlay viewGroupOverlay, View view2, ViewOverlay viewOverlay, boolean z, Function0 function0, boolean z2, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, SpringState springState) {
        View transitionContainer;
        if (springState.isCenterXUpdated || springState.isCenterXDone) {
            if (springState.isCenterYUpdated || springState.isCenterYDone) {
                if (springState.isScaleUpdated || springState.isScaleDone) {
                    springState.isCenterXUpdated = false;
                    springState.isCenterYUpdated = false;
                    springState.isScaleUpdated = false;
                    float fLerp = MathUtils.lerp(state.getWidth(), ((State) ref$ObjectRef.element).getWidth(), springState.scale);
                    float fLerp2 = MathUtils.lerp(state.getHeight(), ((State) ref$ObjectRef.element).getHeight(), springState.scale);
                    float f = springState.centerX;
                    float f2 = 2;
                    float f3 = fLerp / f2;
                    float f4 = springState.centerY;
                    float f5 = fLerp2 / f2;
                    State state2 = new State((int) (f4 - f5), (int) (f4 + f5), (int) (f - f3), (int) (f + f3), MathUtils.lerp(state.topCornerRadius, ((State) ref$ObjectRef.element).topCornerRadius, springState.scale), MathUtils.lerp(state.bottomCornerRadius, ((State) ref$ObjectRef.element).bottomCornerRadius, springState.scale));
                    state2.visible = checkVisibility(transitionAnimator.timings, springState.scale, controller.isLaunching());
                    if (!ref$BooleanRef.element) {
                        ref$BooleanRef.element = maybeMoveBackgroundLayer(controller, state2, gradientDrawable, view, viewGroupOverlay, view2, viewOverlay, z);
                    }
                    if (ref$BooleanRef.element) {
                        view2.getClass();
                        transitionContainer = view2;
                    } else {
                        transitionContainer = controller.getTransitionContainer();
                    }
                    transitionAnimator.applyStateToWindowBackgroundLayer(gradientDrawable, state2, springState.scale, transitionContainer, function0, z2, false, true);
                    float f6 = springState.scale;
                    controller.onTransitionAnimationProgress(state2, f6, f6);
                    if (((State) ref$ObjectRef.element).getCenterX() == ref$FloatRef.element || ((State) ref$ObjectRef.element).getCenterY() == ref$FloatRef2.element) {
                        return;
                    }
                    ref$FloatRef.element = ((State) ref$ObjectRef.element).getCenterX();
                    ref$FloatRef2.element = ((State) ref$ObjectRef.element).getCenterY();
                    SpringAnimation springAnimation = (SpringAnimation) ref$ObjectRef2.element;
                    if (springAnimation != null) {
                        springAnimation.animateToFinalPosition(ref$FloatRef.element);
                    }
                    SpringAnimation springAnimation2 = (SpringAnimation) ref$ObjectRef3.element;
                    if (springAnimation2 != null) {
                        springAnimation2.animateToFinalPosition(ref$FloatRef2.element);
                    }
                }
            }
        }
    }

    public static boolean maybeMoveBackgroundLayer(Controller controller, State state, GradientDrawable gradientDrawable, View view, ViewGroupOverlay viewGroupOverlay, View view2, ViewOverlay viewOverlay, boolean z) {
        if (controller.isLaunching() && z && !state.visible) {
            viewGroupOverlay.remove(gradientDrawable);
            viewOverlay.getClass();
            viewOverlay.add(gradientDrawable);
            view2.getClass();
            ViewRootSync.synchronizeNextDraw(view, view2, new TransitionAnimator$$ExternalSyntheticLambda4(0));
            return true;
        }
        if (controller.isLaunching() || !z || !state.visible) {
            return false;
        }
        viewOverlay.getClass();
        viewOverlay.remove(gradientDrawable);
        viewGroupOverlay.add(gradientDrawable);
        view2.getClass();
        ViewRootSync.synchronizeNextDraw(view2, view, new TransitionAnimator$$ExternalSyntheticLambda4(0));
        return true;
    }

    public final void applyStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        float progressInternal;
        Interpolators interpolators;
        float progressInternal2;
        int[] iArr = this.transitionContainerLocation;
        view.getLocationOnScreen(iArr);
        int i = state.left;
        int i2 = iArr[0];
        int i3 = state.top;
        int i4 = iArr[1];
        gradientDrawable.setBounds(i - i2, i3 - i4, state.right - i2, state.bottom - i4);
        float f2 = state.topCornerRadius;
        float[] fArr = this.cornerRadii;
        fArr[0] = f2;
        fArr[1] = f2;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = state.bottomCornerRadius;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = f3;
        fArr[7] = f3;
        gradientDrawable.setCornerRadii(fArr);
        if (z3) {
            interpolators = this.springInterpolators;
            interpolators.getClass();
            this.springTimings.getClass();
            progressInternal2 = Companion.getProgressInternal(1.0f, f, 0.0f, 0.8f);
            progressInternal = Companion.getProgressInternal(1.0f, f, 0.85f, 0.135f);
        } else {
            Timings timings = this.timings;
            float progressInternal3 = Companion.getProgressInternal(timings.totalDuration, f, timings.contentBeforeFadeOutDelay, timings.contentBeforeFadeOutDuration);
            progressInternal = Companion.getProgressInternal(timings.totalDuration, f, timings.contentAfterFadeInDelay, timings.contentAfterFadeInDuration);
            interpolators = this.interpolators;
            progressInternal2 = progressInternal3;
        }
        if (!z2) {
            if (progressInternal2 >= 1.0f || !((Boolean) function0.invoke()).booleanValue()) {
                gradientDrawable.setAlpha(MathKt.roundToInt((1 - interpolators.contentAfterFadeInInterpolator.getInterpolation(progressInternal)) * 255));
                gradientDrawable.setXfermode(null);
                return;
            } else {
                gradientDrawable.setAlpha(MathKt.roundToInt(interpolators.contentBeforeFadeOutInterpolator.getInterpolation(progressInternal2) * 255));
                if (z) {
                    gradientDrawable.setXfermode(SRC_MODE);
                    return;
                }
                return;
            }
        }
        if (progressInternal2 < 1.0f) {
            gradientDrawable.setAlpha(MathKt.roundToInt(interpolators.contentBeforeFadeOutInterpolator.getInterpolation(progressInternal2) * 255));
            return;
        }
        if (((Boolean) function0.invoke()).booleanValue()) {
            gradientDrawable.setAlpha(MathKt.roundToInt((1 - interpolators.contentAfterFadeInInterpolator.getInterpolation(progressInternal)) * 255));
            if (z) {
                gradientDrawable.setXfermode(SRC_MODE);
                return;
            }
            return;
        }
        if (progressInternal < 1.0f || !z) {
            gradientDrawable.setAlpha(255);
        } else {
            gradientDrawable.setAlpha(0);
            gradientDrawable.setXfermode(SRC_MODE);
        }
    }

    public final Animation createAnimation(final Controller controller, State state, Function0 function0, final GradientDrawable gradientDrawable, Function0 function02, boolean z, PointF pointF, long j) {
        ViewGroup transitionContainer = controller.getTransitionContainer();
        final ViewGroupOverlay overlay = transitionContainer.getOverlay();
        View openingWindowSyncView = controller.getOpeningWindowSyncView();
        final ViewOverlay overlay2 = openingWindowSyncView != null ? openingWindowSyncView.getOverlay() : null;
        boolean z2 = (openingWindowSyncView == null || Intrinsics.areEqual(openingWindowSyncView.getViewRootImpl(), controller.getTransitionContainer().getViewRootImpl())) ? false : true;
        if (pointF == null || this.springTimings == null || this.springInterpolators == null) {
            overlay.getClass();
            int i = state.top;
            int i2 = state.bottom;
            int i3 = state.left;
            float f = (i3 + r3) / 2.0f;
            int i4 = state.right - i3;
            float f2 = state.topCornerRadius;
            final boolean z3 = z2;
            float f3 = state.bottomCornerRadius;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = function0.invoke();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = ((State) ref$ObjectRef.element).top;
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.element = ((State) ref$ObjectRef.element).bottom;
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            ref$IntRef3.element = ((State) ref$ObjectRef.element).left;
            Ref$IntRef ref$IntRef4 = new Ref$IntRef();
            ref$IntRef4.element = ((State) ref$ObjectRef.element).right;
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef.element = (ref$IntRef3.element + ref$IntRef4.element) / 2.0f;
            Ref$IntRef ref$IntRef5 = new Ref$IntRef();
            ref$IntRef5.element = ref$IntRef4.element - ref$IntRef3.element;
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            ref$FloatRef2.element = ((State) ref$ObjectRef.element).topCornerRadius;
            Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
            State state2 = (State) ref$ObjectRef.element;
            ref$FloatRef3.element = state2.bottomCornerRadius;
            final boolean zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib = isExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(transitionContainer, state2);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(this.timings.totalDuration);
            valueAnimatorOfFloat.setInterpolator(com.android.app.animation.Interpolators.LINEAR);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.TransitionAnimator$createInterpolatedAnimation$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.this$0.onAnimationEnd(controller, zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib, gradientDrawable, overlay, overlay2, z3);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z4) {
                    TransitionAnimator.Controller controller2 = controller;
                    boolean z5 = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib;
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    ViewGroupOverlay viewGroupOverlay = overlay;
                    ViewOverlay viewOverlay = overlay2;
                    controller2.onTransitionAnimationStart(z5);
                    if (controller2.isLaunching() || viewOverlay == null) {
                        viewGroupOverlay.add(gradientDrawable2);
                    } else {
                        viewOverlay.add(gradientDrawable2);
                    }
                }
            });
            TransitionAnimator$createInterpolatedAnimation$3 transitionAnimator$createInterpolatedAnimation$3 = new TransitionAnimator$createInterpolatedAnimation$3();
            transitionAnimator$createInterpolatedAnimation$3.this$0 = this;
            transitionAnimator$createInterpolatedAnimation$3.$startCenterX = f;
            transitionAnimator$createInterpolatedAnimation$3.$endCenterX = ref$FloatRef;
            transitionAnimator$createInterpolatedAnimation$3.$startWidth = i4;
            transitionAnimator$createInterpolatedAnimation$3.$endWidth = ref$IntRef5;
            transitionAnimator$createInterpolatedAnimation$3.$state = state;
            transitionAnimator$createInterpolatedAnimation$3.$startTop = i;
            transitionAnimator$createInterpolatedAnimation$3.$endTop = ref$IntRef;
            transitionAnimator$createInterpolatedAnimation$3.$startBottom = i2;
            transitionAnimator$createInterpolatedAnimation$3.$endBottom = ref$IntRef2;
            transitionAnimator$createInterpolatedAnimation$3.$startTopCornerRadius = f2;
            transitionAnimator$createInterpolatedAnimation$3.$endTopCornerRadius = ref$FloatRef2;
            transitionAnimator$createInterpolatedAnimation$3.$startBottomCornerRadius = f3;
            transitionAnimator$createInterpolatedAnimation$3.$endBottomCornerRadius = ref$FloatRef3;
            transitionAnimator$createInterpolatedAnimation$3.$controller = controller;
            transitionAnimator$createInterpolatedAnimation$3.$movedBackgroundLayer = ref$BooleanRef;
            transitionAnimator$createInterpolatedAnimation$3.$windowBackgroundLayer = gradientDrawable;
            transitionAnimator$createInterpolatedAnimation$3.$transitionContainer = transitionContainer;
            transitionAnimator$createInterpolatedAnimation$3.$transitionContainerOverlay = overlay;
            transitionAnimator$createInterpolatedAnimation$3.$openingWindowSyncView = openingWindowSyncView;
            transitionAnimator$createInterpolatedAnimation$3.$openingWindowSyncViewOverlay = overlay2;
            transitionAnimator$createInterpolatedAnimation$3.$moveBackgroundLayerWhenAppVisibilityChanges = z3;
            transitionAnimator$createInterpolatedAnimation$3.$shouldFadeWindowBackgroundLayer = function02;
            transitionAnimator$createInterpolatedAnimation$3.$drawHole = z;
            transitionAnimator$createInterpolatedAnimation$3.$endState = ref$ObjectRef;
            transitionAnimator$createInterpolatedAnimation$3.$endLeft = ref$IntRef3;
            transitionAnimator$createInterpolatedAnimation$3.$endRight = ref$IntRef4;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(transitionAnimator$createInterpolatedAnimation$3);
            InterpolatedAnimation interpolatedAnimation = new InterpolatedAnimation();
            interpolatedAnimation.animator = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            return interpolatedAnimation;
        }
        overlay.getClass();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = function0.invoke();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        Ref$FloatRef ref$FloatRef4 = new Ref$FloatRef();
        ref$FloatRef4.element = ((State) ref$ObjectRef2.element).getCenterX();
        Ref$FloatRef ref$FloatRef5 = new Ref$FloatRef();
        ref$FloatRef5.element = ((State) ref$ObjectRef2.element).getCenterY();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        float centerX = state.getCenterX();
        float centerY = state.getCenterY();
        SpringState springState = new SpringState();
        springState.centerX = centerX;
        springState.centerY = centerY;
        springState.scale = 0.0f;
        springState.isCenterXUpdated = false;
        springState.isCenterYUpdated = false;
        springState.isScaleUpdated = false;
        springState.isCenterXDone = false;
        springState.isCenterYDone = false;
        springState.isScaleDone = false;
        boolean zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib2 = isExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(transitionContainer, (State) ref$ObjectRef2.element);
        final SpringProperty.CENTER_X center_x = SpringProperty.CENTER_X;
        final TransitionAnimator$$ExternalSyntheticLambda0 transitionAnimator$$ExternalSyntheticLambda0 = new TransitionAnimator$$ExternalSyntheticLambda0(0);
        transitionAnimator$$ExternalSyntheticLambda0.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda0.f$2 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda0.f$3 = this;
        transitionAnimator$$ExternalSyntheticLambda0.f$4 = controller;
        transitionAnimator$$ExternalSyntheticLambda0.f$5 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda0.f$6 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda0.f$7 = overlay;
        transitionAnimator$$ExternalSyntheticLambda0.f$8 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda0.f$9 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda0.f$10 = z2;
        transitionAnimator$$ExternalSyntheticLambda0.f$11 = function02;
        transitionAnimator$$ExternalSyntheticLambda0.f$12 = z;
        transitionAnimator$$ExternalSyntheticLambda0.f$13 = function0;
        transitionAnimator$$ExternalSyntheticLambda0.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda0.f$15 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda0.f$16 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda0.f$17 = ref$ObjectRef4;
        VarHandle.storeStoreFence();
        final String str = "CENTER_X";
        SpringAnimation springAnimation = new SpringAnimation(springState, new FloatProperty(str) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(center_x.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f4) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                center_x.setValue(springState2, f4);
                transitionAnimator$$ExternalSyntheticLambda0.invoke(springState2);
            }
        });
        SpringForce springForce = new SpringForce(((State) ref$ObjectRef2.element).getCenterX());
        this.springParams.getClass();
        springForce.setStiffness(450.0f);
        springForce.setDampingRatio(0.965f);
        springAnimation.setSpring(springForce);
        springAnimation.setStartValue(state.getCenterX());
        springAnimation.setStartVelocity(pointF.x);
        springAnimation.setMinValue(Math.min(state.getCenterX(), ((State) ref$ObjectRef2.element).getCenterX()));
        springAnimation.setMaxValue(Math.max(state.getCenterX(), ((State) ref$ObjectRef2.element).getCenterX()));
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$2 = new TransitionAnimator$createSpringAnimation$3$2(0);
        transitionAnimator$createSpringAnimation$3$2.$springState = springState;
        transitionAnimator$createSpringAnimation$3$2.this$0 = this;
        transitionAnimator$createSpringAnimation$3$2.$controller = controller;
        transitionAnimator$createSpringAnimation$3$2.$isExpandingFullyAbove = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$2.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$2.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$2.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$2.$moveBackgroundLayerWhenAppVisibilityChanges = z2;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(transitionAnimator$createSpringAnimation$3$2);
        ref$ObjectRef3.element = springAnimation;
        final SpringProperty.CENTER_Y center_y = SpringProperty.CENTER_Y;
        final TransitionAnimator$$ExternalSyntheticLambda0 transitionAnimator$$ExternalSyntheticLambda02 = new TransitionAnimator$$ExternalSyntheticLambda0(1);
        transitionAnimator$$ExternalSyntheticLambda02.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda02.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda02.f$2 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda02.f$3 = this;
        transitionAnimator$$ExternalSyntheticLambda02.f$4 = controller;
        transitionAnimator$$ExternalSyntheticLambda02.f$5 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda02.f$6 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda02.f$7 = overlay;
        transitionAnimator$$ExternalSyntheticLambda02.f$8 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda02.f$9 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda02.f$10 = z2;
        transitionAnimator$$ExternalSyntheticLambda02.f$11 = function02;
        transitionAnimator$$ExternalSyntheticLambda02.f$12 = z;
        transitionAnimator$$ExternalSyntheticLambda02.f$13 = function0;
        transitionAnimator$$ExternalSyntheticLambda02.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda02.f$15 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda02.f$16 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda02.f$17 = ref$ObjectRef4;
        VarHandle.storeStoreFence();
        final String str2 = "CENTER_Y";
        SpringAnimation springAnimation2 = new SpringAnimation(springState, new FloatProperty(str2) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(center_y.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f4) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                center_y.setValue(springState2, f4);
                transitionAnimator$$ExternalSyntheticLambda02.invoke(springState2);
            }
        });
        SpringForce springForce2 = new SpringForce(((State) ref$ObjectRef2.element).getCenterY());
        springForce2.setStiffness(400.0f);
        springForce2.setDampingRatio(0.95f);
        springAnimation2.setSpring(springForce2);
        springAnimation2.setStartValue(state.getCenterY());
        springAnimation2.setStartVelocity(pointF.y);
        springAnimation2.setMinValue(Math.min(state.getCenterY(), ((State) ref$ObjectRef2.element).getCenterY()));
        springAnimation2.setMaxValue(Math.max(state.getCenterY(), ((State) ref$ObjectRef2.element).getCenterY()));
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$22 = new TransitionAnimator$createSpringAnimation$3$2(1);
        transitionAnimator$createSpringAnimation$3$22.$springState = springState;
        transitionAnimator$createSpringAnimation$3$22.this$0 = this;
        transitionAnimator$createSpringAnimation$3$22.$controller = controller;
        transitionAnimator$createSpringAnimation$3$22.$isExpandingFullyAbove = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$22.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$22.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$22.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$22.$moveBackgroundLayerWhenAppVisibilityChanges = z2;
        VarHandle.storeStoreFence();
        springAnimation2.addEndListener(transitionAnimator$createSpringAnimation$3$22);
        ref$ObjectRef4.element = springAnimation2;
        final SpringProperty.SCALE scale = SpringProperty.SCALE;
        final TransitionAnimator$$ExternalSyntheticLambda0 transitionAnimator$$ExternalSyntheticLambda03 = new TransitionAnimator$$ExternalSyntheticLambda0(2);
        transitionAnimator$$ExternalSyntheticLambda03.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda03.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda03.f$2 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda03.f$3 = this;
        transitionAnimator$$ExternalSyntheticLambda03.f$4 = controller;
        transitionAnimator$$ExternalSyntheticLambda03.f$5 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda03.f$6 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda03.f$7 = overlay;
        transitionAnimator$$ExternalSyntheticLambda03.f$8 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda03.f$9 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda03.f$10 = z2;
        transitionAnimator$$ExternalSyntheticLambda03.f$11 = function02;
        transitionAnimator$$ExternalSyntheticLambda03.f$12 = z;
        transitionAnimator$$ExternalSyntheticLambda03.f$13 = function0;
        transitionAnimator$$ExternalSyntheticLambda03.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda03.f$15 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda03.f$16 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda03.f$17 = ref$ObjectRef4;
        VarHandle.storeStoreFence();
        final String str3 = "SCALE";
        SpringAnimation springAnimation3 = new SpringAnimation(springState, new FloatProperty(str3) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(scale.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f4) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                scale.setValue(springState2, f4);
                transitionAnimator$$ExternalSyntheticLambda03.invoke(springState2);
            }
        });
        SpringForce springForce3 = new SpringForce(1.0f);
        springForce3.setStiffness(500.0f);
        springForce3.setDampingRatio(0.99f);
        springAnimation3.setSpring(springForce3);
        springAnimation3.setStartValue(0.0f);
        springAnimation3.setMaxValue(1.0f);
        springAnimation3.setMinimumVisibleChange(Math.abs(1.0f / state.getHeight()));
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$23 = new TransitionAnimator$createSpringAnimation$3$2(2);
        transitionAnimator$createSpringAnimation$3$23.$springState = springState;
        transitionAnimator$createSpringAnimation$3$23.this$0 = this;
        transitionAnimator$createSpringAnimation$3$23.$controller = controller;
        transitionAnimator$createSpringAnimation$3$23.$isExpandingFullyAbove = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$23.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$23.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$23.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$23.$moveBackgroundLayerWhenAppVisibilityChanges = z2;
        VarHandle.storeStoreFence();
        springAnimation3.addEndListener(transitionAnimator$createSpringAnimation$3$23);
        SpringAnimation springAnimation4 = (SpringAnimation) ref$ObjectRef3.element;
        SpringAnimation springAnimation5 = (SpringAnimation) ref$ObjectRef4.element;
        TransitionAnimator$createSpringAnimation$6 transitionAnimator$createSpringAnimation$6 = new TransitionAnimator$createSpringAnimation$6();
        transitionAnimator$createSpringAnimation$6.this$0 = this;
        transitionAnimator$createSpringAnimation$6.$controller = controller;
        transitionAnimator$createSpringAnimation$6.$isExpandingFullyAbove = zIsExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$6.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$6.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$6.$openingWindowSyncViewOverlay = overlay2;
        VarHandle.storeStoreFence();
        MultiSpringAnimation multiSpringAnimation = new MultiSpringAnimation();
        multiSpringAnimation.springX = springAnimation4;
        multiSpringAnimation.springY = springAnimation5;
        multiSpringAnimation.springScale = springAnimation3;
        multiSpringAnimation.springState = springState;
        multiSpringAnimation.startFrameTime = j;
        multiSpringAnimation.onAnimationStart = transitionAnimator$createSpringAnimation$6;
        VarHandle.storeStoreFence();
        return multiSpringAnimation;
    }

    public final boolean isExpandingFullyAbove$frameworks__base__packages__SystemUI__animation__android_common__PlatformAnimationLib(View view, State state) {
        int[] iArr = this.transitionContainerLocation;
        view.getLocationOnScreen(iArr);
        int i = state.top;
        int i2 = iArr[1];
        if (i <= i2 && state.bottom >= view.getHeight() + i2) {
            int i3 = state.left;
            int i4 = iArr[0];
            if (i3 <= i4 && state.right >= view.getWidth() + i4) {
                return true;
            }
        }
        return false;
    }

    public final void onAnimationEnd(Controller controller, boolean z, GradientDrawable gradientDrawable, ViewGroupOverlay viewGroupOverlay, ViewOverlay viewOverlay, boolean z2) {
        TransitionAnimator$$ExternalSyntheticLambda3 transitionAnimator$$ExternalSyntheticLambda3 = new TransitionAnimator$$ExternalSyntheticLambda3();
        transitionAnimator$$ExternalSyntheticLambda3.f$0 = controller;
        transitionAnimator$$ExternalSyntheticLambda3.f$1 = z;
        transitionAnimator$$ExternalSyntheticLambda3.f$2 = viewGroupOverlay;
        transitionAnimator$$ExternalSyntheticLambda3.f$3 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda3.f$4 = z2;
        transitionAnimator$$ExternalSyntheticLambda3.f$5 = viewOverlay;
        VarHandle.storeStoreFence();
        if (controller.isLaunching()) {
            transitionAnimator$$ExternalSyntheticLambda3.invoke();
            return;
        }
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onEnd = transitionAnimator$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class State {
        public int bottom;
        public float bottomCornerRadius;
        public int left;
        public int right;
        public int top;
        public float topCornerRadius;
        public boolean visible;

        public State(int i, int i2, int i3, int i4, float f, float f2) {
            this.top = i;
            this.bottom = i2;
            this.left = i3;
            this.right = i4;
            this.topCornerRadius = f;
            this.bottomCornerRadius = f2;
            this.visible = true;
        }

        public final float getCenterX() {
            return (getWidth() / 2.0f) + this.left;
        }

        public final float getCenterY() {
            return (getHeight() / 2.0f) + this.top;
        }

        public final int getHeight() {
            return this.bottom - this.top;
        }

        public final int getWidth() {
            return this.right - this.left;
        }

        public /* synthetic */ State(int i, int i2, int i3, int i4, float f, float f2, int i5) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? 0.0f : f, (i5 & 32) != 0 ? 0.0f : f2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Controller {
        State createAnimatorState();

        default View getOpeningWindowSyncView() {
            return null;
        }

        ViewGroup getTransitionContainer();

        default WindowAnimationState getWindowAnimatorState() {
            return null;
        }

        boolean isLaunching();

        void setTransitionContainer(ViewGroup viewGroup);

        default void onTransitionAnimationEnd(boolean z) {
        }

        default void onTransitionAnimationStart(boolean z) {
        }

        default void onTransitionAnimationProgress(State state, float f, float f2) {
        }
    }
}
