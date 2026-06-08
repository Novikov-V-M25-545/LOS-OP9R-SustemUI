package com.android.systemui.statusbar.events;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.util.animation.AnimationUtil$Companion;
import com.android.systemui.util.leak.RotationUtils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerImpl implements SystemEventChipAnimationController {
    public Rect animRect;
    public int animationDirection;
    public FrameLayout animationWindowView;
    public Rect chipBounds;
    public int chipMinWidth;
    public StatusBarContentInsetsProvider contentInsetsProvider;
    public Context context;
    public BackgroundAnimatableView currentAnimatedView;
    public int dotSize;
    public boolean initialized;
    public SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 statusBarContentInsetsChangedListener;
    public StatusBarWindowController statusBarWindowController;
    public ContextThemeWrapper themedContext;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.SystemEventChipAnimationControllerImpl$onSystemEventAnimationFinish$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd$1(Animator animator) {
            Object obj;
            SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
            FrameLayout frameLayout = systemEventChipAnimationControllerImpl.animationWindowView;
            if (frameLayout == null || (obj = systemEventChipAnimationControllerImpl.currentAnimatedView) == null) {
                return;
            }
            if (frameLayout == null) {
                frameLayout = null;
            }
            frameLayout.removeView((View) obj);
        }
    }

    public static final void access$updateAnimatedViewBoundsHeight(SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl, int i, int i2) {
        Rect rect = systemEventChipAnimationControllerImpl.animRect;
        float f = i / 2;
        rect.set(rect.left, i2 - MathKt.roundToInt(f), systemEventChipAnimationControllerImpl.animRect.right, MathKt.roundToInt(f) + i2);
        systemEventChipAnimationControllerImpl.updateCurrentAnimatedView();
    }

    public static final void access$updateAnimatedViewBoundsWidth(SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl, int i) {
        if (systemEventChipAnimationControllerImpl.animationDirection == 1) {
            Rect rect = systemEventChipAnimationControllerImpl.animRect;
            int i2 = systemEventChipAnimationControllerImpl.chipBounds.right;
            rect.set(i2 - i, rect.top, i2, rect.bottom);
        } else {
            Rect rect2 = systemEventChipAnimationControllerImpl.animRect;
            int i3 = systemEventChipAnimationControllerImpl.chipBounds.left;
            rect2.set(i3, rect2.top, i + i3, rect2.bottom);
        }
        systemEventChipAnimationControllerImpl.updateCurrentAnimatedView();
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void announceForAccessibility(String str) {
        Object obj = this.currentAnimatedView;
        if (obj != null) {
            ((View) obj).setStateDescription(str);
        }
    }

    public final void measure(View view) {
        FrameLayout frameLayout = this.animationWindowView;
        if (frameLayout == null) {
            frameLayout = null;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) frameLayout.getParent()).getWidth(), ConstraintSet.Layout.UNSET_GONE_MARGIN);
        FrameLayout frameLayout2 = this.animationWindowView;
        view.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((View) (frameLayout2 != null ? frameLayout2 : null).getParent()).getHeight(), ConstraintSet.Layout.UNSET_GONE_MARGIN));
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationBegin() {
        View contentView;
        this.animRect.set(this.chipBounds);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(AnimationUtil$Companion.getFrames(7));
        valueAnimatorOfFloat.setDuration(AnimationUtil$Companion.getFrames(5));
        valueAnimatorOfFloat.setInterpolator(null);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(7);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1);
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView != null && (contentView = backgroundAnimatableView.getContentView()) != null) {
            contentView.setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(AnimationUtil$Companion.getFrames(10));
        valueAnimatorOfFloat2.setDuration(AnimationUtil$Companion.getFrames(10));
        valueAnimatorOfFloat2.setInterpolator(null);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(8);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.$this_apply = valueAnimatorOfFloat2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.chipMinWidth, this.chipBounds.width());
        valueAnimatorOfInt.setStartDelay(AnimationUtil$Companion.getFrames(7));
        valueAnimatorOfInt.setDuration(AnimationUtil$Companion.getFrames(23));
        valueAnimatorOfInt.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_IN);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(0);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.$this_apply = valueAnimatorOfInt;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt);
        return animatorSet;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationFinish(boolean z) {
        AnimatorSet animatorSet;
        int i = this.chipMinWidth;
        this.animRect.set(this.chipBounds);
        int i2 = 3;
        int i3 = 1;
        int i4 = 5;
        int i5 = 2;
        int i6 = 6;
        if (z) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.chipBounds.width(), i);
            valueAnimatorOfInt.setDuration(AnimationUtil$Companion.getFrames(9));
            valueAnimatorOfInt.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_CHIP_WIDTH_TO_DOT_KEYFRAME_1);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i4);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.$this_apply = valueAnimatorOfInt;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1);
            int i7 = this.dotSize;
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i, i7);
            valueAnimatorOfInt2.setStartDelay(AnimationUtil$Companion.getFrames(9));
            valueAnimatorOfInt2.setDuration(AnimationUtil$Companion.getFrames(20));
            valueAnimatorOfInt2.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_CHIP_WIDTH_TO_DOT_KEYFRAME_2);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i6);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.$this_apply = valueAnimatorOfInt2;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12);
            int i8 = i7 * 2;
            Rect rect = this.chipBounds;
            int iHeight = (rect.height() / 2) + rect.top;
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(this.chipBounds.height(), i8);
            valueAnimatorOfInt3.setStartDelay(AnimationUtil$Companion.getFrames(8));
            valueAnimatorOfInt3.setDuration(AnimationUtil$Companion.getFrames(6));
            valueAnimatorOfInt3.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_CHIP_HEIGHT_TO_DOT_KEYFRAME_1);
            SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 = new SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(0);
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.$this_apply = valueAnimatorOfInt3;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.$chipVerticalCenter = iHeight;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt3.addUpdateListener(systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1);
            ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(i8, i7);
            valueAnimatorOfInt4.setStartDelay(AnimationUtil$Companion.getFrames(14));
            valueAnimatorOfInt4.setDuration(AnimationUtil$Companion.getFrames(15));
            valueAnimatorOfInt4.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_CHIP_HEIGHT_TO_DOT_KEYFRAME_2);
            SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12 = new SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(i3);
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.this$0 = this;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.$this_apply = valueAnimatorOfInt4;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.$chipVerticalCenter = iHeight;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt4.addUpdateListener(systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12);
            ValueAnimator valueAnimatorOfInt5 = ValueAnimator.ofInt(0, i7);
            valueAnimatorOfInt5.setStartDelay(AnimationUtil$Companion.getFrames(3));
            valueAnimatorOfInt5.setDuration(AnimationUtil$Companion.getFrames(11));
            valueAnimatorOfInt5.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_CHIP_MOVE_TO_DOT);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(4);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.$this_apply = valueAnimatorOfInt5;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt5.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13);
            animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3, valueAnimatorOfInt4, valueAnimatorOfInt5);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setStartDelay(AnimationUtil$Companion.getFrames(6));
            valueAnimatorOfFloat.setDuration(AnimationUtil$Companion.getFrames(6));
            valueAnimatorOfFloat.setInterpolator(null);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i3);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14.$this_apply = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(AnimationUtil$Companion.getFrames(5));
            valueAnimatorOfFloat2.setInterpolator(null);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i5);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15.$this_apply = valueAnimatorOfFloat2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15);
            ValueAnimator valueAnimatorOfInt6 = ValueAnimator.ofInt(this.chipBounds.width(), i);
            valueAnimatorOfInt6.setDuration(AnimationUtil$Companion.getFrames(23));
            valueAnimatorOfInt6.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_OUT);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i2);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16.$this_apply = valueAnimatorOfInt6;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt6.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16);
            animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt6);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(anonymousClass1);
        return animatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void prepareChipAnimation(Function1 function1) {
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.contentInsetsProvider;
        if (!this.initialized) {
            this.initialized = true;
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.context, R.style.Theme_SystemUI_QuickSettings);
            this.themedContext = contextThemeWrapper;
            this.animationWindowView = (FrameLayout) LayoutInflater.from(contextThemeWrapper).inflate(R.layout.system_event_animation_window, (ViewGroup) null);
            ContextThemeWrapper contextThemeWrapper2 = this.themedContext;
            if (contextThemeWrapper2 == null) {
                contextThemeWrapper2 = null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, contextThemeWrapper2.getResources().getDimensionPixelSize(R.dimen.status_bar_height));
            layoutParams.gravity = 8388661;
            StatusBarWindowController statusBarWindowController = this.statusBarWindowController;
            FrameLayout frameLayout = this.animationWindowView;
            if (frameLayout == null) {
                frameLayout = null;
            }
            ((StatusBarWindowControllerImpl) statusBarWindowController).mStatusBarWindowView.addView(frameLayout, layoutParams);
            FrameLayout frameLayout2 = this.animationWindowView;
            if (frameLayout2 == null) {
                frameLayout2 = null;
            }
            frameLayout2.setClipToPadding(false);
            FrameLayout frameLayout3 = this.animationWindowView;
            if (frameLayout3 == null) {
                frameLayout3 = null;
            }
            frameLayout3.setClipChildren(false);
            ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).addCallback(this.statusBarContentInsetsChangedListener);
        }
        FrameLayout frameLayout4 = this.animationWindowView;
        if (frameLayout4 == null) {
            frameLayout4 = null;
        }
        this.animationDirection = frameLayout4.isLayoutRtl() ? 2 : 1;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
        Insets statusBarContentInsetsForCurrentRotation = statusBarContentInsetsProviderImpl.getStatusBarContentInsetsForCurrentRotation();
        ContextThemeWrapper contextThemeWrapper3 = this.themedContext;
        if (contextThemeWrapper3 == null) {
            contextThemeWrapper3 = null;
        }
        BackgroundAnimatableView backgroundAnimatableView = (BackgroundAnimatableView) function1.invoke(contextThemeWrapper3);
        FrameLayout frameLayout5 = this.animationWindowView;
        if (frameLayout5 == null) {
            frameLayout5 = null;
        }
        backgroundAnimatableView.getClass();
        View view = (View) backgroundAnimatableView;
        FrameLayout frameLayout6 = this.animationWindowView;
        int i = (frameLayout6 != null ? frameLayout6 : null).isLayoutRtl() ? statusBarContentInsetsForCurrentRotation.left : statusBarContentInsetsForCurrentRotation.right;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388629;
        layoutParams2.setMarginEnd(i);
        frameLayout5.addView(view, layoutParams2);
        view.setAlpha(0.0f);
        if (view.isAttachedToWindow()) {
            measure(view);
            updateChipBounds(backgroundAnimatableView, statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(RotationUtils.getExactRotation(statusBarContentInsetsProviderImpl.context)));
        } else {
            SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 = new SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1();
            systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1.$it = backgroundAnimatableView;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1);
        }
        this.currentAnimatedView = backgroundAnimatableView;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void stop() {
        ((StatusBarContentInsetsProviderImpl) this.contentInsetsProvider).removeCallback(this.statusBarContentInsetsChangedListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateChipBounds(BackgroundAnimatableView backgroundAnimatableView, Rect rect) {
        int measuredWidth;
        int measuredWidth2;
        int i = rect.top;
        int iHeight = rect.height();
        backgroundAnimatableView.getClass();
        View view = (View) backgroundAnimatableView;
        int measuredHeight = ((iHeight - view.getMeasuredHeight()) / 2) + i;
        int measuredHeight2 = view.getMeasuredHeight() + measuredHeight;
        if (this.animationDirection == 1) {
            measuredWidth = rect.right;
            measuredWidth2 = measuredWidth - view.getMeasuredWidth();
        } else {
            int i2 = rect.left;
            measuredWidth = view.getMeasuredWidth() + i2;
            measuredWidth2 = i2;
        }
        Rect rect2 = new Rect(measuredWidth2, measuredHeight, measuredWidth, measuredHeight2);
        this.chipBounds = rect2;
        this.animRect.set(rect2);
    }

    public final void updateCurrentAnimatedView() {
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView != null) {
            Rect rect = this.animRect;
            backgroundAnimatableView.setBoundsForAnimation(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public static /* synthetic */ void getChipBounds$annotations() {
    }

    public static /* synthetic */ void getInitialized$annotations() {
    }
}
