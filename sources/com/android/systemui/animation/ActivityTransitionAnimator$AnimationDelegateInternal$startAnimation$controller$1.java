package com.android.systemui.animation;

import android.content.ComponentName;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 implements ActivityTransitionAnimator.Controller {
    public /* synthetic */ ActivityTransitionAnimator.Controller $$delegate_0;
    public /* synthetic */ ActivityTransitionAnimator.Controller $delegate;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ Function0 $onAnimationFinished;
    public /* synthetic */ SurfaceControl.Transaction $startTransaction;
    public /* synthetic */ boolean $useSpring;
    public /* synthetic */ ActivityTransitionAnimator.AnimatedWindow $window;
    public /* synthetic */ RectF $windowBounds;
    public /* synthetic */ WindowAnimationState $windowState;
    public /* synthetic */ ActivityTransitionAnimator.AnimationDelegateInternal this$0;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        float windowCornerRadius;
        if (this.$$delegate_0.isLaunching()) {
            return this.$delegate.createAnimatorState();
        }
        WindowAnimationState windowAnimationState = this.$windowState;
        RectF rectF = windowAnimationState != null ? windowAnimationState.bounds : null;
        float f = rectF != null ? rectF.left : this.$windowBounds.left;
        float f2 = rectF != null ? rectF.top : this.$windowBounds.top;
        float f3 = rectF != null ? rectF.right : this.$windowBounds.right;
        if (rectF == null) {
            rectF = this.$windowBounds;
        }
        float f4 = rectF.bottom;
        RectF rectF2 = this.$windowBounds;
        float fMax = Math.max((f3 - f) / (rectF2.right - rectF2.left), (f4 - f2) / (rectF2.bottom - rectF2.top));
        WindowAnimationState windowAnimationState2 = this.$windowState;
        Float fValueOf = windowAnimationState2 != null ? Float.valueOf(windowAnimationState2.topLeftRadius) : null;
        if (fValueOf != null) {
            windowCornerRadius = fValueOf.floatValue() * fMax;
        } else {
            windowCornerRadius = this.$isExpandingFullyAbove ? ScreenDecorationsUtils.getWindowCornerRadius(this.this$0.context) : 0.0f;
        }
        float f5 = windowCornerRadius;
        return new TransitionAnimator.State(MathKt.roundToInt(f2), MathKt.roundToInt(f4), MathKt.roundToInt(f), MathKt.roundToInt(f3), f5, f5);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ComponentName getComponent() {
        return this.$$delegate_0.getComponent();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final View getOpeningWindowSyncView() {
        return this.$$delegate_0.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        return this.$$delegate_0.getTransitionContainer();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return this.$$delegate_0.getTransitionCookie();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final WindowAnimationState getWindowAnimatorState() {
        return this.$$delegate_0.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isBelowAnimatingWindow() {
        return this.$$delegate_0.isBelowAnimatingWindow();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isDialogLaunch() {
        return this.$$delegate_0.isDialogLaunch();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.$$delegate_0.isLaunching();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        this.$$delegate_0.onDispose();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        this.$$delegate_0.onIntentStarted(z);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled() {
        this.$$delegate_0.onTransitionAnimationCancelled();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        ActivityTransitionAnimator.Controller controller = this.$delegate;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
        animationDelegateInternal.listener.onTransitionAnimationEnd();
        if (animationDelegateInternal.reparent) {
            ActivityTransitionAnimator.AnimatedWindow animatedWindow = this.$window;
            ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(1);
            activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1.f$0 = animatedWindow;
            VarHandle.storeStoreFence();
            Handler handler = new Handler(Looper.getMainLooper());
            ActivityTransitionAnimatorKt$sam$java_lang_Runnable$0 activityTransitionAnimatorKt$sam$java_lang_Runnable$0 = new ActivityTransitionAnimatorKt$sam$java_lang_Runnable$0();
            activityTransitionAnimatorKt$sam$java_lang_Runnable$0.function = activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            handler.postDelayed(activityTransitionAnimatorKt$sam$java_lang_Runnable$0, 500L);
        }
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationEnd(isExpandingFullyAbove=" + z + ") [controller=" + controller + "]");
        }
        controller.onTransitionAnimationEnd(z);
        this.$onAnimationFinished.invoke();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
        animationDelegateInternal.applyStateToWindow(this.$window, state, f2, this.$useSpring, null);
        animationDelegateInternal.listener.onTransitionAnimationProgress(f2);
        this.$delegate.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        ActivityTransitionAnimator.Controller controller = this.$delegate;
        ActivityTransitionAnimator.AnimatedWindow animatedWindow = this.$window;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
        ActivityTransitionAnimator.Controller controller2 = animationDelegateInternal.controller;
        animationDelegateInternal.listener.onTransitionAnimationStart();
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationStart(isExpandingFullyAbove=" + z + ") [controller=" + controller + "]");
        }
        boolean zIsLaunching = controller2.isLaunching();
        ViewRootImpl viewRootImpl = controller2.getTransitionContainer().getViewRootImpl();
        boolean z2 = animationDelegateInternal.skipReparentTransaction || !animatedWindow.leash.isValid() || viewRootImpl == null;
        if (zIsLaunching && !z2) {
            try {
                SurfaceControl.Transaction transaction = this.$startTransaction;
                if (transaction != null) {
                    transaction.reparent(animatedWindow.leash, viewRootImpl.getSurfaceControl());
                    this.$startTransaction.apply();
                } else {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    try {
                        transaction2.reparent(animatedWindow.leash, viewRootImpl.getSurfaceControl()).apply();
                        transaction2.close();
                    } finally {
                    }
                }
                animationDelegateInternal.reparent = true;
            } catch (Exception unused) {
                Log.e("ActivityTransitionAnimator", "Failed to reparent transition leash: already released");
                animationDelegateInternal.reparent = false;
            }
        }
        if (this.$startTransaction != null) {
            animationDelegateInternal.applyStateToWindow(animatedWindow, createAnimatorState(), 0.0f, this.$useSpring, this.$startTransaction);
        }
        controller.onTransitionAnimationStart(z);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
        this.$$delegate_0.setTransitionContainer(viewGroup);
    }
}
