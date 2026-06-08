package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.IconNormalizer;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.shared.bubbles.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubblePositioner implements BubbleDropTargetBoundsProvider {
    public int mBarExpViewDropTargetHeight;
    public int mBarExpViewDropTargetPaddingBottom;
    public int mBarExpViewDropTargetWidth;
    public BubbleBarLocation mBubbleBarLocation;
    public int mBubbleBarTopOnScreen;
    public int mBubbleElevation;
    public int mBubbleOffscreenAmount;
    public int mBubblePaddingTop;
    public int mBubbleSize;
    public Context mContext;
    public int mDefaultMaxBubbles;
    public DeviceConfig mDeviceConfig;
    public int mExpandedViewBubbleBarWidth;
    public int mExpandedViewLargeScreenInsetClosestEdge;
    public int mExpandedViewLargeScreenInsetFurthestEdge;
    public int mExpandedViewLargeScreenWidth;
    public int mExpandedViewMinHeight;
    public int mExpandedViewPadding;
    public int mImeHeight;
    public boolean mImeVisible;
    public Insets mInsets;
    public int mManageButtonHeight;
    public int mManageButtonHeightIncludingMargins;
    public int mMaxBubbles;
    public int mMinimumFlyoutWidthLargeScreen;
    public int mOverflowHeight;
    public int mOverflowWidth;
    public int mPointerHeight;
    public int mPointerMargin;
    public int mPointerOverlap;
    public int mPointerWidth;
    public Rect mPositionRect;
    public PointF mRestingStackPosition;
    public Rect mScreenRect;
    public int mSpacingBetweenBubbles;
    public int mStackOffset;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StackPinnedEdge {
        public static final /* synthetic */ StackPinnedEdge[] $VALUES;
        public static final StackPinnedEdge LEFT;
        public static final StackPinnedEdge RIGHT;

        static {
            StackPinnedEdge stackPinnedEdge = new StackPinnedEdge("LEFT", 0);
            LEFT = stackPinnedEdge;
            StackPinnedEdge stackPinnedEdge2 = new StackPinnedEdge("RIGHT", 1);
            RIGHT = stackPinnedEdge2;
            $VALUES = new StackPinnedEdge[]{stackPinnedEdge, stackPinnedEdge2};
        }

        public static StackPinnedEdge valueOf(String str) {
            return (StackPinnedEdge) Enum.valueOf(StackPinnedEdge.class, str);
        }

        public static StackPinnedEdge[] values() {
            return (StackPinnedEdge[]) $VALUES.clone();
        }
    }

    public final RectF getAllowableStackPositionRegion(int i) {
        RectF rectF = new RectF(this.mPositionRect);
        int i2 = this.mImeVisible ? this.mImeHeight : 0;
        float f = i > 1 ? this.mBubblePaddingTop + this.mStackOffset : this.mBubblePaddingTop;
        rectF.left = rectF.left - this.mBubbleOffscreenAmount;
        rectF.top += this.mBubblePaddingTop;
        float f2 = rectF.right;
        int i3 = this.mBubbleSize;
        rectF.right = f2 + (r3 - i3);
        rectF.bottom -= (i2 + f) + i3;
        return rectF;
    }

    public final Rect getBubbleBarExpandedViewDropTargetBounds(boolean z) {
        Rect rect = new Rect();
        int i = this.mExpandedViewPadding;
        int i2 = this.mExpandedViewBubbleBarWidth;
        int iMin = ((Math.min(this.mScreenRect.width(), this.mScreenRect.height()) - (this.mScreenRect.height() - (this.mBubbleBarTopOnScreen - this.mExpandedViewPadding))) - this.mInsets.top) - this.mExpandedViewPadding;
        rect.set(0, 0, i2, iMin);
        rect.offsetTo(z ? this.mInsets.left + i : (this.mPositionRect.right - i2) - i, (this.mBubbleBarTopOnScreen - this.mExpandedViewPadding) - iMin);
        if (z) {
            rect.right = rect.left + this.mBarExpViewDropTargetWidth;
        } else {
            rect.left = rect.right - this.mBarExpViewDropTargetWidth;
        }
        int i3 = this.mScreenRect.bottom - this.mBarExpViewDropTargetPaddingBottom;
        rect.bottom = i3;
        rect.top = i3 - this.mBarExpViewDropTargetHeight;
        return rect;
    }

    public final float getBubbleRowStart(BubbleStackView.StackViewState stackViewState) {
        float fCenterY;
        int i = stackViewState.numberOfBubbles;
        float f = ((i - 1) * this.mSpacingBetweenBubbles) + (this.mBubbleSize * i);
        DeviceConfig deviceConfig = this.mDeviceConfig;
        if (!deviceConfig.isLargeScreen || deviceConfig.isSmallTablet || deviceConfig.isLandscape) {
            fCenterY = showBubblesVertically() ? this.mPositionRect.centerY() : this.mPositionRect.centerX();
        } else {
            float expandedViewHeightForLargeScreen = getExpandedViewHeightForLargeScreen();
            int i2 = this.mScreenRect.bottom;
            Insets insets = this.mInsets;
            fCenterY = (((i2 - Math.max(insets.bottom, insets.top)) - this.mManageButtonHeight) - this.mPointerWidth) - (expandedViewHeightForLargeScreen / 2.0f);
        }
        return fCenterY - (f / 2.0f);
    }

    public final PointF getDefaultStartPosition(boolean z) {
        return getStartPosition(z ? this.mDeviceConfig.isRtl : !this.mDeviceConfig.isRtl ? StackPinnedEdge.LEFT : StackPinnedEdge.RIGHT);
    }

    public final PointF getExpandedBubbleXY(int i, BubbleStackView.StackViewState stackViewState) {
        float f;
        float f2;
        boolean zShowBubblesVertically = showBubblesVertically();
        if (!zShowBubblesVertically && this.mDeviceConfig.isRtl) {
            i = (stackViewState.numberOfBubbles - 1) - i;
        }
        float f3 = (this.mBubbleSize + this.mSpacingBetweenBubbles) * i;
        float bubbleRowStart = getBubbleRowStart(stackViewState);
        if (zShowBubblesVertically) {
            int i2 = this.mExpandedViewLargeScreenInsetClosestEdge;
            f2 = bubbleRowStart + f3;
            boolean z = this.mDeviceConfig.isLargeScreen;
            f = stackViewState.onLeft ? z ? (i2 - this.mExpandedViewPadding) - this.mBubbleSize : this.mPositionRect.left : z ? (this.mPositionRect.right - i2) + this.mExpandedViewPadding : this.mPositionRect.right - this.mBubbleSize;
        } else {
            f = f3 + bubbleRowStart;
            f2 = this.mPositionRect.top + this.mExpandedViewPadding;
        }
        if (!zShowBubblesVertically || !this.mImeVisible) {
            return new PointF(f, f2);
        }
        float f4 = this.mPositionRect.top + this.mExpandedViewPadding;
        if (showBubblesVertically()) {
            int i3 = (this.mImeVisible ? this.mImeHeight : 0) + this.mInsets.bottom;
            int i4 = this.mSpacingBetweenBubbles;
            float f5 = this.mScreenRect.bottom - ((i4 * 2) + i3);
            int i5 = stackViewState.numberOfBubbles;
            float f6 = ((i5 - 1) * i4) + (this.mBubbleSize * i5);
            float bubbleRowStart2 = getBubbleRowStart(stackViewState);
            float f7 = f6 + bubbleRowStart2;
            if (f7 > f5) {
                float f8 = bubbleRowStart2 - (f7 - f5);
                float fMax = Math.max(f8, f4);
                if (f8 < f4) {
                    int i6 = stackViewState.numberOfBubbles;
                    float f9 = ((i6 - 2) * this.mSpacingBetweenBubbles) + ((i6 - 1) * this.mBubbleSize);
                    float fCenterY = showBubblesVertically() ? this.mPositionRect.centerY() : this.mPositionRect.centerX();
                    float f10 = f9 / 2.0f;
                    bubbleRowStart2 = (fCenterY - f10) - ((fCenterY + f10) - f5);
                } else {
                    bubbleRowStart2 = fMax;
                }
            }
            int i7 = stackViewState.selectedIndex;
            int i8 = this.mBubbleSize + this.mSpacingBetweenBubbles;
            if ((i7 * i8) + bubbleRowStart2 >= f4) {
                f4 = bubbleRowStart2;
            }
            f4 += i8 * i;
        }
        return new PointF(f, f4);
    }

    public final int[] getExpandedViewContainerPadding(boolean z, boolean z2) {
        int i = this.mPointerHeight - this.mPointerOverlap;
        int iWidth = (z2 && this.mDeviceConfig.isLargeScreen) ? (this.mScreenRect.width() - this.mExpandedViewLargeScreenInsetClosestEdge) - this.mOverflowWidth : this.mExpandedViewLargeScreenInsetFurthestEdge;
        int[] iArr = new int[4];
        if (this.mDeviceConfig.isLargeScreen) {
            iArr[0] = z ? this.mExpandedViewLargeScreenInsetClosestEdge - i : iWidth;
            iArr[1] = 0;
            if (!z) {
                iWidth = this.mExpandedViewLargeScreenInsetClosestEdge - i;
            }
            iArr[2] = iWidth;
            iArr[3] = z2 ? this.mExpandedViewPadding : 0;
            return iArr;
        }
        Insets insets = this.mInsets;
        int i2 = insets.left;
        int i3 = this.mExpandedViewPadding;
        int iWidth2 = i2 + i3;
        int iWidth3 = insets.right + i3;
        if (showBubblesVertically()) {
            if (z) {
                iWidth2 += this.mBubbleSize - i;
                iWidth3 += z2 ? (this.mPositionRect.width() - iWidth2) - this.mOverflowWidth : 0;
            } else {
                iWidth3 += this.mBubbleSize - i;
                iWidth2 += z2 ? (this.mPositionRect.width() - iWidth3) - this.mOverflowWidth : 0;
            }
        }
        iArr[0] = iWidth2;
        iArr[1] = showBubblesVertically() ? 0 : this.mPointerMargin;
        iArr[2] = iWidth3;
        iArr[3] = 0;
        return iArr;
    }

    public final float getExpandedViewHeight(BubbleViewProvider bubbleViewProvider) {
        float f;
        int dimensionPixelSize = 0;
        boolean z = bubbleViewProvider == null || "Overflow".equals(bubbleViewProvider.getKey());
        if (z && showBubblesVertically() && !this.mDeviceConfig.isLargeScreen) {
            return -1.0f;
        }
        if (z) {
            f = this.mOverflowHeight;
        } else {
            Bubble bubble = (Bubble) bubbleViewProvider;
            Context context = this.mContext;
            int i = bubble.mDesiredHeightResId;
            if (i != 0) {
                String str = bubble.mPackageName;
                int identifier = bubble.mUser.getIdentifier();
                if (str != null) {
                    if (identifier == -1) {
                        identifier = 0;
                    }
                    try {
                        dimensionPixelSize = context.createContextAsUser(UserHandle.of(identifier), 0).getPackageManager().getResourcesForApplication(str).getDimensionPixelSize(i);
                    } catch (PackageManager.NameNotFoundException unused) {
                    } catch (Resources.NotFoundException e) {
                        Log.e("Bubble", "Couldn't find desired height res id", e);
                    }
                }
                f = dimensionPixelSize;
            } else {
                f = bubble.mDesiredHeight * context.getResources().getDisplayMetrics().density;
            }
        }
        float fMax = Math.max(f, this.mExpandedViewMinHeight);
        if (fMax > getMaxExpandedViewHeight(z)) {
            return -1.0f;
        }
        return fMax;
    }

    public final int getExpandedViewHeightForLargeScreen() {
        Insets insets = this.mInsets;
        return (((Math.min(this.mScreenRect.height(), this.mScreenRect.width()) - (Math.max(insets.top, insets.bottom) * 2)) - this.mManageButtonHeight) - this.mPointerWidth) - (this.mExpandedViewPadding * 2);
    }

    public final float getExpandedViewY(BubbleViewProvider bubbleViewProvider, float f) {
        boolean z = bubbleViewProvider == null || "Overflow".equals(bubbleViewProvider.getKey());
        float expandedViewHeight = getExpandedViewHeight(bubbleViewProvider);
        int expandedViewYTopAligned = getExpandedViewYTopAligned();
        int i = z ? this.mExpandedViewPadding : this.mManageButtonHeightIncludingMargins;
        DeviceConfig deviceConfig = this.mDeviceConfig;
        if (deviceConfig.isLargeScreen && !deviceConfig.isSmallTablet && !deviceConfig.isLandscape && expandedViewHeight == -1.0f) {
            return ((this.mPositionRect.bottom - i) - getExpandedViewHeightForLargeScreen()) - this.mPointerWidth;
        }
        if (!showBubblesVertically() || expandedViewHeight == -1.0f) {
            return expandedViewYTopAligned;
        }
        float pointerPosition = getPointerPosition(f);
        float f2 = expandedViewHeight / 2.0f;
        float f3 = pointerPosition + f2 + i;
        float f4 = pointerPosition - f2;
        Rect rect = this.mPositionRect;
        float f5 = rect.top;
        return (f4 <= f5 || ((float) rect.bottom) <= f3) ? f4 <= f5 ? expandedViewYTopAligned : ((rect.bottom - i) - expandedViewHeight) - this.mPointerWidth : (pointerPosition - this.mPointerWidth) - f2;
    }

    public final int getExpandedViewYTopAligned() {
        int i;
        int i2;
        int i3 = this.mPositionRect.top;
        if (showBubblesVertically()) {
            i = i3 - this.mPointerWidth;
            i2 = this.mExpandedViewPadding;
        } else {
            i = i3 + this.mBubbleSize;
            i2 = this.mPointerMargin;
        }
        return i + i2;
    }

    public final int getMaxExpandedViewHeight(boolean z) {
        DeviceConfig deviceConfig = this.mDeviceConfig;
        if (deviceConfig.isLargeScreen && !deviceConfig.isSmallTablet && !z) {
            return getExpandedViewHeightForLargeScreen();
        }
        int expandedViewYTopAligned = getExpandedViewYTopAligned() - this.mInsets.top;
        int i = showBubblesVertically() ? 0 : this.mPointerHeight;
        return (((this.mPositionRect.height() - expandedViewYTopAligned) - i) - (showBubblesVertically() ? this.mPointerWidth : this.mPointerHeight + this.mPointerMargin)) - (z ? this.mExpandedViewPadding : this.mManageButtonHeightIncludingMargins);
    }

    public final float getPointerPosition(float f) {
        return showBubblesVertically() ? (this.mBubbleSize / 2.0f) + f : ((Math.round(IconNormalizer.ICON_VISIBLE_AREA_FACTOR * this.mBubbleSize) / 2.0f) + f) - this.mPointerWidth;
    }

    public final PointF getRestingPosition() {
        PointF pointF = this.mRestingStackPosition;
        return pointF == null ? getDefaultStartPosition(false) : pointF;
    }

    public final PointF getStartPosition(StackPinnedEdge stackPinnedEdge) {
        RectF allowableStackPositionRegion = getAllowableStackPositionRegion(1);
        boolean z = this.mDeviceConfig.isLargeScreen;
        StackPinnedEdge stackPinnedEdge2 = StackPinnedEdge.LEFT;
        if (z) {
            return new PointF(stackPinnedEdge == stackPinnedEdge2 ? allowableStackPositionRegion.left : allowableStackPositionRegion.right, (allowableStackPositionRegion.height() * Math.max(0.0f, Math.min(1.0f, ((this.mScreenRect.height() / 2.0f) - (this.mBubbleSize / 2.0f)) / this.mScreenRect.height()))) + allowableStackPositionRegion.top);
        }
        return new PointF(stackPinnedEdge == stackPinnedEdge2 ? allowableStackPositionRegion.left : allowableStackPositionRegion.right, (allowableStackPositionRegion.height() * Math.max(0.0f, Math.min(1.0f, this.mContext.getResources().getDimensionPixelOffset(R.dimen.bubble_stack_starting_offset_y) / this.mPositionRect.height()))) + allowableStackPositionRegion.top);
    }

    public final int getTaskViewContentWidth(boolean z) {
        int[] expandedViewContainerPadding = getExpandedViewContainerPadding(z, false);
        return ((this.mScreenRect.width() - expandedViewContainerPadding[0]) - expandedViewContainerPadding[2]) - (showBubblesVertically() ? this.mPointerHeight - this.mPointerOverlap : 0);
    }

    public final void getTaskViewRestBounds(Rect rect) {
        int expandedViewYTopAligned = getExpandedViewYTopAligned();
        int taskViewContentWidth = getTaskViewContentWidth(false);
        int maxExpandedViewHeight = getMaxExpandedViewHeight(false);
        int i = getExpandedViewContainerPadding(false, false)[0];
        rect.set(i, expandedViewYTopAligned, taskViewContentWidth + i, maxExpandedViewHeight + expandedViewYTopAligned);
    }

    public final boolean isStackOnLeft(PointF pointF) {
        if (pointF == null) {
            pointF = getRestingPosition();
        }
        return (this.mBubbleSize / 2) + ((int) pointF.x) < this.mScreenRect.width() / 2;
    }

    public final void setImeVisible(int i, boolean z) {
        this.mImeVisible = z;
        this.mImeHeight = z ? Math.max(i - this.mInsets.bottom, 0) : 0;
    }

    public final void setRestingPosition(PointF pointF) {
        PointF pointF2 = this.mRestingStackPosition;
        if (pointF2 == null) {
            this.mRestingStackPosition = new PointF(pointF);
        } else {
            pointF2.set(pointF);
        }
    }

    public final boolean showBubblesVertically() {
        DeviceConfig deviceConfig = this.mDeviceConfig;
        return deviceConfig.isLandscape || deviceConfig.isLargeScreen;
    }

    public final void update(DeviceConfig deviceConfig) {
        this.mDeviceConfig = deviceConfig;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            String strValueOf = String.valueOf(deviceConfig.insets);
            boolean z = deviceConfig.isLargeScreen;
            boolean z2 = deviceConfig.isSmallTablet;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 3436649758427657323L, 252, strValueOf, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.FALSE, String.valueOf(deviceConfig.windowBounds));
        }
        updateInternal(deviceConfig.insets, deviceConfig.windowBounds);
    }

    public void updateInternal(Insets insets, Rect rect) {
        Rect rect2;
        BubbleStackView.RelativeStackPosition relativeStackPosition = (this.mRestingStackPosition == null || (rect2 = this.mScreenRect) == null || rect2.equals(rect)) ? null : new BubbleStackView.RelativeStackPosition(getRestingPosition(), getAllowableStackPositionRegion(1));
        this.mInsets = insets;
        this.mScreenRect = new Rect(rect);
        Rect rect3 = new Rect(rect);
        this.mPositionRect = rect3;
        int i = rect3.left;
        Insets insets2 = this.mInsets;
        rect3.left = i + insets2.left;
        rect3.top += insets2.top;
        rect3.right -= insets2.right;
        rect3.bottom -= insets2.bottom;
        Resources resources = this.mContext.getResources();
        this.mBubbleSize = resources.getDimensionPixelSize(R.dimen.bubble_size);
        this.mSpacingBetweenBubbles = resources.getDimensionPixelSize(R.dimen.bubble_spacing);
        this.mDefaultMaxBubbles = resources.getInteger(R.integer.bubbles_max_rendered);
        this.mExpandedViewPadding = resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_padding);
        this.mBubblePaddingTop = resources.getDimensionPixelSize(R.dimen.bubble_padding_top);
        this.mBubbleOffscreenAmount = resources.getDimensionPixelSize(R.dimen.bubble_stack_offscreen);
        this.mStackOffset = resources.getDimensionPixelSize(R.dimen.bubble_stack_offset);
        this.mBubbleElevation = resources.getDimensionPixelSize(R.dimen.bubble_elevation);
        this.mExpandedViewBubbleBarWidth = Math.min(resources.getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_width), this.mPositionRect.width() - (this.mExpandedViewPadding * 2));
        this.mBarExpViewDropTargetWidth = resources.getDimensionPixelSize(R.dimen.drop_target_expanded_view_width);
        this.mBarExpViewDropTargetHeight = resources.getDimensionPixelSize(R.dimen.drop_target_expanded_view_height);
        this.mBarExpViewDropTargetPaddingBottom = resources.getDimensionPixelSize(R.dimen.drop_target_expanded_view_padding_bottom);
        resources.getDimensionPixelSize(R.dimen.bubble_bar_drop_target_width);
        resources.getDimensionPixelSize(R.dimen.bubble_bar_drop_target_height);
        if (this.mDeviceConfig.isSmallTablet) {
            this.mExpandedViewLargeScreenWidth = (int) (rect.width() * 0.72f);
        } else {
            this.mExpandedViewLargeScreenWidth = Math.min(resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_largescreen_width), rect.width() - (resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_largescreen_landscape_padding) * 2));
        }
        DeviceConfig deviceConfig = this.mDeviceConfig;
        if (!deviceConfig.isLargeScreen) {
            int i2 = this.mExpandedViewPadding;
            this.mExpandedViewLargeScreenInsetClosestEdge = i2;
            this.mExpandedViewLargeScreenInsetFurthestEdge = i2;
        } else if (deviceConfig.isSmallTablet) {
            int iWidth = (rect.width() - this.mExpandedViewLargeScreenWidth) / 2;
            this.mExpandedViewLargeScreenInsetClosestEdge = iWidth;
            this.mExpandedViewLargeScreenInsetFurthestEdge = iWidth;
        } else {
            this.mExpandedViewLargeScreenInsetClosestEdge = resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_largescreen_landscape_padding);
            this.mExpandedViewLargeScreenInsetFurthestEdge = (rect.width() - this.mExpandedViewLargeScreenInsetClosestEdge) - this.mExpandedViewLargeScreenWidth;
        }
        this.mOverflowWidth = resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_overflow_width);
        this.mPointerWidth = resources.getDimensionPixelSize(R.dimen.bubble_pointer_width);
        this.mPointerHeight = resources.getDimensionPixelSize(R.dimen.bubble_pointer_height);
        this.mPointerMargin = resources.getDimensionPixelSize(R.dimen.bubble_pointer_margin);
        this.mPointerOverlap = resources.getDimensionPixelSize(R.dimen.bubble_pointer_overlap);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bubble_manage_button_height);
        this.mManageButtonHeight = dimensionPixelSize;
        this.mManageButtonHeightIncludingMargins = (resources.getDimensionPixelSize(R.dimen.bubble_manage_button_margin) * 2) + dimensionPixelSize;
        this.mExpandedViewMinHeight = resources.getDimensionPixelSize(R.dimen.bubble_expanded_default_height);
        this.mOverflowHeight = resources.getDimensionPixelSize(R.dimen.bubble_overflow_height);
        this.mMinimumFlyoutWidthLargeScreen = resources.getDimensionPixelSize(R.dimen.bubbles_flyout_min_width_large_screen);
        int iMin = Math.min(this.mPositionRect.width(), this.mPositionRect.height()) - (showBubblesVertically() ? 0 : this.mExpandedViewPadding * 2);
        int i3 = this.mBubbleSize;
        int i4 = (iMin - i3) / (i3 + this.mSpacingBetweenBubbles);
        int i5 = this.mDefaultMaxBubbles;
        if (i4 >= i5) {
            i4 = i5;
        }
        this.mMaxBubbles = i4;
        if (relativeStackPosition != null) {
            this.mRestingStackPosition = relativeStackPosition.getAbsolutePositionInRegion(getAllowableStackPositionRegion(1));
        }
    }
}
