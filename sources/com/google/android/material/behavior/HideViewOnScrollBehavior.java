package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class HideViewOnScrollBehavior extends CoordinatorLayout.Behavior {
    public AccessibilityManager accessibilityManager;
    public ViewPropertyAnimator currentAnimator;
    public int currentState;
    public final boolean disableOnTouchExploration;
    public int enterAnimDuration;
    public TimeInterpolator enterAnimInterpolator;
    public int exitAnimDuration;
    public TimeInterpolator exitAnimInterpolator;
    public HideViewOnScrollDelegate hideOnScrollViewDelegate;
    public final LinkedHashSet onScrollStateChangedListeners;
    public int size;
    public HideViewOnScrollBehavior$$ExternalSyntheticLambda0 touchExplorationListener;
    public final boolean viewEdgeOverride;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.currentAnimator = null;
        }
    }

    public HideViewOnScrollBehavior(int i) {
        this();
        this.viewEdgeOverride = true;
        setViewEdgeInternal(i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (this.accessibilityManager == null) {
            this.accessibilityManager = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null && this.touchExplorationListener == null) {
            HideViewOnScrollBehavior$$ExternalSyntheticLambda0 hideViewOnScrollBehavior$$ExternalSyntheticLambda0 = new HideViewOnScrollBehavior$$ExternalSyntheticLambda0();
            hideViewOnScrollBehavior$$ExternalSyntheticLambda0.f$0 = this;
            hideViewOnScrollBehavior$$ExternalSyntheticLambda0.f$1 = view;
            VarHandle.storeStoreFence();
            this.touchExplorationListener = hideViewOnScrollBehavior$$ExternalSyntheticLambda0;
            accessibilityManager.addTouchExplorationStateChangeListener(hideViewOnScrollBehavior$$ExternalSyntheticLambda0);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(anonymousClass1);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!this.viewEdgeOverride) {
            int i2 = ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).gravity;
            if (i2 == 80 || i2 == 81) {
                setViewEdgeInternal(1);
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(i2, i);
                setViewEdgeInternal((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
            }
        }
        this.size = this.hideOnScrollViewDelegate.getSize(view, marginLayoutParams);
        this.enterAnimDuration = MotionUtils.resolveThemeDuration(R.attr.motionDurationLong2, 225, view.getContext());
        this.exitAnimDuration = MotionUtils.resolveThemeDuration(R.attr.motionDurationMedium4, 175, view.getContext());
        this.enterAnimInterpolator = MotionUtils.resolveThemeInterpolator(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
        this.exitAnimInterpolator = MotionUtils.resolveThemeInterpolator(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        AccessibilityManager accessibilityManager;
        if (i <= 0) {
            if (i < 0) {
                slideIn(view);
                return;
            }
            return;
        }
        if (this.currentState == 1) {
            return;
        }
        if (this.disableOnTouchExploration && (accessibilityManager = this.accessibilityManager) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.currentAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.currentState = 1;
        Iterator it = this.onScrollStateChangedListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.currentAnimator = this.hideOnScrollViewDelegate.getViewTranslationAnimator(view, this.size).setInterpolator(this.exitAnimInterpolator).setDuration(this.exitAnimDuration).setListener(new AnonymousClass2());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public final void setViewEdgeInternal(int i) {
        HideViewOnScrollDelegate hideViewOnScrollDelegate = this.hideOnScrollViewDelegate;
        if (hideViewOnScrollDelegate == null || hideViewOnScrollDelegate.getViewEdge() != i) {
            if (i == 0) {
                this.hideOnScrollViewDelegate = new HideRightViewOnScrollDelegate();
            } else if (i == 1) {
                this.hideOnScrollViewDelegate = new HideBottomViewOnScrollDelegate();
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Invalid view edge position value: ", ". Must be 0, 1 or 2."));
                }
                this.hideOnScrollViewDelegate = new HideLeftViewOnScrollDelegate();
            }
        }
    }

    public final void slideIn(View view) {
        if (this.currentState == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.currentAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.currentState = 2;
        Iterator it = this.onScrollStateChangedListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.hideOnScrollViewDelegate.getClass();
        this.currentAnimator = this.hideOnScrollViewDelegate.getViewTranslationAnimator(view, 0).setInterpolator(this.enterAnimInterpolator).setDuration(this.enterAnimDuration).setListener(new AnonymousClass2());
    }

    public HideViewOnScrollBehavior() {
        this.disableOnTouchExploration = true;
        this.onScrollStateChangedListeners = new LinkedHashSet();
        this.size = 0;
        this.currentState = 2;
        this.viewEdgeOverride = false;
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        this.disableOnTouchExploration = true;
        this.onScrollStateChangedListeners = new LinkedHashSet();
        this.size = 0;
        this.currentState = 2;
        this.viewEdgeOverride = false;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ HideViewOnScrollBehavior this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            AccessibilityManager accessibilityManager;
            HideViewOnScrollBehavior hideViewOnScrollBehavior = this.this$0;
            HideViewOnScrollBehavior$$ExternalSyntheticLambda0 hideViewOnScrollBehavior$$ExternalSyntheticLambda0 = hideViewOnScrollBehavior.touchExplorationListener;
            if (hideViewOnScrollBehavior$$ExternalSyntheticLambda0 == null || (accessibilityManager = hideViewOnScrollBehavior.accessibilityManager) == null) {
                return;
            }
            accessibilityManager.removeTouchExplorationStateChangeListener(hideViewOnScrollBehavior$$ExternalSyntheticLambda0);
            this.this$0.touchExplorationListener = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
