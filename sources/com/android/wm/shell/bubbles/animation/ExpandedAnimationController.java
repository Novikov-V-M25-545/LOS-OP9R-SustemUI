package com.android.wm.shell.bubbles.animation;

import android.graphics.PointF;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda0;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.google.android.collect.Sets;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedAnimationController extends PhysicsAnimationLayout.PhysicsAnimationController {
    public BubbleStackView$$ExternalSyntheticLambda0 mAfterCollapse;
    public Runnable mAfterExpand;
    public PhysicsAnimator.SpringConfig mAnimateOutSpringConfig;
    public boolean mAnimatingCollapse;
    public boolean mAnimatingExpand;
    public boolean mBubbleDraggedOutEnough;
    public float mBubbleSizePx;
    public BubbleStackView mBubbleStackView;
    public PointF mCollapsePoint;
    public boolean mFadeBubblesDuringCollapse;
    public AnonymousClass1 mMagnetizedBubbleDraggingOut;
    public BubbleStackView$$ExternalSyntheticLambda0 mOnBubbleAnimatedOutAction;
    public BubblePositioner mPositioner;
    public boolean mPreparingToCollapse;
    public boolean mSpringToTouchOnNextMotionEvent;
    public boolean mSpringingBubbleToTouch;
    public float mStackOffsetPx;

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final Set getAnimatedProperties() {
        return Sets.newHashSet(new DynamicAnimation.ViewProperty[]{DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y, DynamicAnimation.TRANSLATION_Z, DynamicAnimation.SCALE_X, DynamicAnimation.SCALE_Y, DynamicAnimation.ALPHA});
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i) {
        return -1;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i) {
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.dynamicanimation.animation.SpringForce getSpringForce(android.view.View r1) {
        /*
            r0 = this;
            boolean r0 = r1 instanceof com.android.wm.shell.bubbles.BadgedImageView
            if (r0 == 0) goto L1a
            com.android.wm.shell.bubbles.BadgedImageView r1 = (com.android.wm.shell.bubbles.BadgedImageView) r1
            com.android.wm.shell.bubbles.BubbleViewProvider r0 = r1.mBubble
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getKey()
            goto L10
        Lf:
            r0 = 0
        L10:
            java.lang.String r1 = "Overflow"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            androidx.dynamicanimation.animation.SpringForce r1 = new androidx.dynamicanimation.animation.SpringForce
            r1.<init>()
            if (r0 == 0) goto L26
            r0 = 1063675494(0x3f666666, float:0.9)
            goto L29
        L26:
            r0 = 1059481190(0x3f266666, float:0.65)
        L29:
            r1.setDampingRatio(r0)
            r0 = 1128792064(0x43480000, float:200.0)
            r1.setStiffness(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.animation.ExpandedAnimationController.getSpringForce(android.view.View):androidx.dynamicanimation.animation.SpringForce");
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout) {
        updateResources();
        this.mLayout.setVisibility(0);
        animationsForChildrenFromIndex(false, new ExpandedAnimationController$$ExternalSyntheticLambda0()).startAll(new Runnable[0]);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildAdded(View view, int i) {
        BubblePositioner bubblePositioner = this.mPositioner;
        if (this.mAnimatingExpand) {
            startOrUpdatePathAnimation(true);
            return;
        }
        if (this.mAnimatingCollapse) {
            startOrUpdatePathAnimation(false);
            return;
        }
        boolean zIsStackOnLeft = bubblePositioner.isStackOnLeft(this.mCollapsePoint);
        PointF expandedBubbleXY = bubblePositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
        if (bubblePositioner.showBubblesVertically()) {
            view.setTranslationY(expandedBubbleXY.y);
        } else {
            view.setTranslationX(expandedBubbleXY.x);
        }
        if (this.mPreparingToCollapse) {
            return;
        }
        if (bubblePositioner.showBubblesVertically()) {
            float f = zIsStackOnLeft ? expandedBubbleXY.x - (this.mBubbleSizePx * 4.0f) : expandedBubbleXY.x + (this.mBubbleSizePx * 4.0f);
            PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = animationForChild(view);
            Map map = physicsPropertyAnimatorAnimationForChild.mInitialPropertyValues;
            Float fValueOf = Float.valueOf(f);
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            map.put(anonymousClass1, fValueOf);
            physicsPropertyAnimatorAnimationForChild.mPathAnimator = null;
            physicsPropertyAnimatorAnimationForChild.property(anonymousClass1, expandedBubbleXY.x, new Runnable[0]);
            physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
        } else {
            float f2 = expandedBubbleXY.y - (this.mBubbleSizePx * 4.0f);
            PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild2 = animationForChild(view);
            physicsPropertyAnimatorAnimationForChild2.mInitialPropertyValues.put(DynamicAnimation.TRANSLATION_Y, Float.valueOf(f2));
            physicsPropertyAnimatorAnimationForChild2.translationY(expandedBubbleXY.y, new Runnable[0]);
            physicsPropertyAnimatorAnimationForChild2.start(new Runnable[0]);
        }
        updateBubblePositions();
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildRemoved(View view, PhysicsAnimationLayout$$ExternalSyntheticLambda0 physicsAnimationLayout$$ExternalSyntheticLambda0) {
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = this.mOnBubbleAnimatedOutAction;
        PhysicsAnimator.SpringConfig springConfig = this.mAnimateOutSpringConfig;
        AnonymousClass1 anonymousClass1 = this.mMagnetizedBubbleDraggingOut;
        if (view.equals(anonymousClass1 == null ? null : (View) anonymousClass1.underlyingObject)) {
            this.mMagnetizedBubbleDraggingOut = null;
            physicsAnimationLayout$$ExternalSyntheticLambda0.run();
            bubbleStackView$$ExternalSyntheticLambda0.run();
        } else {
            PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(view);
            companion.spring(DynamicAnimation.ALPHA, 0.0f);
            companion.spring(DynamicAnimation.SCALE_X, 0.0f, 0.0f, springConfig);
            companion.spring(DynamicAnimation.SCALE_Y, 0.0f, 0.0f, springConfig);
            companion.withEndActions(physicsAnimationLayout$$ExternalSyntheticLambda0, bubbleStackView$$ExternalSyntheticLambda0);
            companion.start();
        }
        updateBubblePositions();
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public final void onChildReordered() {
        if (this.mPreparingToCollapse) {
            return;
        }
        if (this.mAnimatingCollapse) {
            startOrUpdatePathAnimation(false);
        } else {
            updateBubblePositions();
        }
    }

    public final void snapBubbleBack(View view, float f, float f2) {
        BubblePositioner bubblePositioner = this.mPositioner;
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout == null) {
            return;
        }
        int iIndexOfChild = physicsAnimationLayout.indexOfChild(view);
        PointF expandedBubbleXY = bubblePositioner.getExpandedBubbleXY(iIndexOfChild, this.mBubbleStackView.getState());
        float f3 = bubblePositioner.mMaxBubbles - iIndexOfChild;
        PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = animationForChild(this.mLayout.getChildAt(iIndexOfChild));
        float f4 = expandedBubbleXY.x;
        float f5 = expandedBubbleXY.y;
        physicsPropertyAnimatorAnimationForChild.mPositionEndActions = new Runnable[0];
        physicsPropertyAnimatorAnimationForChild.mPathAnimator = null;
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
        physicsPropertyAnimatorAnimationForChild.property(anonymousClass1, f4, new Runnable[0]);
        physicsPropertyAnimatorAnimationForChild.translationY(f5, new Runnable[0]);
        physicsPropertyAnimatorAnimationForChild.mPathAnimator = null;
        physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.TRANSLATION_Z, f3, new Runnable[0]);
        physicsPropertyAnimatorAnimationForChild.mPositionStartVelocities.put(anonymousClass1, Float.valueOf(f));
        physicsPropertyAnimatorAnimationForChild.mPositionStartVelocities.put(DynamicAnimation.TRANSLATION_Y, Float.valueOf(f2));
        physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
        this.mMagnetizedBubbleDraggingOut = null;
        updateBubblePositions();
    }

    public final void startOrUpdatePathAnimation(boolean z) {
        ExpandedAnimationController$$ExternalSyntheticLambda1 expandedAnimationController$$ExternalSyntheticLambda1;
        if (z) {
            expandedAnimationController$$ExternalSyntheticLambda1 = new ExpandedAnimationController$$ExternalSyntheticLambda1(0);
            expandedAnimationController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            expandedAnimationController$$ExternalSyntheticLambda1 = new ExpandedAnimationController$$ExternalSyntheticLambda1(1);
            expandedAnimationController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
        }
        boolean zShowBubblesVertically = this.mPositioner.showBubblesVertically();
        boolean z2 = this.mLayout.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
        boolean z3 = this.mFadeBubblesDuringCollapse;
        ExpandedAnimationController$$ExternalSyntheticLambda3 expandedAnimationController$$ExternalSyntheticLambda3 = new ExpandedAnimationController$$ExternalSyntheticLambda3();
        expandedAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        expandedAnimationController$$ExternalSyntheticLambda3.f$1 = z;
        expandedAnimationController$$ExternalSyntheticLambda3.f$2 = zShowBubblesVertically;
        expandedAnimationController$$ExternalSyntheticLambda3.f$3 = z2;
        VarHandle.storeStoreFence();
        animationsForChildrenFromIndex(z3, expandedAnimationController$$ExternalSyntheticLambda3).startAll(new Runnable[]{expandedAnimationController$$ExternalSyntheticLambda1});
    }

    public final void updateBubblePositions() {
        if (this.mAnimatingExpand || this.mAnimatingCollapse) {
            return;
        }
        for (int i = 0; i < this.mLayout.getChildCount(); i++) {
            View childAt = this.mLayout.getChildAt(i);
            AnonymousClass1 anonymousClass1 = this.mMagnetizedBubbleDraggingOut;
            if (childAt.equals(anonymousClass1 == null ? null : (View) anonymousClass1.underlyingObject)) {
                return;
            }
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
            PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild = animationForChild(childAt);
            physicsPropertyAnimatorAnimationForChild.mPathAnimator = null;
            physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.TRANSLATION_X, expandedBubbleXY.x, new Runnable[0]);
            physicsPropertyAnimatorAnimationForChild.translationY(expandedBubbleXY.y, new Runnable[0]);
            physicsPropertyAnimatorAnimationForChild.start(new Runnable[0]);
        }
    }

    public final void updateResources() {
        if (this.mLayout == null) {
            return;
        }
        this.mStackOffsetPx = r0.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_stack_offset);
        this.mBubbleSizePx = this.mPositioner.mBubbleSize;
    }
}
