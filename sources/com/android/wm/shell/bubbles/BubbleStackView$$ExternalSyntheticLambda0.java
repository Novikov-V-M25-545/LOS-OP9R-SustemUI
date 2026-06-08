package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TaskView taskView;
        TaskView taskView2;
        int i = this.$r8$classId;
        int i2 = 2;
        BubbleStackView bubbleStackView = this.f$0;
        switch (i) {
            case 0:
                bubbleStackView.showManageMenu(true);
                break;
            case 1:
                if (!bubbleStackView.mTemporarilyInvisible || bubbleStackView.mFlyout.getVisibility() == 0) {
                    bubbleStackView.mBubbleContainer.animate().translationX(0.0f).start();
                } else if (!bubbleStackView.mStackAnimationController.isStackOnLeftSide()) {
                    BubblePositioner bubblePositioner = bubbleStackView.mPositioner;
                    bubbleStackView.mBubbleContainer.animate().translationX(bubbleStackView.mBubbleSize - (bubblePositioner.mPositionRect.right - bubblePositioner.mScreenRect.right)).start();
                } else {
                    BubblePositioner bubblePositioner2 = bubbleStackView.mPositioner;
                    bubbleStackView.mBubbleContainer.animate().translationX(-(bubbleStackView.mBubbleSize + (bubblePositioner2.mPositionRect.left - bubblePositioner2.mScreenRect.left))).start();
                }
                break;
            case 2:
                if (bubbleStackView.mFlyout.getVisibility() != 0 && !bubbleStackView.mIsDraggingStack && !bubbleStackView.mIsExpansionAnimating && !bubbleStackView.mIsExpanded && !bubbleStackView.isStackEduVisible()) {
                    float f = bubbleStackView.mBubbleSize;
                    float f2 = f - (0.55f * f);
                    if (!bubbleStackView.mStackAnimationController.isStackOnLeftSide()) {
                        BubblePositioner bubblePositioner3 = bubbleStackView.mPositioner;
                        bubbleStackView.mBubbleContainer.animate().translationX(f2 - (bubblePositioner3.mPositionRect.right - bubblePositioner3.mScreenRect.right)).start();
                    } else {
                        BubblePositioner bubblePositioner4 = bubbleStackView.mPositioner;
                        bubbleStackView.mBubbleContainer.animate().translationX(-(f2 + (bubblePositioner4.mPositionRect.left - bubblePositioner4.mScreenRect.left))).start();
                    }
                    break;
                }
                break;
            case 3:
                if (bubbleStackView.getBubbleCount() == 0) {
                    bubbleStackView.mExpandedViewTemporarilyHidden = false;
                    BubbleController bubbleController = bubbleStackView.mManager.$controller;
                    if (!bubbleController.hasBubbles()) {
                        bubbleController.mBubbleViewCallback.updateVisibility(false);
                        bubbleController.removeFromWindowManagerMaybe();
                        break;
                    }
                }
                break;
            case 4:
                bubbleStackView.animateShadows();
                break;
            case 5:
                bubbleStackView.showManageMenu(true);
                break;
            case 6:
                bubbleStackView.mManageMenu.getChildAt(0).requestAccessibilityFocus();
                BubbleExpandedView expandedView = bubbleStackView.getExpandedView();
                if (expandedView != null && (taskView = expandedView.mTaskView) != null) {
                    taskView.onLocationChanged();
                    break;
                }
                break;
            case 7:
                bubbleStackView.mManageMenu.setVisibility(4);
                BubbleExpandedView expandedView2 = bubbleStackView.getExpandedView();
                if (expandedView2 != null && (taskView2 = expandedView2.mTaskView) != null) {
                    taskView2.onLocationChanged();
                    break;
                }
                break;
            case 8:
                bubbleStackView.getClass();
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(14);
                bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView;
                VarHandle.storeStoreFence();
                bubbleStackView.post(bubbleStackView$$ExternalSyntheticLambda0);
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(11);
                bubbleStackView$$ExternalSyntheticLambda02.f$0 = bubbleStackView;
                VarHandle.storeStoreFence();
                bubbleStackView.mAnimateInFlyout = bubbleStackView$$ExternalSyntheticLambda02;
                bubbleStackView.mFlyout.postDelayed(bubbleStackView$$ExternalSyntheticLambda02, 200L);
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                bubbleStackView.showManageMenu(true);
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                bubbleStackView.mFlyout.setVisibility(0);
                bubbleStackView.updateTemporarilyInvisibleAnimation(false);
                bubbleStackView.mFlyoutDragDeltaX = bubbleStackView.mStackAnimationController.isStackOnLeftSide() ? -bubbleStackView.mFlyout.getWidth() : bubbleStackView.mFlyout.getWidth();
                bubbleStackView.animateFlyoutCollapsed(0.0f, false);
                bubbleStackView.mFlyout.postDelayed(bubbleStackView.mHideFlyout, 5000L);
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                BubbleStackView.$r8$lambda$icWgOO4ej8lTU6OehLURc3qiEVE(bubbleStackView);
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                BubbleViewProvider bubbleViewProvider = bubbleStackView.mExpandedBubble;
                bubbleStackView.mIsExpansionAnimating = true;
                bubbleStackView.hideFlyoutImmediate();
                bubbleStackView.updateExpandedBubble();
                bubbleStackView.updateExpandedView();
                ManageEducationView manageEducationView = bubbleStackView.mManageEduView;
                if (manageEducationView != null) {
                    manageEducationView.hide();
                }
                bubbleStackView.updateBadges(true);
                bubbleStackView.mIsExpansionAnimating = false;
                bubbleStackView.updateExpandedView();
                bubbleStackView.requestUpdate();
                if (bubbleViewProvider != null) {
                    bubbleViewProvider.setTaskViewVisibility();
                }
                bubbleStackView.mExpandedViewAnimationController.reset();
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                if (!bubbleStackView.mIsExpanded) {
                    bubbleStackView.mIsBubbleSwitchAnimating = false;
                } else {
                    PhysicsAnimator.Companion.getInstance(bubbleStackView.mAnimatingOutSurfaceContainer).cancel();
                    bubbleStackView.mAnimatingOutSurfaceAlphaAnimator.reverse();
                    bubbleStackView.mExpandedViewAlphaAnimator.start();
                    BubbleViewProvider bubbleViewProvider2 = bubbleStackView.mExpandedBubble;
                    if (bubbleViewProvider2 != null && ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -2359996827066879853L, 0, String.valueOf(bubbleViewProvider2.getKey()));
                    }
                    if (bubbleStackView.mPositioner.showBubblesVertically()) {
                        float translationX = bubbleStackView.mStackAnimationController.isStackOnLeftSide() ? bubbleStackView.mAnimatingOutSurfaceContainer.getTranslationX() + (bubbleStackView.mBubbleSize * 2) : bubbleStackView.mAnimatingOutSurfaceContainer.getTranslationX();
                        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(bubbleStackView.mAnimatingOutSurfaceContainer);
                        companion.spring(DynamicAnimation.TRANSLATION_X, translationX, 0.0f, bubbleStackView.mTranslateSpringConfig);
                        companion.start();
                    } else {
                        PhysicsAnimator companion2 = PhysicsAnimator.Companion.getInstance(bubbleStackView.mAnimatingOutSurfaceContainer);
                        companion2.spring(DynamicAnimation.TRANSLATION_Y, bubbleStackView.mAnimatingOutSurfaceContainer.getTranslationY() - bubbleStackView.mBubbleSize, 0.0f, bubbleStackView.mTranslateSpringConfig);
                        companion2.start();
                    }
                    BubbleViewProvider bubbleViewProvider3 = bubbleStackView.mExpandedBubble;
                    PointF expandedBubbleXY = bubbleStackView.mPositioner.getExpandedBubbleXY(bubbleViewProvider3 != null && bubbleViewProvider3.getKey().equals("Overflow") ? bubbleStackView.mBubbleContainer.getChildCount() - 1 : Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).indexOf(bubbleStackView.mExpandedBubble), bubbleStackView.getState());
                    bubbleStackView.mExpandedViewContainer.setAlpha(1.0f);
                    bubbleStackView.mExpandedViewContainer.setVisibility(0);
                    if (bubbleStackView.mPositioner.showBubblesVertically()) {
                        float f3 = expandedBubbleXY.y;
                        float f4 = bubbleStackView.mBubbleSize;
                        bubbleStackView.mExpandedViewContainerMatrix.setScale(0.9f, 0.9f, bubbleStackView.mStackOnLeftOrWillBe ? expandedBubbleXY.x + f4 + bubbleStackView.mExpandedViewPadding : expandedBubbleXY.x - bubbleStackView.mExpandedViewPadding, (f4 / 2.0f) + f3);
                    } else {
                        AnimatableScaleMatrix animatableScaleMatrix = bubbleStackView.mExpandedViewContainerMatrix;
                        float f5 = expandedBubbleXY.x;
                        float f6 = bubbleStackView.mBubbleSize;
                        animatableScaleMatrix.setScale(0.9f, 0.9f, (f6 / 2.0f) + f5, expandedBubbleXY.y + f6 + bubbleStackView.mExpandedViewPadding);
                    }
                    bubbleStackView.mExpandedViewContainer.setAnimationMatrix(bubbleStackView.mExpandedViewContainerMatrix);
                    ShellExecutor shellExecutor = bubbleStackView.mMainExecutor;
                    BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda03 = new BubbleStackView$$ExternalSyntheticLambda0(19);
                    bubbleStackView$$ExternalSyntheticLambda03.f$0 = bubbleStackView;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).executeDelayed(bubbleStackView$$ExternalSyntheticLambda03, 25L);
                }
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                bubbleStackView.getClass();
                break;
            case 16:
                bubbleStackView.mExpandedViewContainer.setAnimationMatrix(null);
                bubbleStackView.mIsExpansionAnimating = false;
                bubbleStackView.updateExpandedView();
                bubbleStackView.requestUpdate();
                BubbleExpandedView expandedView3 = bubbleStackView.getExpandedView();
                if (expandedView3 != null) {
                    expandedView3.setSurfaceZOrderedOnTop(false);
                }
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                Runnable runnable = bubbleStackView.mAfterTransitionRunnable;
                if (runnable != null) {
                    runnable.run();
                    bubbleStackView.mAfterTransitionRunnable = null;
                }
                break;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                bubbleStackView.mBubbleContainer.setActiveController(bubbleStackView.mStackAnimationController);
                bubbleStackView.updateOverflowVisibility();
                bubbleStackView.animateShadows();
                break;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                if (!bubbleStackView.mIsExpanded) {
                    bubbleStackView.mIsBubbleSwitchAnimating = false;
                } else {
                    PhysicsAnimator.Companion.getInstance(bubbleStackView.mExpandedViewContainerMatrix).cancel();
                    PhysicsAnimator companion3 = PhysicsAnimator.Companion.getInstance(bubbleStackView.mExpandedViewContainerMatrix);
                    companion3.spring(AnimatableScaleMatrix.SCALE_X, 499.99997f, 0.0f, bubbleStackView.mScaleInSpringConfig);
                    companion3.spring(AnimatableScaleMatrix.SCALE_Y, 499.99997f, 0.0f, bubbleStackView.mScaleInSpringConfig);
                    BubbleStackView$$ExternalSyntheticLambda38 bubbleStackView$$ExternalSyntheticLambda38 = new BubbleStackView$$ExternalSyntheticLambda38(i2);
                    bubbleStackView$$ExternalSyntheticLambda38.f$0 = bubbleStackView;
                    VarHandle.storeStoreFence();
                    companion3.updateListeners.add(bubbleStackView$$ExternalSyntheticLambda38);
                    BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda04 = new BubbleStackView$$ExternalSyntheticLambda0(20);
                    bubbleStackView$$ExternalSyntheticLambda04.f$0 = bubbleStackView;
                    VarHandle.storeStoreFence();
                    companion3.withEndActions(bubbleStackView$$ExternalSyntheticLambda04);
                    BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda05 = new BubbleStackView$$ExternalSyntheticLambda0(21);
                    bubbleStackView$$ExternalSyntheticLambda05.f$0 = bubbleStackView;
                    VarHandle.storeStoreFence();
                    companion3.withEndOrCancelActions(bubbleStackView$$ExternalSyntheticLambda05);
                    companion3.start();
                }
                break;
            case 20:
                bubbleStackView.mExpandedViewTemporarilyHidden = false;
                bubbleStackView.mIsBubbleSwitchAnimating = false;
                bubbleStackView.mExpandedViewContainer.setAnimationMatrix(null);
                BubbleExpandedView expandedView4 = bubbleStackView.getExpandedView();
                if (expandedView4 != null) {
                    expandedView4.setSurfaceZOrderedOnTop(false);
                    expandedView4.setAnimating(false);
                }
                break;
            case 21:
                Runnable runnable2 = bubbleStackView.mAfterTransitionRunnable;
                if (runnable2 != null) {
                    runnable2.run();
                    bubbleStackView.mAfterTransitionRunnable = null;
                }
                break;
            default:
                bubbleStackView.animateFlyoutCollapsed(0.0f, true);
                break;
        }
    }
}
