package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Region;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$startDismissal$2;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$startDismissal$3;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy {
    public static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_DISMISSAL_SPRING = new DesktopExperienceFlags.DesktopExperienceFlag(ScreenshotShelfViewProxy$Companion$SCREENSHOT_DISMISSAL_SPRING$1.INSTANCE, true, "com.android.systemui.screenshot_dismissal_spring");
    public ScreenshotAnimationController animationController;
    public ScreenshotController$reloadAssets$1 callbacks;
    public Context context;
    public int displayId;
    public InputChannelCompat$InputEventReceiver inputEventReceiver;
    public InputMonitorCompat inputMonitor;
    public boolean isDismissing;
    public UiEventLogger logger;
    public String packageName;
    public View screenshotPreview;
    public ThumbnailObserver thumbnailObserver;
    public ScreenshotShelfView view;
    public ScreenshotViewModel viewModel;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements ViewTreeObserver.OnComputeInternalInsetsListener {
        public /* synthetic */ ScreenshotShelfViewProxy this$0;

        public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
            internalInsetsInfo.setTouchableInsets(3);
            Region region = internalInsetsInfo.touchableRegion;
            ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
            region.set(screenshotShelfViewProxy.view.getTouchRegion(screenshotShelfViewProxy.windowManager.getCurrentWindowMetrics().getWindowInsets()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ScreenshotShelfViewProxy this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
            screenshotShelfViewProxy.stopInputListening();
            InputMonitorCompat inputMonitorCompat = new InputMonitorCompat("Screenshot", screenshotShelfViewProxy.displayId);
            Looper mainLooper = Looper.getMainLooper();
            Choreographer choreographer = Choreographer.getInstance();
            ScreenshotShelfViewProxy$startInputListening$1$1 screenshotShelfViewProxy$startInputListening$1$1 = new ScreenshotShelfViewProxy$startInputListening$1$1();
            screenshotShelfViewProxy$startInputListening$1$1.this$0 = screenshotShelfViewProxy;
            VarHandle.storeStoreFence();
            screenshotShelfViewProxy.inputEventReceiver = inputMonitorCompat.getInputReceiver(mainLooper, choreographer, screenshotShelfViewProxy$startInputListening$1$1);
            screenshotShelfViewProxy.inputMonitor = inputMonitorCompat;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.stopInputListening();
        }
    }

    public final void requestDismissal(ScreenshotEvent screenshotEvent, Float f) {
        ScreenshotAnimationController screenshotAnimationController = this.animationController;
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
        if (this.isDismissing) {
            Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
            return;
        }
        if (screenshotEvent != null) {
            this.logger.log(screenshotEvent, 0, this.packageName);
        }
        if (!SCREENSHOT_DISMISSAL_SPRING.isTrue()) {
            ScreenshotShelfView screenshotShelfView = screenshotAnimationController.view;
            Animator animator = screenshotAnimationController.animator;
            if (animator != null) {
                animator.cancel();
            }
            float adjustedVelocity = screenshotAnimationController.getAdjustedVelocity(f);
            float right = adjustedVelocity < 0.0f ? screenshotAnimationController.actionContainer.getRight() * (-1.0f) : screenshotShelfView.getResources().getDisplayMetrics().widthPixels - screenshotAnimationController.actionContainer.getLeft();
            float translationX = right - screenshotShelfView.getTranslationX();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(screenshotShelfView.getTranslationX(), right);
            ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(5);
            screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
            valueAnimatorOfFloat.setDuration((long) Math.abs(translationX / adjustedVelocity));
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(8);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(7);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12);
            screenshotAnimationController.animator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.screenshot.ScreenshotShelfViewProxy.requestDismissal.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    ScreenshotShelfViewProxy screenshotShelfViewProxy = ScreenshotShelfViewProxy.this;
                    screenshotShelfViewProxy.isDismissing = false;
                    ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = screenshotShelfViewProxy.callbacks;
                    if (screenshotController$reloadAssets$1 != null) {
                        screenshotController$reloadAssets$1.this$0.finishDismiss();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    ScreenshotShelfViewProxy.this.isDismissing = true;
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda1(1);
        screenshotShelfViewProxy$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ScreenshotShelfView screenshotShelfView2 = screenshotAnimationController.view;
        SpringAnimation springAnimation = screenshotAnimationController.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        Animator animator2 = screenshotAnimationController.animator;
        if (animator2 != null) {
            animator2.cancel();
        }
        float adjustedVelocity2 = screenshotAnimationController.getAdjustedVelocity(f);
        float dimensionPixelOffset = screenshotShelfView2.getResources().getDimensionPixelOffset(R.dimen.dismissal_max_distance_fadeout);
        float translationX2 = screenshotShelfView2.getTranslationX();
        SpringAnimation springAnimation2 = new SpringAnimation(screenshotShelfView2, DynamicAnimation.TRANSLATION_X, (Math.signum(adjustedVelocity2) * dimensionPixelOffset * 1.2f) + translationX2);
        springAnimation2.setStartVelocity(adjustedVelocity2 * 1000);
        springAnimation2.setStartValue(translationX2);
        SpringForce spring = springAnimation2.getSpring();
        if (spring != null) {
            spring.setStiffness(200.0f);
        }
        SpringForce spring2 = springAnimation2.getSpring();
        if (spring2 != null) {
            spring2.setDampingRatio(1.0f);
        }
        screenshotAnimationController.dismissalSpring = springAnimation2;
        ScreenshotAnimationController$startDismissal$2 screenshotAnimationController$startDismissal$2 = new ScreenshotAnimationController$startDismissal$2();
        screenshotAnimationController$startDismissal$2.this$0 = screenshotAnimationController;
        screenshotAnimationController$startDismissal$2.$startingTranslation = translationX2;
        screenshotAnimationController$startDismissal$2.$maxDistanceFadeout = dimensionPixelOffset;
        VarHandle.storeStoreFence();
        springAnimation2.addUpdateListener(screenshotAnimationController$startDismissal$2);
        SpringAnimation springAnimation3 = screenshotAnimationController.dismissalSpring;
        if (springAnimation3 != null) {
            ScreenshotAnimationController$startDismissal$3 screenshotAnimationController$startDismissal$3 = new ScreenshotAnimationController$startDismissal$3();
            screenshotAnimationController$startDismissal$3.$onEnd = screenshotShelfViewProxy$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            springAnimation3.addEndListener(screenshotAnimationController$startDismissal$3);
        }
        SpringAnimation springAnimation4 = screenshotAnimationController.dismissalSpring;
        if (springAnimation4 != null) {
            springAnimation4.start();
        }
        this.isDismissing = true;
    }

    public final void reset() {
        ScreenshotAnimationController screenshotAnimationController = this.animationController;
        Animator animator = screenshotAnimationController.animator;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = screenshotAnimationController.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        ScreenshotViewModel screenshotViewModel = this.viewModel;
        screenshotViewModel._preview.setValue(null);
        screenshotViewModel._scrollingScrim.setValue(null);
        screenshotViewModel._badge.setValue(null);
        screenshotViewModel._previewAction.setValue(null);
        screenshotViewModel._actions.setValue(EmptyList.INSTANCE);
        StateFlowImpl stateFlowImpl = screenshotViewModel._animationState;
        AnimationState animationState = AnimationState.NOT_STARTED;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, animationState);
        StateFlowImpl stateFlowImpl2 = screenshotViewModel._isAnimating;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        screenshotViewModel._scrollableRect.setValue(null);
    }

    public final void stopInputListening() {
        InputMonitorCompat inputMonitorCompat = this.inputMonitor;
        if (inputMonitorCompat != null) {
            inputMonitorCompat.dispose();
        }
        this.inputMonitor = null;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.inputEventReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            inputChannelCompat$InputEventReceiver.dispose();
        }
        this.inputEventReceiver = null;
    }
}
