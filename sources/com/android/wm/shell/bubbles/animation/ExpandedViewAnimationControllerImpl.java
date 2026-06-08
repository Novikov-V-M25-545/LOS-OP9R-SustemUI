package com.android.wm.shell.bubbles.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.view.animation.Interpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.bubbles.BubbleExpandedView;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedViewAnimationControllerImpl {
    public static final AnonymousClass1 COLLAPSE_HEIGHT_PROPERTY = new AnonymousClass1();
    public SpringAnimation mBackToExpandedAnimation;
    public ObjectAnimator mBottomClipAnim;
    public AnimatorSet mCollapseAnimation;
    public float mCollapsedAmount;
    public int mDraggedAmount;
    public BubbleExpandedView mExpandedView;
    public FlingAnimationUtils mFlingAnimationUtils;
    public int mMinFlingVelocity;
    public boolean mNotifiedAboutThreshold;
    public BubblePositioner mPositioner;
    public float mSwipeDownVelocity;
    public float mSwipeUpVelocity;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((ExpandedViewAnimationControllerImpl) obj).mCollapsedAmount;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            ((ExpandedViewAnimationControllerImpl) obj).setCollapsedAmount(f);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends OneTimeEndListener {
        public /* synthetic */ ExpandedViewAnimationControllerImpl this$0;
        public /* synthetic */ BubbleExpandedView val$expandedView;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            dynamicAnimation.removeEndListener(this);
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = this.this$0;
            expandedViewAnimationControllerImpl.mNotifiedAboutThreshold = false;
            expandedViewAnimationControllerImpl.mBackToExpandedAnimation = null;
            this.val$expandedView.setAnimating(false);
        }
    }

    public final void animateBackToExpanded() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 1719283693982530888L, 0, null);
        }
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView == null) {
            return;
        }
        bubbleExpandedView.mIsAnimating = true;
        SpringAnimation springAnimation = new SpringAnimation(this, COLLAPSE_HEIGHT_PROPERTY);
        this.mBackToExpandedAnimation = springAnimation;
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(200.0f);
        springForce.setDampingRatio(0.75f);
        springAnimation.mSpring = springForce;
        SpringAnimation springAnimation2 = this.mBackToExpandedAnimation;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$expandedView = bubbleExpandedView;
        VarHandle.storeStoreFence();
        springAnimation2.addEndListener(anonymousClass2);
        SpringAnimation springAnimation3 = this.mBackToExpandedAnimation;
        springAnimation3.mValue = this.mCollapsedAmount;
        springAnimation3.mStartValueIsSet = true;
        springAnimation3.animateToFinalPosition(0.0f);
    }

    public final void animateForImeVisibilityChange(boolean z) {
        int i;
        if (this.mExpandedView != null) {
            ObjectAnimator objectAnimator = this.mBottomClipAnim;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            int iMax = 0;
            if (z) {
                BubbleExpandedView bubbleExpandedView = this.mExpandedView;
                bubbleExpandedView.getClass();
                Rect rect = new Rect();
                if (bubbleExpandedView.mIsOverflow) {
                    bubbleExpandedView.mOverflowView.getBoundsOnScreen(rect);
                }
                TaskView taskView = bubbleExpandedView.mTaskView;
                if (taskView != null) {
                    taskView.getBoundsOnScreen(rect);
                }
                int i2 = rect.bottom;
                BubblePositioner bubblePositioner = this.mPositioner;
                boolean z2 = bubblePositioner.mImeVisible;
                if (z2) {
                    i = (bubblePositioner.mScreenRect.bottom - (z2 ? bubblePositioner.mImeHeight : 0)) - bubblePositioner.mInsets.bottom;
                } else {
                    i = 0;
                }
                iMax = Math.max(i2 - i, 0);
            }
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.mExpandedView, BubbleExpandedView.BOTTOM_CLIP_PROPERTY, iMax);
            this.mBottomClipAnim = objectAnimatorOfInt;
            objectAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ExpandedViewAnimationControllerImpl.this.mBottomClipAnim = null;
                }
            });
            this.mBottomClipAnim.start();
        }
    }

    public AnimatorSet createCollapseAnimation(BubbleExpandedView bubbleExpandedView, final Runnable runnable, final Runnable runnable2) {
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) this.mCollapsedAmount, bubbleExpandedView.getContentHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.EMPHASIZED_ACCELERATE);
        valueAnimatorOfInt.setDuration(250L);
        ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 = new ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1();
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1);
        arrayList.add(valueAnimatorOfInt);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.MANAGE_BUTTON_ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(78L);
        Interpolator interpolator = Interpolators.LINEAR;
        objectAnimatorOfFloat.setInterpolator(interpolator);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.CONTENT_ALPHA, 0.0f);
        objectAnimatorOfFloat2.setDuration(78L);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setStartDelay(93L);
        final boolean[] zArr = {false};
        ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda0 expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0 = new ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda0();
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0.f$0 = zArr;
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat2.addUpdateListener(expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.BACKGROUND_ALPHA, 0.0f);
        objectAnimatorOfFloat3.setDuration(78L);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        objectAnimatorOfFloat3.setStartDelay(172L);
        arrayList.add(objectAnimatorOfFloat3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                runnable.run();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                runnable2.run();
            }
        });
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public final void reset() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 6527960190166384277L, 0, null);
        }
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView == null) {
            return;
        }
        bubbleExpandedView.setAnimating(false);
        AnimatorSet animatorSet = this.mCollapseAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SpringAnimation springAnimation = this.mBackToExpandedAnimation;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        this.mExpandedView.setContentAlpha(1.0f);
        this.mExpandedView.setBackgroundAlpha(1.0f);
        this.mExpandedView.mManageButton.setAlpha(1.0f);
        setCollapsedAmount(0.0f);
        BubbleExpandedView bubbleExpandedView2 = this.mExpandedView;
        bubbleExpandedView2.mBottomClip = 0;
        bubbleExpandedView2.onContainerClipUpdate();
        this.mExpandedView.movePointerBy(0.0f);
        this.mCollapsedAmount = 0.0f;
        this.mDraggedAmount = 0;
        this.mSwipeUpVelocity = 0.0f;
        this.mSwipeDownVelocity = 0.0f;
        this.mNotifiedAboutThreshold = false;
    }

    public final void setCollapsedAmount(float f) {
        ShapeDrawable shapeDrawable;
        float f2 = this.mCollapsedAmount;
        if (f2 != f) {
            this.mCollapsedAmount = f;
            BubbleExpandedView bubbleExpandedView = this.mExpandedView;
            if (bubbleExpandedView != null) {
                if (f2 == 0.0f) {
                    bubbleExpandedView.setSurfaceZOrderedOnTop(true);
                    this.mExpandedView.mIsAnimating = true;
                }
                BubbleExpandedView bubbleExpandedView2 = this.mExpandedView;
                bubbleExpandedView2.mTopClip = (int) this.mCollapsedAmount;
                bubbleExpandedView2.onContainerClipUpdate();
                BubbleExpandedView bubbleExpandedView3 = this.mExpandedView;
                float f3 = -this.mCollapsedAmount;
                bubbleExpandedView3.mExpandedViewContainer.setTranslationY(f3);
                if (f3 <= 0.0f && ((shapeDrawable = bubbleExpandedView3.mCurrentPointer) == bubbleExpandedView3.mLeftPointer || shapeDrawable == bubbleExpandedView3.mRightPointer)) {
                    float bottom = ((bubbleExpandedView3.mExpandedViewContainer.getBottom() - bubbleExpandedView3.mBottomClip) - bubbleExpandedView3.mCornerRadius) + f3;
                    float f4 = bubbleExpandedView3.mPointerPos.y + bubbleExpandedView3.mPointerHeight;
                    float f5 = f4 > bottom ? f4 - bottom : 0.0f;
                    if (bubbleExpandedView3.mCurrentPointer == bubbleExpandedView3.mLeftPointer) {
                        bubbleExpandedView3.movePointerBy(f5);
                    } else {
                        bubbleExpandedView3.movePointerBy(-f5);
                    }
                    bubbleExpandedView3.mPointerView.setVisibility(f5 > ((float) bubbleExpandedView3.mPointerWidth) ? 4 : 0);
                }
                this.mExpandedView.mManageButton.setTranslationY(-this.mCollapsedAmount);
                if (this.mCollapsedAmount == 0.0f) {
                    this.mExpandedView.setSurfaceZOrderedOnTop(false);
                    this.mExpandedView.setAnimating(false);
                }
            }
        }
    }
}
