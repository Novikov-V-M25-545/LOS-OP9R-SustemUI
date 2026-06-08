package com.android.wm.shell.bubbles.animation;

import android.content.ContentResolver;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda0;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda16;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda3;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.google.android.collect.Sets;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackAnimationController extends PhysicsAnimationLayout.PhysicsAnimationController {
    public PhysicsAnimator.SpringConfig mAnimateOutSpringConfig;
    public Rect mAnimatingToBounds;
    public BubbleStackView$$ExternalSyntheticLambda16 mBubbleCountSupplier;
    public int mBubblePaddingTop;
    public int mBubbleSize;
    public int mElevation;
    public boolean mFirstBubbleSpringingToTouch;
    public FloatingContentCoordinator mFloatingContentCoordinator;
    public boolean mIsMovingFromFlinging;
    public AnonymousClass2 mMagnetizedStack;
    public int mMaxBubbles;
    public BubbleStackView$$ExternalSyntheticLambda0 mOnBubbleAnimatedOutAction;
    public BubbleStackView$$ExternalSyntheticLambda0 mOnStackAnimationFinished;
    public BubblePositioner mPositioner;
    public float mPreImeY;
    public boolean mSpringToTouchOnNextMotionEvent;
    public AnonymousClass1 mStackFloatingContent;
    public boolean mStackMovedToStartPosition;
    public float mStackOffset;
    public PointF mStackPosition;
    public HashMap mStackPositionAnimations;
    public float mSwapAnimationOffset;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.animation.StackAnimationController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FloatingContentCoordinator.FloatingContent {
        public Rect mFloatingBoundsOnScreen;
        public /* synthetic */ StackAnimationController this$0;

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public final Rect getAllowedFloatingBoundsRegion() {
            Rect floatingBoundsOnScreen = getFloatingBoundsOnScreen();
            Rect rect = new Rect();
            StackAnimationController stackAnimationController = this.this$0;
            stackAnimationController.mPositioner.getAllowableStackPositionRegion(stackAnimationController.mBubbleCountSupplier.f$0.getBubbleCount()).roundOut(rect);
            rect.right = floatingBoundsOnScreen.width() + rect.right;
            rect.bottom = floatingBoundsOnScreen.height() + rect.bottom;
            return rect;
        }

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public final Rect getFloatingBoundsOnScreen() {
            StackAnimationController stackAnimationController = this.this$0;
            if (!stackAnimationController.mAnimatingToBounds.isEmpty()) {
                return stackAnimationController.mAnimatingToBounds;
            }
            if (stackAnimationController.mLayout.getChildCount() > 0) {
                Rect rect = this.mFloatingBoundsOnScreen;
                PointF pointF = stackAnimationController.mStackPosition;
                float f = pointF.x;
                float f2 = pointF.y;
                int i = stackAnimationController.mBubbleSize;
                rect.set((int) f, (int) f2, ((int) f) + i, ((int) f2) + i + stackAnimationController.mBubblePaddingTop);
            } else {
                this.mFloatingBoundsOnScreen.setEmpty();
            }
            return this.mFloatingBoundsOnScreen;
        }

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public final void moveToBounds(Rect rect) {
            this.this$0.springStack(rect.left, rect.top, 700.0f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StackPositionProperty extends FloatPropertyCompat {
        public final DynamicAnimation.ViewProperty mProperty;

        public StackPositionProperty(DynamicAnimation.ViewProperty viewProperty) {
            viewProperty.toString();
            this.mProperty = viewProperty;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            StackAnimationController stackAnimationController = StackAnimationController.this;
            if (stackAnimationController.mLayout.getChildCount() <= 0) {
                return 0.0f;
            }
            return this.mProperty.getValue(stackAnimationController.mLayout.getChildAt(0));
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            StackAnimationController.this.moveFirstBubbleWithStackFollowing(this.mProperty, f);
        }
    }

    public final void animateInBubble(View view, int i) {
        BubblePositioner bubblePositioner = this.mPositioner;
        if (isActiveController()) {
            float offsetForChainedPropertyAnimation = getOffsetForChainedPropertyAnimation(DynamicAnimation.TRANSLATION_Y, 0);
            PointF pointF = this.mStackPosition;
            float f = (offsetForChainedPropertyAnimation * i) + pointF.y;
            float f2 = pointF.x;
            if (bubblePositioner.showBubblesVertically()) {
                view.setTranslationY(f);
                view.setTranslationX(isStackOnLeftSide() ? f2 - 100.0f : f2 + 100.0f);
            } else {
                view.setTranslationX(this.mStackPosition.x);
                view.setTranslationY(100.0f + f);
            }
            view.setScaleX(0.5f);
            view.setScaleY(0.5f);
            view.setAlpha(0.0f);
            ViewPropertyAnimator duration = view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(300L);
            StackAnimationController$$ExternalSyntheticLambda0 stackAnimationController$$ExternalSyntheticLambda0 = new StackAnimationController$$ExternalSyntheticLambda0(1);
            stackAnimationController$$ExternalSyntheticLambda0.f$0 = view;
            VarHandle.storeStoreFence();
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda0);
            view.setTag(R.id.reorder_animator_tag, viewPropertyAnimatorWithEndAction);
            if (bubblePositioner.showBubblesVertically()) {
                viewPropertyAnimatorWithEndAction.translationX(f2);
            } else {
                viewPropertyAnimatorWithEndAction.translationY(f);
            }
        }
    }

    public final void cancelStackPositionAnimation(DynamicAnimation.ViewProperty viewProperty) {
        if (this.mStackPositionAnimations.containsKey(viewProperty)) {
            ((DynamicAnimation) this.mStackPositionAnimations.get(viewProperty)).cancel();
        }
    }

    public final float flingStackThenSpringToEdge(float f, float f2, float f3) {
        boolean z = f - ((float) (this.mBubbleSize / 2)) >= ((float) (this.mLayout.getWidth() / 2)) ? f2 < -750.0f : f2 < 750.0f;
        RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(this.mBubbleCountSupplier.f$0.getBubbleCount());
        float f4 = z ? allowableStackPositionRegion.left : allowableStackPositionRegion.right;
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout != null && physicsAnimationLayout.getChildCount() != 0) {
            ContentResolver contentResolver = this.mLayout.getContext().getContentResolver();
            float f5 = Settings.Secure.getFloat(contentResolver, "bubble_stiffness", 700.0f);
            float f6 = Settings.Secure.getFloat(contentResolver, "bubble_damping", 0.85f);
            float f7 = Settings.Secure.getFloat(contentResolver, "bubble_friction", 1.9f);
            float f8 = 4.2f * f7;
            float f9 = (f4 - f) * f8;
            notifyFloatingCoordinatorStackAnimatingTo(f4, Math.min(allowableStackPositionRegion.bottom, Math.max(allowableStackPositionRegion.top, (f3 / f8) + this.mStackPosition.y)));
            float fMin = z ? Math.min(f9, f2) : Math.max(f9, f2);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(f5);
            springForce.setDampingRatio(f6);
            flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_X, fMin, f7, springForce, Float.valueOf(f4));
            SpringForce springForce2 = new SpringForce();
            springForce2.setStiffness(f5);
            springForce2.setDampingRatio(f6);
            flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_Y, f3, f7, springForce2, null);
            this.mFirstBubbleSpringingToTouch = false;
            this.mIsMovingFromFlinging = true;
        }
        return f4;
    }

    public final void flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, float f, float f2, SpringForce springForce, Float f3) {
        if (isActiveController()) {
            Log.d("Bubbs.StackCtrl", "Flinging " + PhysicsAnimationLayout.getReadablePropertyName(viewProperty) + ".");
            StackPositionProperty stackPositionProperty = new StackPositionProperty(viewProperty);
            float value = this.mLayout.getChildCount() > 0 ? stackPositionProperty.mProperty.getValue(this.mLayout.getChildAt(0)) : 0.0f;
            RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(this.mBubbleCountSupplier.f$0.getBubbleCount());
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            float f4 = viewProperty.equals(anonymousClass1) ? allowableStackPositionRegion.left : allowableStackPositionRegion.top;
            float f5 = viewProperty.equals(anonymousClass1) ? allowableStackPositionRegion.right : allowableStackPositionRegion.bottom;
            FlingAnimation flingAnimation = new FlingAnimation(this, stackPositionProperty);
            flingAnimation.setFriction(f2);
            flingAnimation.mVelocity = f;
            flingAnimation.mMinValue = Math.min(value, f4);
            flingAnimation.mMaxValue = Math.max(value, f5);
            StackAnimationController$$ExternalSyntheticLambda4 stackAnimationController$$ExternalSyntheticLambda4 = new StackAnimationController$$ExternalSyntheticLambda4();
            stackAnimationController$$ExternalSyntheticLambda4.f$0 = this;
            stackAnimationController$$ExternalSyntheticLambda4.f$1 = viewProperty;
            stackAnimationController$$ExternalSyntheticLambda4.f$2 = springForce;
            stackAnimationController$$ExternalSyntheticLambda4.f$3 = f3;
            stackAnimationController$$ExternalSyntheticLambda4.f$4 = f4;
            stackAnimationController$$ExternalSyntheticLambda4.f$5 = f5;
            VarHandle.storeStoreFence();
            flingAnimation.addEndListener(stackAnimationController$$ExternalSyntheticLambda4);
            cancelStackPositionAnimation(viewProperty);
            this.mStackPositionAnimations.put(viewProperty, flingAnimation);
            flingAnimation.start();
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final Set getAnimatedProperties() {
        return Sets.newHashSet(new DynamicAnimation.ViewProperty[]{DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y, DynamicAnimation.ALPHA, DynamicAnimation.SCALE_X, DynamicAnimation.SCALE_Y});
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X) || viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            return i + 1;
        }
        return -1;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i) {
        if (!viewProperty.equals(DynamicAnimation.TRANSLATION_Y) || isStackStuckToTarget() || i > 1) {
            return 0.0f;
        }
        return this.mStackOffset;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final SpringForce getSpringForce(View view) {
        float f = Settings.Secure.getFloat(this.mLayout.getContext().getContentResolver(), "bubble_damping", 0.9f);
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(f);
        springForce.setStiffness(800.0f);
        return springForce;
    }

    public final boolean isStackOnLeftSide() {
        return this.mPositioner.isStackOnLeft(this.mStackPosition);
    }

    public final boolean isStackStuckToTarget() {
        AnonymousClass2 anonymousClass2 = this.mMagnetizedStack;
        return anonymousClass2 != null && anonymousClass2.getObjectStuckToTarget();
    }

    public final void moveFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, float f) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            this.mStackPosition.x = f;
        } else if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            this.mStackPosition.y = f;
        }
        if (this.mLayout.getChildCount() > 0) {
            viewProperty.setValue(this.mLayout.getChildAt(0), f);
            if (this.mLayout.getChildCount() > 1) {
                float offsetForChainedPropertyAnimation = getOffsetForChainedPropertyAnimation(viewProperty, 0) + f;
                PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = animationForChild(this.mLayout.getChildAt(1));
                physicsPropertyAnimatorAnimationForChild.property(viewProperty, offsetForChainedPropertyAnimation, new Runnable[0]);
                physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
            }
        }
    }

    public final void moveToFinalIndex(View view, int i, BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3) {
        ViewPropertyAnimator duration = view.animate().translationY((Math.min(i, 1) * this.mStackOffset) + this.mStackPosition.y).setDuration(300L);
        StackAnimationController$$ExternalSyntheticLambda2 stackAnimationController$$ExternalSyntheticLambda2 = new StackAnimationController$$ExternalSyntheticLambda2(1);
        stackAnimationController$$ExternalSyntheticLambda2.f$0 = view;
        stackAnimationController$$ExternalSyntheticLambda2.f$1 = bubbleStackView$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        view.setTag(R.id.reorder_animator_tag, duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda2));
    }

    public final void notifyFloatingCoordinatorStackAnimatingTo(float f, float f2) {
        AnonymousClass1 anonymousClass1 = this.mStackFloatingContent;
        Rect floatingBoundsOnScreen = anonymousClass1.getFloatingBoundsOnScreen();
        floatingBoundsOnScreen.offsetTo((int) f, (int) f2);
        this.mAnimatingToBounds = floatingBoundsOnScreen;
        this.mFloatingContentCoordinator.onContentMoved(anonymousClass1);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout) {
        Resources resources = physicsAnimationLayout.getResources();
        BubblePositioner bubblePositioner = this.mPositioner;
        this.mStackOffset = bubblePositioner.mStackOffset;
        this.mSwapAnimationOffset = resources.getDimensionPixelSize(R.dimen.bubble_swap_animation_offset);
        this.mMaxBubbles = resources.getInteger(R.integer.bubbles_max_rendered);
        this.mElevation = resources.getDimensionPixelSize(R.dimen.bubble_elevation);
        this.mBubbleSize = bubblePositioner.mBubbleSize;
        this.mBubblePaddingTop = bubblePositioner.mBubblePaddingTop;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildAdded(View view, int i) {
        if (isStackStuckToTarget()) {
            return;
        }
        if (this.mBubbleCountSupplier.f$0.getBubbleCount() == 1) {
            this.mLayout.setVisibility(4);
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            StackAnimationController$$ExternalSyntheticLambda0 stackAnimationController$$ExternalSyntheticLambda0 = new StackAnimationController$$ExternalSyntheticLambda0(0);
            stackAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimationLayout.post(stackAnimationController$$ExternalSyntheticLambda0);
            return;
        }
        if (this.mStackMovedToStartPosition && this.mLayout.indexOfChild(view) == 0) {
            animateInBubble(view, i);
            return;
        }
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildRemoved(View view, PhysicsAnimationLayout$$ExternalSyntheticLambda0 physicsAnimationLayout$$ExternalSyntheticLambda0) {
        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(view);
        companion.spring(DynamicAnimation.ALPHA, 0.0f);
        PhysicsAnimator.SpringConfig springConfig = this.mAnimateOutSpringConfig;
        companion.spring(DynamicAnimation.SCALE_X, 0.0f, 0.0f, springConfig);
        companion.spring(DynamicAnimation.SCALE_Y, 0.0f, 0.0f, springConfig);
        companion.withEndActions(physicsAnimationLayout$$ExternalSyntheticLambda0, this.mOnBubbleAnimatedOutAction);
        companion.start();
        if (this.mBubbleCountSupplier.f$0.getBubbleCount() <= 0) {
            BubblePositioner bubblePositioner = this.mPositioner;
            bubblePositioner.setRestingPosition(bubblePositioner.getRestingPosition());
        } else {
            PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = animationForChild(this.mLayout.getChildAt(0));
            physicsPropertyAnimatorAnimationForChild.mPathAnimator = null;
            physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.TRANSLATION_X, this.mStackPosition.x, new Runnable[0]);
            physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
        }
    }

    public final void setStackPosition(PointF pointF) {
        Log.d("Bubbs.StackCtrl", String.format("Setting position to (%f, %f).", Float.valueOf(pointF.x), Float.valueOf(pointF.y)));
        this.mStackPosition.set(pointF.x, pointF.y);
        this.mPositioner.setRestingPosition(this.mStackPosition);
        if (isActiveController()) {
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            physicsAnimationLayout.cancelAllAnimationsOfProperties(anonymousClass1, anonymousClass12);
            cancelStackPositionAnimation(anonymousClass1);
            cancelStackPositionAnimation(anonymousClass12);
            this.mLayout.mEndActionForProperty.remove(anonymousClass1);
            this.mLayout.mEndActionForProperty.remove(anonymousClass12);
            float offsetForChainedPropertyAnimation = getOffsetForChainedPropertyAnimation(anonymousClass1, 0);
            float offsetForChainedPropertyAnimation2 = getOffsetForChainedPropertyAnimation(anonymousClass12, 0);
            for (int i = 0; i < this.mLayout.getChildCount(); i++) {
                float fMin = Math.min(i, 1);
                this.mLayout.getChildAt(i).setTranslationX((fMin * offsetForChainedPropertyAnimation) + pointF.x);
                this.mLayout.getChildAt(i).setTranslationY((fMin * offsetForChainedPropertyAnimation2) + pointF.y);
            }
        }
    }

    public final void springFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, SpringForce springForce, float f, float f2, Runnable... runnableArr) {
        if (this.mLayout.getChildCount() == 0 || !isActiveController()) {
            return;
        }
        Log.d("Bubbs.StackCtrl", String.format("Springing %s to final position %f.", PhysicsAnimationLayout.getReadablePropertyName(viewProperty), Float.valueOf(f2)));
        boolean z = this.mSpringToTouchOnNextMotionEvent;
        SpringAnimation springAnimation = new SpringAnimation(this, new StackPositionProperty(viewProperty));
        springAnimation.mSpring = springForce;
        StackAnimationController$$ExternalSyntheticLambda1 stackAnimationController$$ExternalSyntheticLambda1 = new StackAnimationController$$ExternalSyntheticLambda1();
        stackAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        stackAnimationController$$ExternalSyntheticLambda1.f$1 = z;
        stackAnimationController$$ExternalSyntheticLambda1.f$2 = runnableArr;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(stackAnimationController$$ExternalSyntheticLambda1);
        springAnimation.mVelocity = f;
        cancelStackPositionAnimation(viewProperty);
        this.mStackPositionAnimations.put(viewProperty, springAnimation);
        springAnimation.animateToFinalPosition(f2);
    }

    public final void springStack(float f, float f2, float f3) {
        notifyFloatingCoordinatorStackAnimatingTo(f, f2);
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(f3);
        springForce.setDampingRatio(0.85f);
        springFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_X, springForce, 0.0f, f, new Runnable[0]);
        SpringForce springForce2 = new SpringForce();
        springForce2.setStiffness(f3);
        springForce2.setDampingRatio(0.85f);
        springFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_Y, springForce2, 0.0f, f2, new Runnable[0]);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildReordered() {
    }
}
