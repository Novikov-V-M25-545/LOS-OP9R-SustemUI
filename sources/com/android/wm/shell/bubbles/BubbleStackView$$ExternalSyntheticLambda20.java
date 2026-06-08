package com.android.wm.shell.bubbles;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker$SessionEvent;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda20 implements Runnable {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleStackView bubbleStackView = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        int i = 1;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8723217789550772871L, 0, null);
        }
        if (!bubbleStackView.isAttachedToWindow()) {
            Log.w("Bubbles", "onImeHidden runnable running but we're not attached.");
        }
        bubbleStackView.mSysuiProxyProvider.mSysuiProxy.onStackExpandChanged(z);
        if (z2) {
            ((HandlerExecutor) bubbleStackView.mMainExecutor).removeCallbacks(bubbleStackView.mDelayedAnimation);
            bubbleStackView.mIsExpansionAnimating = false;
            bubbleStackView.mIsBubbleSwitchAnimating = false;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 813173073428952041L, 0, null);
            }
            if (bubbleStackView.isManageEduVisible()) {
                bubbleStackView.mManageEduView.hide();
            }
            bubbleStackView.mIsExpanded = false;
            bubbleStackView.mIsExpansionAnimating = true;
            if (!bubbleStackView.mRemovingLastBubbleWhileExpanded) {
                bubbleStackView.showScrim(false, null);
            }
            PhysicsAnimationLayout physicsAnimationLayout = bubbleStackView.mBubbleContainer;
            PhysicsAnimationLayout.PhysicsAnimationController physicsAnimationController = physicsAnimationLayout.mController;
            if (physicsAnimationController != null) {
                physicsAnimationLayout.cancelAllAnimationsOfProperties((DynamicAnimation.ViewProperty[]) physicsAnimationController.getAnimatedProperties().toArray(new DynamicAnimation.ViewProperty[0]));
            }
            PhysicsAnimator.Companion.getInstance(bubbleStackView.mAnimatingOutSurfaceContainer).cancel();
            bubbleStackView.mAnimatingOutSurfaceContainer.setScaleX(0.0f);
            bubbleStackView.mAnimatingOutSurfaceContainer.setScaleY(0.0f);
            bubbleStackView.mExpandedAnimationController.mPreparingToCollapse = true;
            StackAnimationController stackAnimationController = bubbleStackView.mStackAnimationController;
            PointF pointF = stackAnimationController.mStackPosition;
            boolean zIsFirstChildXLeftOfCenter = stackAnimationController.mLayout.isFirstChildXLeftOfCenter(pointF.x);
            RectF allowableStackPositionRegion = stackAnimationController.mPositioner.getAllowableStackPositionRegion(stackAnimationController.mBubbleCountSupplier.f$0.getBubbleCount());
            pointF.x = zIsFirstChildXLeftOfCenter ? allowableStackPositionRegion.left : allowableStackPositionRegion.right;
            bubbleStackView.updateOverflowDotVisibility(false);
            BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3 = new BubbleStackView$$ExternalSyntheticLambda3(1);
            bubbleStackView$$ExternalSyntheticLambda3.f$0 = bubbleStackView;
            bubbleStackView$$ExternalSyntheticLambda3.f$1 = pointF;
            VarHandle.storeStoreFence();
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(13);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView;
            VarHandle.storeStoreFence();
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = bubbleStackView.mExpandedViewAnimationController;
            int i2 = expandedViewAnimationControllerImpl.mMinFlingVelocity;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 327956261255593019L, 166, Double.valueOf(expandedViewAnimationControllerImpl.mSwipeUpVelocity), Long.valueOf(i2), Double.valueOf(pointF.x), Double.valueOf(pointF.y));
            }
            BubbleExpandedView bubbleExpandedView = expandedViewAnimationControllerImpl.mExpandedView;
            if (bubbleExpandedView != null) {
                bubbleExpandedView.mIsAnimating = true;
                AnimatorSet animatorSet = expandedViewAnimationControllerImpl.mCollapseAnimation;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                expandedViewAnimationControllerImpl.mCollapseAnimation = expandedViewAnimationControllerImpl.createCollapseAnimation(expandedViewAnimationControllerImpl.mExpandedView, bubbleStackView$$ExternalSyntheticLambda3, bubbleStackView$$ExternalSyntheticLambda0);
                if (expandedViewAnimationControllerImpl.mSwipeUpVelocity >= i2) {
                    int contentHeight = expandedViewAnimationControllerImpl.mExpandedView.getContentHeight();
                    ValueAnimator valueAnimator = new ValueAnimator();
                    FlingAnimationUtils flingAnimationUtils = expandedViewAnimationControllerImpl.mFlingAnimationUtils;
                    float f = expandedViewAnimationControllerImpl.mCollapsedAmount;
                    float f2 = contentHeight;
                    flingAnimationUtils.applyDismissing(valueAnimator, f, f2, expandedViewAnimationControllerImpl.mSwipeUpVelocity, f2 - f);
                    float duration = valueAnimator.getDuration() / 250.0f;
                    ArrayList<Animator> childAnimations = expandedViewAnimationControllerImpl.mCollapseAnimation.getChildAnimations();
                    int size = childAnimations.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Animator animator = childAnimations.get(i3);
                        i3++;
                        Animator animator2 = animator;
                        animator2.setStartDelay((long) (animator2.getStartDelay() * duration));
                        animator2.setDuration((long) (animator2.getDuration() * duration));
                    }
                    expandedViewAnimationControllerImpl.mCollapseAnimation.setInterpolator(valueAnimator.getInterpolator());
                }
                expandedViewAnimationControllerImpl.mCollapseAnimation.start();
            }
            BubbleExpandedView expandedView = bubbleStackView.getExpandedView();
            if (expandedView != null) {
                expandedView.setContentVisibility(false);
            }
            bubbleStackView.showManageMenu(false);
            bubbleStackView.logBubbleEvent(bubbleStackView.mExpandedBubble, 4);
            bubbleStackView.mSessionTracker.log(new BubbleSessionTracker$SessionEvent.Ended(false));
        } else {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                BubbleViewProvider bubbleViewProvider = bubbleStackView.mExpandedBubble;
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -394240243237309085L, 0, String.valueOf(bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null"));
            }
            ((HandlerExecutor) bubbleStackView.mMainExecutor).removeCallbacks(bubbleStackView.mDelayedAnimation);
            bubbleStackView.mIsExpansionAnimating = false;
            bubbleStackView.mIsBubbleSwitchAnimating = false;
            bubbleStackView.mIsExpanded = true;
            if (bubbleStackView.isStackEduVisible()) {
                bubbleStackView.mStackEduView.hide(true);
            }
            bubbleStackView.mIsExpansionAnimating = true;
            bubbleStackView.hideFlyoutImmediate();
            bubbleStackView.updateExpandedBubble();
            bubbleStackView.updateExpandedView();
            bubbleStackView.showScrim(true, null);
            bubbleStackView.updateBubbleShadows(bubbleStackView.mIsExpanded);
            bubbleStackView.mBubbleContainer.setActiveController(bubbleStackView.mExpandedAnimationController);
            bubbleStackView.updateOverflowVisibility();
            bubbleStackView.updateBadges(false);
            bubbleStackView.updatePointerPosition(false);
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(12);
            bubbleStackView$$ExternalSyntheticLambda02.f$0 = bubbleStackView;
            VarHandle.storeStoreFence();
            if (z3) {
                ExpandedAnimationController expandedAnimationController = bubbleStackView.mExpandedAnimationController;
                expandedAnimationController.mPreparingToCollapse = false;
                expandedAnimationController.mAnimatingCollapse = false;
                expandedAnimationController.mAnimatingExpand = true;
                expandedAnimationController.mAfterExpand = bubbleStackView$$ExternalSyntheticLambda02;
                expandedAnimationController.startOrUpdatePathAnimation(true);
            } else {
                ExpandedAnimationController expandedAnimationController2 = bubbleStackView.mExpandedAnimationController;
                for (int i4 = 0; i4 < expandedAnimationController2.mLayout.getChildCount(); i4++) {
                    View childAt = expandedAnimationController2.mLayout.getChildAt(i4);
                    PointF expandedBubbleXY = expandedAnimationController2.mPositioner.getExpandedBubbleXY(i4, expandedAnimationController2.mBubbleStackView.getState());
                    childAt.setTranslationX(expandedBubbleXY.x);
                    childAt.setTranslationY(expandedBubbleXY.y);
                }
                bubbleStackView$$ExternalSyntheticLambda02.run();
            }
            BubbleViewProvider bubbleViewProvider2 = bubbleStackView.mExpandedBubble;
            PointF expandedBubbleXY2 = bubbleStackView.mPositioner.getExpandedBubbleXY((bubbleViewProvider2 == null || !"Overflow".equals(bubbleViewProvider2.getKey())) ? bubbleStackView.getBubbleIndex(bubbleStackView.mExpandedBubble) : Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).size(), bubbleStackView.getState());
            BubblePositioner bubblePositioner = bubbleStackView.mPositioner;
            float expandedViewY = bubblePositioner.getExpandedViewY(bubbleStackView.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY2.y : expandedBubbleXY2.x);
            bubbleStackView.mExpandedViewContainer.setTranslationX(0.0f);
            bubbleStackView.mExpandedViewContainer.setTranslationY(expandedViewY);
            bubbleStackView.mExpandedViewContainer.setAlpha(1.0f);
            if (z3) {
                boolean zShowBubblesVertically = bubbleStackView.mPositioner.showBubblesVertically();
                float f3 = zShowBubblesVertically ? bubbleStackView.mStackAnimationController.mStackPosition.y : bubbleStackView.mStackAnimationController.mStackPosition.x;
                float f4 = zShowBubblesVertically ? expandedBubbleXY2.y : expandedBubbleXY2.x;
                long jAbs = bubbleStackView.getWidth() > 0 ? (long) (((Math.abs(f4 - f3) / bubbleStackView.getWidth()) * 30.0f) + 210.00002f) : 0L;
                if (zShowBubblesVertically) {
                    bubbleStackView.mExpandedViewContainerMatrix.setScale(0.9f, 0.9f, bubbleStackView.mStackOnLeftOrWillBe ? expandedBubbleXY2.x + bubbleStackView.mBubbleSize + bubbleStackView.mExpandedViewPadding : expandedBubbleXY2.x - bubbleStackView.mExpandedViewPadding, (bubbleStackView.mBubbleSize / 2.0f) + expandedBubbleXY2.y);
                } else {
                    AnimatableScaleMatrix animatableScaleMatrix = bubbleStackView.mExpandedViewContainerMatrix;
                    float f5 = expandedBubbleXY2.x;
                    float f6 = bubbleStackView.mBubbleSize;
                    animatableScaleMatrix.setScale(0.9f, 0.9f, (f6 / 2.0f) + f5, expandedBubbleXY2.y + f6 + bubbleStackView.mExpandedViewPadding);
                }
                bubbleStackView.mExpandedViewContainer.setAnimationMatrix(bubbleStackView.mExpandedViewContainerMatrix);
                BubbleExpandedView expandedView2 = bubbleStackView.getExpandedView();
                if (expandedView2 != null) {
                    expandedView2.setContentAlpha(0.0f);
                    expandedView2.setBackgroundAlpha(0.0f);
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7323766367734739256L, 0, String.valueOf(expandedView2.getBubbleKey()));
                    }
                    expandedView2.mIsAnimating = true;
                }
                BubbleStackView$$ExternalSyntheticLambda44 bubbleStackView$$ExternalSyntheticLambda44 = new BubbleStackView$$ExternalSyntheticLambda44();
                bubbleStackView$$ExternalSyntheticLambda44.f$0 = bubbleStackView;
                bubbleStackView$$ExternalSyntheticLambda44.f$1 = zShowBubblesVertically;
                bubbleStackView$$ExternalSyntheticLambda44.f$2 = f4;
                VarHandle.storeStoreFence();
                bubbleStackView.mDelayedAnimation = bubbleStackView$$ExternalSyntheticLambda44;
                ((HandlerExecutor) bubbleStackView.mMainExecutor).executeDelayed(bubbleStackView$$ExternalSyntheticLambda44, jAbs);
            } else {
                BubbleExpandedView expandedView3 = bubbleStackView.getExpandedView();
                if (expandedView3 != null) {
                    expandedView3.setContentAlpha(1.0f);
                    expandedView3.setBackgroundAlpha(1.0f);
                    bubbleStackView.mExpandedViewContainer.setVisibility(0);
                    bubbleStackView.mIsExpansionAnimating = false;
                    bubbleStackView.updateExpandedView();
                    bubbleStackView.requestUpdate();
                }
            }
            bubbleStackView.logBubbleEvent(bubbleStackView.mExpandedBubble, 3);
            bubbleStackView.logBubbleEvent(bubbleStackView.mExpandedBubble, 15);
            bubbleStackView.mSessionTracker.log(new BubbleSessionTracker$SessionEvent.Started(BubbleSessionTrackerImpl.getBubblePackageForLogging(bubbleStackView.mExpandedBubble), false));
            BubbleStackViewManager$Companion$fromBubbleController$1 bubbleStackViewManager$Companion$fromBubbleController$1 = bubbleStackView.mManager;
            BubbleStackView$$ExternalSyntheticLambda28 bubbleStackView$$ExternalSyntheticLambda28 = new BubbleStackView$$ExternalSyntheticLambda28();
            bubbleStackView$$ExternalSyntheticLambda28.f$0 = bubbleStackView;
            VarHandle.storeStoreFence();
            BubbleController bubbleController = bubbleStackViewManager$Companion$fromBubbleController$1.$controller;
            BubblesManager.AnonymousClass5 anonymousClass5 = bubbleController.mSysuiProxy;
            BubbleController$$ExternalSyntheticLambda6 bubbleController$$ExternalSyntheticLambda6 = new BubbleController$$ExternalSyntheticLambda6(i);
            bubbleController$$ExternalSyntheticLambda6.f$0 = bubbleController;
            bubbleController$$ExternalSyntheticLambda6.f$1 = bubbleStackView$$ExternalSyntheticLambda28;
            VarHandle.storeStoreFence();
            Executor executor = anonymousClass5.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda1 bubblesManager$5$$ExternalSyntheticLambda1 = new BubblesManager$5$$ExternalSyntheticLambda1(5);
            bubblesManager$5$$ExternalSyntheticLambda1.f$0 = anonymousClass5;
            bubblesManager$5$$ExternalSyntheticLambda1.f$1 = bubbleController$$ExternalSyntheticLambda6;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda1);
        }
        BubbleViewProvider bubbleViewProvider3 = bubbleStackView.mExpandedBubble;
        boolean z4 = bubbleStackView.mIsExpanded;
        BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = bubbleStackView.mExpandListener;
        if (bubbleController$$ExternalSyntheticLambda3 != null && bubbleViewProvider3 != null) {
            bubbleController$$ExternalSyntheticLambda3.onBubbleExpandChanged(bubbleViewProvider3.getKey(), z4);
        }
        BubbleViewProvider bubbleViewProvider4 = bubbleStackView.mExpandedBubble;
        boolean z5 = bubbleStackView.mIsExpanded;
        if (bubbleViewProvider4 instanceof Bubble) {
            Bubble bubble = (Bubble) bubbleViewProvider4;
            String str = bubble.mAppName;
            String string = bubble.mTitle;
            if (string == null) {
                string = bubbleStackView.getResources().getString(R.string.notification_bubble_title);
            }
            if (str != null && !string.equals(str)) {
                string = bubbleStackView.getResources().getString(R.string.bubble_content_description_single, string, str);
            }
            bubbleStackView.announceForAccessibility(bubbleStackView.getResources().getString(z5 ? R.string.bubble_accessibility_announce_expand : R.string.bubble_accessibility_announce_collapse, string));
        }
    }
}
