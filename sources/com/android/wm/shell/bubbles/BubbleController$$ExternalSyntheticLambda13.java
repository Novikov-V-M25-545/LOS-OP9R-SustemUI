package com.android.wm.shell.bubbles;

import android.view.View;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import com.android.wm.shell.taskview.TaskView;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda13 implements BiConsumer {
    public /* synthetic */ BubbleController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        BubbleController bubbleController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        printWriter.print(str);
        printWriter.println("BubbleController state:");
        printWriter.print(str);
        printWriter.println("  currentUserId= " + bubbleController.mCurrentUserId);
        printWriter.print(str);
        printWriter.println("  isStatusBarShade= " + bubbleController.mIsStatusBarShade);
        printWriter.print(str);
        printWriter.println("  isShowingAsBubbleBar= false");
        printWriter.print(str);
        printWriter.println("  launcherHasBubbleBar= " + bubbleController.mLauncherHasBubbleBar);
        printWriter.print(str);
        printWriter.println("  bubbleStateListenerSet= false");
        printWriter.print(str);
        StringBuilder sb = new StringBuilder("  stackViewSet= ");
        sb.append(bubbleController.mStackView != null);
        printWriter.println(sb.toString());
        printWriter.print(str);
        printWriter.println("  layerViewSet= false");
        printWriter.print(str);
        printWriter.println("  mBarToFloatingTransition= " + bubbleController.mBarToFloatingTransition);
        printWriter.print(str);
        printWriter.println("  mOnImeHidden= " + bubbleController.mOnImeHidden);
        printWriter.println();
        BubbleData bubbleData = bubbleController.mBubbleData;
        bubbleData.getClass();
        printWriter.println("BubbleData state:");
        printWriter.print("  selected: ");
        printWriter.println(bubbleData.getSelectedBubbleKey());
        printWriter.print("  expanded: ");
        printWriter.println(bubbleData.mExpanded);
        printWriter.print("Stack bubble count: ");
        printWriter.println(((ArrayList) bubbleData.mBubbles).size());
        Iterator it = bubbleData.mBubbles.iterator();
        while (it.hasNext()) {
            ((Bubble) it.next()).dump(printWriter);
        }
        printWriter.print("Overflow bubble count: ");
        printWriter.println(((ArrayList) bubbleData.mOverflowBubbles).size());
        Iterator it2 = bubbleData.mOverflowBubbles.iterator();
        while (it2.hasNext()) {
            ((Bubble) it2.next()).dump(printWriter);
        }
        printWriter.print("SummaryKeys: ");
        printWriter.println(bubbleData.mSuppressedGroupKeys.size());
        Iterator it3 = bubbleData.mSuppressedGroupKeys.keySet().iterator();
        while (it3.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "     suppressing: ", (String) it3.next());
        }
        printWriter.println();
        BubbleStackView bubbleStackView = bubbleController.mStackView;
        if (bubbleStackView != null) {
            printWriter.println("Stack view state:");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < bubbleStackView.getBubbleCount(); i++) {
                View childAt = bubbleStackView.mBubbleContainer.getChildAt(i);
                if (childAt instanceof BadgedImageView) {
                    BubbleViewProvider bubbleViewProvider = ((BadgedImageView) childAt).mBubble;
                    arrayList.add(bubbleStackView.mBubbleData.getBubbleInStackWithKey(bubbleViewProvider != null ? bubbleViewProvider.getKey() : null));
                }
            }
            BubbleViewProvider expandedBubble = bubbleStackView.getExpandedBubble();
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Bubble bubble = (Bubble) arrayList.get(i2);
                if (bubble == null) {
                    sb2.append("   <null> !!!!!");
                } else {
                    String str2 = (expandedBubble == null || "Overflow".equals(expandedBubble.getKey()) || bubble != expandedBubble) ? "  " : "=>";
                    BadgedImageView badgedImageView = bubble.mIconView;
                    if (badgedImageView != null) {
                        sb2.append(String.format("%s Bubble{act=%12d, showInShade=%d, key=%s, vis=%d, alpha=%f}", str2, Long.valueOf(bubble.getLastActivity()), Integer.valueOf(bubble.showInShade() ? 1 : 0), bubble.mKey, Integer.valueOf(badgedImageView.getVisibility()), Float.valueOf(badgedImageView.getAlpha())));
                    } else {
                        sb2.append(String.format("%s Bubble{act=%12d, showInShade=%d, key=%s, icon=null}", str2, Long.valueOf(bubble.getLastActivity()), Integer.valueOf(bubble.showInShade() ? 1 : 0), bubble.mKey));
                    }
                }
                if (i2 != arrayList.size() - 1) {
                    sb2.append("\n");
                }
            }
            String string = sb2.toString();
            printWriter.println("  bubbles on screen:       ");
            printWriter.println(string);
            printWriter.print("  gestureInProgress:       ");
            printWriter.println(bubbleStackView.mIsGestureInProgress);
            printWriter.print("  showingDismiss:          ");
            printWriter.println(bubbleStackView.mDismissView.isShowing);
            printWriter.print("  isExpansionAnimating:    ");
            printWriter.println(bubbleStackView.mIsExpansionAnimating);
            printWriter.print("  expandedContainerVis:    ");
            printWriter.println(bubbleStackView.mExpandedViewContainer.getVisibility());
            printWriter.print("  expandedContainerAlpha:  ");
            printWriter.println(bubbleStackView.mExpandedViewContainer.getAlpha());
            printWriter.print("  expandedContainerMatrix: ");
            printWriter.println(bubbleStackView.mExpandedViewContainer.getAnimationMatrix());
            printWriter.print("  stack visibility :       ");
            printWriter.println(bubbleStackView.getVisibility());
            printWriter.print("  temporarilyInvisible:    ");
            printWriter.println(bubbleStackView.mTemporarilyInvisible);
            printWriter.print("  expandedViewTemporarilyHidden: ");
            printWriter.println(bubbleStackView.mExpandedViewTemporarilyHidden);
            printWriter.print("  imeVisible:              ");
            printWriter.println(bubbleStackView.mIsImeVisible);
            StackAnimationController stackAnimationController = bubbleStackView.mStackAnimationController;
            stackAnimationController.getClass();
            printWriter.println("StackAnimationController state:");
            printWriter.print("  isActive:             ");
            printWriter.println(stackAnimationController.isActiveController());
            printWriter.print("  restingStackPos:      ");
            printWriter.println(stackAnimationController.mPositioner.getRestingPosition().toString());
            printWriter.print("  currentStackPos:      ");
            printWriter.println(stackAnimationController.mStackPosition.toString());
            printWriter.print("  isMovingFromFlinging: ");
            printWriter.println(stackAnimationController.mIsMovingFromFlinging);
            printWriter.print("  withinDismiss:        ");
            printWriter.println(stackAnimationController.isStackStuckToTarget());
            printWriter.print("  firstBubbleSpringing: ");
            printWriter.println(stackAnimationController.mFirstBubbleSpringingToTouch);
            ExpandedAnimationController expandedAnimationController = bubbleStackView.mExpandedAnimationController;
            expandedAnimationController.getClass();
            printWriter.println("ExpandedAnimationController state:");
            printWriter.print("  isActive:          ");
            printWriter.println(expandedAnimationController.isActiveController());
            printWriter.print("  animatingExpand:   ");
            printWriter.println(expandedAnimationController.mAnimatingExpand);
            printWriter.print("  animatingCollapse: ");
            printWriter.println(expandedAnimationController.mAnimatingCollapse);
            printWriter.print("  springingBubble:   ");
            printWriter.println(expandedAnimationController.mSpringingBubbleToTouch);
            ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = bubbleStackView.mExpandedViewAnimationController;
            expandedViewAnimationControllerImpl.getClass();
            printWriter.println("ExpandedViewAnimationController:");
            printWriter.print("  expandedView: ");
            printWriter.println(expandedViewAnimationControllerImpl.mExpandedView);
            printWriter.print("  collapsedAmount: ");
            printWriter.println(expandedViewAnimationControllerImpl.mCollapsedAmount);
            printWriter.print("  notifiedAboutThreshold: ");
            printWriter.println(expandedViewAnimationControllerImpl.mNotifiedAboutThreshold);
            if (expandedViewAnimationControllerImpl.mCollapseAnimation != null) {
                printWriter.print("  collapseAnimation running: ");
                printWriter.println(expandedViewAnimationControllerImpl.mCollapseAnimation.isRunning());
            } else {
                printWriter.println("  collapseAnimation=null");
            }
            if (expandedViewAnimationControllerImpl.mBackToExpandedAnimation != null) {
                printWriter.print("  backToExpandedAnimation running: ");
                printWriter.println(expandedViewAnimationControllerImpl.mBackToExpandedAnimation.mRunning);
            } else {
                printWriter.println("  backToExpandedAnimation=null");
            }
            if (expandedViewAnimationControllerImpl.mBottomClipAnim != null) {
                printWriter.print("  bottomClipAnim running: ");
                printWriter.println(expandedViewAnimationControllerImpl.mBottomClipAnim.isRunning());
            } else {
                printWriter.println("  bottomClipAnim=null");
            }
            if (bubbleStackView.mExpandedBubble != null) {
                StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "Expanded bubble state:", "  expandedBubbleKey: ");
                sbM.append(bubbleStackView.mExpandedBubble.getKey());
                printWriter.println(sbM.toString());
                BubbleExpandedView expandedView = bubbleStackView.getExpandedView();
                if (expandedView != null) {
                    printWriter.println("  expandedViewVis:    " + expandedView.getVisibility());
                    printWriter.println("  expandedViewAlpha:  " + expandedView.getAlpha());
                    printWriter.println("  expandedViewTaskId: " + expandedView.mTaskId);
                    TaskView taskView = expandedView.mTaskView;
                    if (taskView != null) {
                        printWriter.println("  activityViewVis:    " + taskView.getVisibility());
                        printWriter.println("  activityViewAlpha:  " + taskView.getAlpha());
                    } else {
                        printWriter.println("  activityView is null");
                    }
                } else {
                    printWriter.println("Expanded bubble view state: expanded bubble view is null");
                }
            } else {
                printWriter.println("Expanded bubble state: expanded bubble is null");
            }
        }
        printWriter.println();
        BubbleController.BubblesImpl.CachedState cachedState = bubbleController.mImpl.mCachedState;
        synchronized (cachedState) {
            try {
                printWriter.println("BubbleImpl.CachedState state:");
                printWriter.println("mIsStackExpanded: " + cachedState.mIsStackExpanded);
                printWriter.println("mSelectedBubbleKey: " + cachedState.mSelectedBubbleKey);
                printWriter.println("mSuppressedBubbleKeys: " + cachedState.mSuppressedBubbleKeys.size());
                Iterator it4 = cachedState.mSuppressedBubbleKeys.iterator();
                while (it4.hasNext()) {
                    printWriter.println("   suppressing: " + ((String) it4.next()));
                }
                printWriter.print("mSuppressedGroupToNotifKeys: ");
                printWriter.println(cachedState.mSuppressedGroupToNotifKeys.size());
                Iterator it5 = cachedState.mSuppressedGroupToNotifKeys.keySet().iterator();
                while (it5.hasNext()) {
                    printWriter.println("   suppressing: " + ((String) it5.next()));
                }
                printWriter.println("mNoteBubbleTaskIds: " + cachedState.mNoteBubbleTaskIds.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.println();
        bubbleController.mBubbleTransitions.mTaskViewTransitions.dump(printWriter);
        BubblePositioner bubblePositioner = bubbleController.mBubblePositioner;
        bubblePositioner.getClass();
        printWriter.println("BubblePositioner state:");
        printWriter.println("  mScreenRect= " + bubblePositioner.mScreenRect);
        printWriter.println("  mPositionRect= " + bubblePositioner.mPositionRect);
        printWriter.println("  mInsets= " + bubblePositioner.mInsets);
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mImeVisible= "), bubblePositioner.mImeVisible, printWriter, "  mImeHeight= "), bubblePositioner.mImeHeight, printWriter, "  mMaxBubbles= "), bubblePositioner.mMaxBubbles, printWriter, "  mRestingStackPosition= ");
        sbM2.append(bubblePositioner.mRestingStackPosition);
        printWriter.println(sbM2.toString());
        printWriter.println("  mShowingInBubbleBar= false");
        printWriter.println("  mBubbleBarLocation= " + bubblePositioner.mBubbleBarLocation);
        printWriter.println("  mBubbleBarTopOnScreen= " + bubblePositioner.mBubbleBarTopOnScreen);
        printWriter.println();
    }
}
