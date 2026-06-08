package com.android.wm.shell.draganddrop;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.ActivityManager;
import android.app.StatusBarManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.view.DragEvent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.DropTargetManager;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragLayout extends LinearLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, DragLayoutProvider, DragZoneAnimator {
    public boolean mAllowBubbleTarget;
    public boolean mAllowLeftRightSplitInPortrait;
    public SplitDragPolicy.Target mCurrentTarget;
    public int mDisplayMargin;
    public int mDividerSize;
    public DragToBubbleController mDragToBubbleController;
    public DropZoneView mDropZoneView1;
    public DropZoneView mDropZoneView2;
    public boolean mHasDropped;
    public IconProvider mIconProvider;
    public Insets mInsets;
    public boolean mIsLeftRightSplit;
    public boolean mIsOverBubblesDropZone;
    public boolean mIsShowing;
    public Configuration mLastConfiguration;
    public Point mLastPosition;
    public int mLaunchIntentEdgeMargin;
    public SplitDragPolicy mPolicy;
    public DragSession mSession;
    public SplitScreenController mSplitScreenController;
    public StatusBarManager mStatusBarManager;
    public Map mTargetDropMap;
    public Region mTouchableRegion;

    public static int getResizingBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
        if (backgroundColor == -1) {
            backgroundColor = -1;
        }
        return Color.valueOf(backgroundColor).toArgb();
    }

    public final void animateSplitContainers(boolean z, final DragLayout$$ExternalSyntheticLambda1 dragLayout$$ExternalSyntheticLambda1) {
        ObjectAnimator objectAnimator;
        this.mStatusBarManager.disable(z ? 9830400 : 0);
        this.mDropZoneView1.setShowingMargin(z);
        this.mDropZoneView2.setShowingMargin(z);
        DropZoneView dropZoneView = this.mDropZoneView1;
        ObjectAnimator objectAnimator2 = dropZoneView.mMarginAnimator;
        if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
            ObjectAnimator objectAnimator3 = dropZoneView.mBackgroundAnimator;
            objectAnimator = (objectAnimator3 == null || !objectAnimator3.isRunning()) ? null : dropZoneView.mBackgroundAnimator;
        } else {
            objectAnimator = dropZoneView.mMarginAnimator;
        }
        if (dragLayout$$ExternalSyntheticLambda1 != null) {
            if (objectAnimator != null) {
                objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.draganddrop.DragLayout.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        dragLayout$$ExternalSyntheticLambda1.run();
                    }
                });
            } else {
                dragLayout$$ExternalSyntheticLambda1.run();
            }
        }
    }

    public final void hide(DragEvent dragEvent, Runnable runnable) {
        this.mIsShowing = false;
        this.mLastPosition.set(-1, -1);
        DragLayout$$ExternalSyntheticLambda1 dragLayout$$ExternalSyntheticLambda1 = new DragLayout$$ExternalSyntheticLambda1();
        dragLayout$$ExternalSyntheticLambda1.f$0 = this;
        dragLayout$$ExternalSyntheticLambda1.f$1 = runnable;
        dragLayout$$ExternalSyntheticLambda1.f$2 = dragEvent;
        VarHandle.storeStoreFence();
        animateSplitContainers(false, dragLayout$$ExternalSyntheticLambda1);
        if (this.mIsOverBubblesDropZone) {
            this.mIsOverBubblesDropZone = false;
            DragToBubbleController dragToBubbleController = this.mDragToBubbleController;
            Objects.requireNonNull(dragToBubbleController);
            DropTargetManager.DragState dragState = dragToBubbleController.dropTargetManager.state;
        }
        this.mDropZoneView1.setForceIgnoreBottomMargin(false);
        this.mDropZoneView2.setForceIgnoreBottomMargin(false);
        updateContainerMargins(this.mIsLeftRightSplit);
        this.mCurrentTarget = null;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.mInsets = windowInsets.getInsets(WindowInsets.Type.tappableElement() | WindowInsets.Type.displayCutout());
        recomputeDropTargets();
        SplitScreenController splitScreenController = this.mSplitScreenController;
        if (splitScreenController == null || !splitScreenController.isLeftRightSplit()) {
            this.mDropZoneView1.setBottomInset(0.0f);
            this.mDropZoneView2.setBottomInset(this.mInsets.bottom);
        } else {
            this.mDropZoneView1.setBottomInset(this.mInsets.bottom);
            this.mDropZoneView2.setBottomInset(this.mInsets.bottom);
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTouchableRegion = Region.obtain();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        DragSession dragSession = this.mSession;
        if (dragSession == null || dragSession.launchableIntent == null) {
            return;
        }
        internalInsetsInfo.touchableRegion.set(this.mTouchableRegion);
        internalInsetsInfo.setTouchableInsets(3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        this.mTouchableRegion.recycle();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mTouchableRegion.setEmpty();
        DragSession dragSession = this.mSession;
        if (dragSession == null || dragSession.launchableIntent == null) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.mIsLeftRightSplit) {
            this.mTouchableRegion.union(new Rect(0, 0, this.mInsets.left + this.mLaunchIntentEdgeMargin, measuredHeight));
            this.mTouchableRegion.union(new Rect((measuredWidth - this.mInsets.right) - this.mLaunchIntentEdgeMargin, 0, measuredWidth, measuredHeight));
        } else {
            this.mTouchableRegion.union(new Rect(0, 0, measuredWidth, this.mInsets.top + this.mLaunchIntentEdgeMargin));
            this.mTouchableRegion.union(new Rect(0, (measuredHeight - this.mInsets.bottom) - this.mLaunchIntentEdgeMargin, measuredWidth, measuredHeight));
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 1623513373423843019L, 5, Long.valueOf(measuredWidth), Long.valueOf(measuredHeight), String.valueOf(this.mTouchableRegion));
        }
        requestApplyInsets();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recomputeDropTargets() {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.draganddrop.DragLayout.recomputeDropTargets():void");
    }

    public final void setDropZoneTranslations(int i, int i2) {
        float f = i;
        this.mDropZoneView1.setTranslationX(f);
        float f2 = i2;
        this.mDropZoneView1.setTranslationY(f2);
        this.mDropZoneView2.setTranslationX(f);
        this.mDropZoneView2.setTranslationY(f2);
    }

    public final void update(int i, int i2) {
        SplitDragPolicy.Target target;
        if (this.mHasDropped) {
            return;
        }
        if (this.mAllowBubbleTarget) {
            DragToBubbleController dragToBubbleController = this.mDragToBubbleController;
            if (dragToBubbleController != null) {
                dragToBubbleController.dropTargetManager.onDragUpdated(i, i2);
            }
            this.mIsOverBubblesDropZone = false;
        }
        SplitDragPolicy splitDragPolicy = this.mPolicy;
        if (splitDragPolicy.mDisallowHitRegion.contains(i, i2)) {
            target = null;
        } else {
            for (int size = splitDragPolicy.mTargets.size() - 1; size >= 0; size--) {
                target = (SplitDragPolicy.Target) splitDragPolicy.mTargets.get(size);
                if (target.hitRegion.contains(i, i2)) {
                    break;
                }
            }
            target = null;
        }
        if (this.mCurrentTarget != target) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 7852787567981310676L, 0, String.valueOf(target));
            }
            if (target == null) {
                animateSplitContainers(false, null);
            } else {
                int i3 = target.type;
                SplitDragPolicy.Target target2 = this.mCurrentTarget;
                if (target2 == null) {
                    if (this.mPolicy.mTargets.size() == 1) {
                        this.mStatusBarManager.disable(9830400);
                        this.mDropZoneView1.setShowingMargin(true);
                        this.mDropZoneView1.setShowingHighlight(true);
                    } else {
                        animateSplitContainers(true, null);
                        if (i3 == 1 || i3 == 2) {
                            this.mDropZoneView1.setShowingHighlight(true);
                            this.mDropZoneView2.setShowingHighlight(false);
                        } else if (i3 == 3 || i3 == 4) {
                            this.mDropZoneView1.setShowingHighlight(false);
                            this.mDropZoneView2.setShowingHighlight(true);
                        }
                    }
                } else if (target2.type != i3) {
                    this.mDropZoneView1.animateSwitch();
                    this.mDropZoneView2.animateSwitch();
                    if (i3 == 1) {
                        this.mDropZoneView1.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_left));
                    } else if (i3 == 2) {
                        this.mDropZoneView1.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_top));
                    } else if (i3 == 3) {
                        this.mDropZoneView2.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_right));
                    } else if (i3 == 4) {
                        this.mDropZoneView2.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_bottom));
                    }
                }
            }
            this.mCurrentTarget = target;
        }
        this.mLastPosition.set(i, i2);
    }

    public final void updateContainerMargins(boolean z) {
        int i = this.mDisplayMargin;
        float f = i / 2.0f;
        if (z) {
            this.mDropZoneView1.setContainerMargin(i, i, f, i);
            DropZoneView dropZoneView = this.mDropZoneView2;
            int i2 = this.mDisplayMargin;
            dropZoneView.setContainerMargin(f, i2, i2, i2);
            return;
        }
        this.mDropZoneView1.setContainerMargin(i, i, i, f);
        DropZoneView dropZoneView2 = this.mDropZoneView2;
        int i3 = this.mDisplayMargin;
        dropZoneView2.setContainerMargin(i3, f, i3, i3);
    }

    public final void updateDropZoneSizes(Rect rect, Rect rect2) {
        if (rect == null || rect2 == null) {
            setDropZoneTranslations(0, 0);
        } else {
            setDropZoneTranslations(rect.left, rect.top);
        }
        int i = this.mDividerSize / 2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mDropZoneView1.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mDropZoneView2.getLayoutParams();
        if (this.mIsLeftRightSplit) {
            layoutParams.width = rect != null ? rect.width() + i : -1;
            layoutParams2.width = rect2 != null ? rect2.width() + i : -1;
            layoutParams.height = -1;
            layoutParams2.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams2.width = -1;
            layoutParams.height = rect != null ? rect.height() + i : -1;
            layoutParams2.height = rect2 != null ? rect2.height() + i : -1;
        }
        layoutParams.weight = rect != null ? 0.0f : 1.0f;
        layoutParams2.weight = rect2 != null ? 0.0f : 1.0f;
        this.mDropZoneView1.setLayoutParams(layoutParams);
        this.mDropZoneView2.setLayoutParams(layoutParams2);
    }

    public final void updateSession(DragSession dragSession) {
        boolean z = this.mSession != null;
        this.mSession = dragSession;
        this.mHasDropped = false;
        this.mCurrentTarget = null;
        Intent intent = dragSession.appData;
        this.mAllowBubbleTarget = intent == null || !intent.getBooleanExtra("IS_FROM_NOTIFICATION", false);
        SplitScreenController splitScreenController = this.mSplitScreenController;
        if (splitScreenController == null || !splitScreenController.isSplitScreenVisible()) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mSession.runningTaskInfo;
            if (runningTaskInfo != null) {
                if (runningTaskInfo.getActivityType() == 1) {
                    Drawable icon = this.mIconProvider.getIcon(runningTaskInfo.topActivityInfo);
                    int resizingBackgroundColor = getResizingBackgroundColor(runningTaskInfo);
                    this.mDropZoneView1.setAppInfo(resizingBackgroundColor, icon);
                    this.mDropZoneView2.setAppInfo(resizingBackgroundColor, icon);
                    this.mDropZoneView1.setForceIgnoreBottomMargin(false);
                    this.mDropZoneView2.setForceIgnoreBottomMargin(false);
                    updateDropZoneSizes(null, null);
                } else {
                    this.mDropZoneView1.setForceIgnoreBottomMargin(true);
                    setDropZoneTranslations(0, 0);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mDropZoneView1.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mDropZoneView2.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    layoutParams2.width = 0;
                    layoutParams2.height = 0;
                    layoutParams.weight = 1.0f;
                    layoutParams2.weight = 0.0f;
                    this.mDropZoneView1.setLayoutParams(layoutParams);
                    this.mDropZoneView2.setLayoutParams(layoutParams2);
                    DropZoneView dropZoneView = this.mDropZoneView1;
                    float f = this.mDisplayMargin;
                    dropZoneView.setContainerMargin(f, f, f, f);
                    this.mDropZoneView2.setContainerMargin(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
        } else {
            SplitScreenController splitScreenController2 = this.mSplitScreenController;
            ActivityManager.RunningTaskInfo taskInfo = splitScreenController2.getTaskInfo(0);
            ActivityManager.RunningTaskInfo taskInfo2 = splitScreenController2.getTaskInfo(1);
            Arrays.stream((taskInfo == null || taskInfo2 == null) ? new ActivityManager.RunningTaskInfo[0] : new ActivityManager.RunningTaskInfo[]{taskInfo, taskInfo2}).anyMatch(new DragLayout$$ExternalSyntheticLambda0());
            ActivityManager.RunningTaskInfo taskInfo3 = this.mSplitScreenController.getTaskInfo(0);
            ActivityManager.RunningTaskInfo taskInfo4 = this.mSplitScreenController.getTaskInfo(1);
            if (taskInfo3 != null && taskInfo4 != null) {
                Drawable icon2 = this.mIconProvider.getIcon(taskInfo3.topActivityInfo);
                int resizingBackgroundColor2 = getResizingBackgroundColor(taskInfo3);
                Drawable icon3 = this.mIconProvider.getIcon(taskInfo4.topActivityInfo);
                int resizingBackgroundColor3 = getResizingBackgroundColor(taskInfo4);
                this.mDropZoneView1.setAppInfo(resizingBackgroundColor2, icon2);
                this.mDropZoneView2.setAppInfo(resizingBackgroundColor3, icon3);
            }
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            this.mSplitScreenController.getStageBounds(rect, rect2);
            updateDropZoneSizes(rect, rect2);
        }
        requestLayout();
        if (z) {
            recomputeDropTargets();
            Point point = this.mLastPosition;
            update(point.x, point.y);
        }
    }
}
