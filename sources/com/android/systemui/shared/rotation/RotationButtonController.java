package com.android.systemui.shared.rotation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.view.IRotationWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.OneShotPreDrawListener;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.view.RotationPolicy;
import com.android.systemui.navigationbar.views.NavigationBarView$$ExternalSyntheticLambda2;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.shared.recents.utilities.ViewRippler;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListener;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationButtonController {
    public AccessibilityManager mAccessibilityManager;
    public int mBehavior;
    public Executor mBgExecutor;
    public RotationButtonController$$ExternalSyntheticLambda0 mCancelPendingRotationProposal;
    public Context mContext;
    public int mDarkIconColor;
    public boolean mDocked;
    public AnonymousClass1 mDockedReceiver;
    public boolean mHomeRotationEnabled;
    public boolean mHoveringRotationSuggestion;
    public int mIconCcwStart0ResId;
    public int mIconCcwStart90ResId;
    public int mIconCwStart0ResId;
    public int mIconCwStart90ResId;
    public int mIconResId;
    public boolean mIsNavigationBarShowing;
    public boolean mIsRecentsAnimationRunning;
    public int mLastRotationSuggestion;
    public int mLightIconColor;
    public boolean mListenersRegistered;
    public Handler mMainThreadHandler;
    public int mNavBarMode;
    public boolean mPendingRotationSuggestion;
    public RotationButtonController$$ExternalSyntheticLambda0 mRemoveRotationProposal;
    public Animator mRotateHideAnimator;
    public FloatingRotationButton mRotationButton;
    public RotationPolicyWrapperImpl mRotationPolicyWrapper;
    public RotationWatcher mRotationWatcher;
    public boolean mRotationWatcherRegistered;
    public boolean mSkipOverrideUserLockPrefsOnce;
    public TaskStackListenerImpl mTaskStackListener;
    public UiEventLogger mUiEventLogger;
    public ViewRippler mViewRippler;
    public NavigationBarView$$ExternalSyntheticLambda2 mWindowRotationProvider;
    public static final boolean OEM_DISALLOW_ROTATION_IN_SUW = SystemProperties.getBoolean("ro.setupwizard.rotation_locked", false);
    public static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum RotationButtonEvent implements UiEventLogger.UiEventEnum {
        ROTATION_SUGGESTION_SHOWN(206),
        ROTATION_SUGGESTION_ACCEPTED(207);

        private final int mId;

        RotationButtonEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RotationWatcher extends IRotationWatcher.Stub {
        public RotationButtonController mHost;

        public final void onRotationChanged(int i) {
            RotationButtonController rotationButtonController = this.mHost;
            if (rotationButtonController == null) {
                return;
            }
            Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(rotationButtonController.mContext);
            Handler handler = rotationButtonController.mMainThreadHandler;
            RotationButtonController$RotationWatcher$$ExternalSyntheticLambda0 rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0 = new RotationButtonController$RotationWatcher$$ExternalSyntheticLambda0();
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$0 = rotationButtonController;
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$1 = i;
            rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0.f$2 = boolIsRotationLocked;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(rotationButtonController$RotationWatcher$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskStackListenerImpl implements TaskStackChangeListener {
        public /* synthetic */ RotationButtonController this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onActivityRequestedOrientationChanged(int i) {
            Executor executor = this.this$0.mBgExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0();
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskMovedToFront() {
            this.this$0.setRotateSuggestionButtonState(false, false);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskRemoved() {
            this.this$0.setRotateSuggestionButtonState(false, false);
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChanged() {
            this.this$0.setRotateSuggestionButtonState(false, false);
        }
    }

    public boolean canShowRotationButton() {
        return this.mIsNavigationBarShowing || this.mBehavior == 1 || QuickStepContract.isGesturalMode(this.mNavBarMode);
    }

    public final void onRotationWatcherChanged(int i, Boolean bool) {
        FloatingRotationButton floatingRotationButton;
        if (this.mListenersRegistered && bool != null) {
            if (bool.booleanValue() || ((floatingRotationButton = this.mRotationButton) != null && floatingRotationButton.mIsShowing)) {
                if (this.mSkipOverrideUserLockPrefsOnce) {
                    this.mSkipOverrideUserLockPrefsOnce = false;
                } else if (i == RotationPolicy.getNaturalRotation() && bool.booleanValue() && !this.mDocked) {
                    RotationPolicy.setRotationLockAtAngle(this.mRotationPolicyWrapper.context, true, i, "RotationButtonController#onRotationWatcherChanged");
                }
                setRotateSuggestionButtonState(false, true);
            }
        }
    }

    public final void rescheduleRotationTimeout(boolean z) {
        Animator animator;
        FloatingRotationButton floatingRotationButton;
        RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = this.mRemoveRotationProposal;
        Handler handler = this.mMainThreadHandler;
        if (!z || (((animator = this.mRotateHideAnimator) == null || !animator.isRunning()) && (floatingRotationButton = this.mRotationButton) != null && floatingRotationButton.mIsShowing)) {
            handler.removeCallbacks(rotationButtonController$$ExternalSyntheticLambda0);
            handler.postDelayed(rotationButtonController$$ExternalSyntheticLambda0, this.mAccessibilityManager.getRecommendedTimeoutMillis(this.mHoveringRotationSuggestion ? 16000 : 5000, 4));
        }
    }

    public final void setRotateSuggestionButtonState(boolean z, boolean z2) {
        FloatingRotationButtonView floatingRotationButtonView;
        AnimatedVectorDrawable animatedVectorDrawable;
        ViewRippler viewRippler = this.mViewRippler;
        FloatingRotationButton floatingRotationButton = this.mRotationButton;
        if (floatingRotationButton == null) {
            return;
        }
        if ((!z && !floatingRotationButton.mIsShowing) || (floatingRotationButtonView = floatingRotationButton.mKeyButtonView) == null || (animatedVectorDrawable = floatingRotationButton.mAnimatedDrawable) == null) {
            return;
        }
        this.mPendingRotationSuggestion = false;
        this.mMainThreadHandler.removeCallbacks(this.mCancelPendingRotationProposal);
        int i = 1;
        if (!z) {
            View view = viewRippler.mRoot;
            if (view != null) {
                view.removeCallbacks(viewRippler.mRipple);
            }
            if (z2) {
                Animator animator = this.mRotateHideAnimator;
                if (animator != null && animator.isRunning()) {
                    this.mRotateHideAnimator.pause();
                }
                this.mRotationButton.hide();
                return;
            }
            Animator animator2 = this.mRotateHideAnimator;
            if (animator2 == null || !animator2.isRunning()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingRotationButtonView, "alpha", 0.0f);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
                objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shared.rotation.RotationButtonController.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator3) {
                        FloatingRotationButton floatingRotationButton2 = RotationButtonController.this.mRotationButton;
                        if (floatingRotationButton2 != null) {
                            floatingRotationButton2.hide();
                        }
                    }
                });
                this.mRotateHideAnimator = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
                return;
            }
            return;
        }
        Animator animator3 = this.mRotateHideAnimator;
        if (animator3 != null && animator3.isRunning()) {
            this.mRotateHideAnimator.cancel();
        }
        this.mRotateHideAnimator = null;
        floatingRotationButtonView.setAlpha(1.0f);
        animatedVectorDrawable.reset();
        animatedVectorDrawable.start();
        if (Settings.Secure.getInt(this.mContext.getContentResolver(), "num_rotation_suggestions_accepted", 0) < 3) {
            View view2 = viewRippler.mRoot;
            ViewRippler.AnonymousClass1 anonymousClass1 = viewRippler.mRipple;
            if (view2 != null) {
                view2.removeCallbacks(anonymousClass1);
            }
            viewRippler.mRoot = floatingRotationButtonView;
            floatingRotationButtonView.postOnAnimationDelayed(anonymousClass1, 50L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 2000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 4000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 6000L);
            viewRippler.mRoot.postOnAnimationDelayed(anonymousClass1, 8000L);
        }
        FloatingRotationButton floatingRotationButton2 = this.mRotationButton;
        if (floatingRotationButton2.mIsShowing) {
            return;
        }
        floatingRotationButton2.mIsShowing = true;
        floatingRotationButton2.mWindowManager.addView(floatingRotationButton2.mKeyButtonContainer, floatingRotationButton2.adjustViewPositionAndCreateLayoutParams());
        AnimatedVectorDrawable animatedVectorDrawable2 = floatingRotationButton2.mAnimatedDrawable;
        if (animatedVectorDrawable2 != null) {
            animatedVectorDrawable2.reset();
            floatingRotationButton2.mAnimatedDrawable.start();
        }
        FloatingRotationButtonView floatingRotationButtonView2 = floatingRotationButton2.mKeyButtonView;
        FloatingRotationButton$$ExternalSyntheticLambda0 floatingRotationButton$$ExternalSyntheticLambda0 = new FloatingRotationButton$$ExternalSyntheticLambda0(i);
        floatingRotationButton$$ExternalSyntheticLambda0.f$0 = floatingRotationButton2;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(floatingRotationButtonView2, floatingRotationButton$$ExternalSyntheticLambda0);
    }

    public final void showAndLogRotationSuggestion() {
        setRotateSuggestionButtonState(true, false);
        rescheduleRotationTimeout(false);
        this.mUiEventLogger.log(RotationButtonEvent.ROTATION_SUGGESTION_SHOWN);
    }
}
