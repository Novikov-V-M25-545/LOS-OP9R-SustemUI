package com.android.systemui.accessibility.floatingmenu;

import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuViewAppearance {
    public InstantInsetLayerDrawable mBackgroundDrawable;
    public String mContentDescription;
    public int mElevation;
    public int mImeShiftingSpace;
    public float mImeTop;
    public int mInset;
    public boolean mIsImeShowing;
    public int mLargeBadgeSize;
    public int mLargeIconSize;
    public int mLargeMultipleRadius;
    public int mLargePadding;
    public int mLargeSingleRadius;
    public int mMargin;
    public Position mPercentagePosition;
    public float[] mRadii;
    public Resources mRes;
    public int mSizeType;
    public int mSmallBadgeSize;
    public int mSmallIconSize;
    public int mSmallMultipleRadius;
    public int mSmallPadding;
    public int mSmallSingleRadius;
    public int mStrokeColor;
    public int mStrokeWidth;
    public int mTargetFeaturesSize;
    public WindowManager mWindowManager;

    public static float avoidVerticalDisplayCutout(float f, float f2, Rect rect, Rect rect2) {
        int i = rect2.top;
        if (i <= f + f2) {
            int i2 = rect2.bottom;
            if (i2 >= f) {
                int i3 = rect.top;
                boolean z = ((float) (i - i3)) >= f2;
                int i4 = rect.bottom;
                boolean z2 = ((float) (i4 - i2)) >= f2;
                if (!z && !z2) {
                    float f3 = f2 / 2.0f;
                    return Float.min(i4 - f3, Float.max(i3 + f3, f));
                }
                float f4 = ((!z || z2) && ((!z && z2) || (0.5f * f2) + f >= ((float) rect2.centerY()))) ? rect2.bottom : rect2.top - f2;
                float f5 = f2 / 2.0f;
                return Float.min(rect.bottom - f5, Float.max(rect.top + f5, f4));
            }
        }
        float f6 = f2 / 2.0f;
        return Float.min(rect.bottom - f6, Float.max(rect.top + f6, f));
    }

    public static float[] createRadii(float f, boolean z) {
        return z ? new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f} : new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
    }

    public final int calculateActualMenuHeight() {
        int i = this.mSizeType;
        int i2 = i == 0 ? this.mSmallPadding : this.mLargePadding;
        return (((i == 0 ? this.mSmallIconSize : this.mLargeIconSize) + i2) * this.mTargetFeaturesSize) + i2;
    }

    public final Rect getMenuDraggableBoundsWith(boolean z) {
        int i = this.mMargin;
        Rect rect = new Rect(getWindowAvailableBounds());
        rect.top += i;
        int i2 = rect.right;
        int i3 = this.mSizeType;
        rect.right = i2 - ((i3 == 0 ? this.mSmallIconSize : this.mLargeIconSize) + ((i3 == 0 ? this.mSmallPadding : this.mLargePadding) * 2));
        if (z && this.mIsImeShowing) {
            int i4 = rect.bottom;
            rect.bottom = i4 - (((int) (i4 - this.mImeTop)) + this.mImeShiftingSpace);
        }
        int iCalculateActualMenuHeight = rect.bottom - (calculateActualMenuHeight() + i);
        rect.bottom = iCalculateActualMenuHeight;
        rect.bottom = Math.max(rect.top, iCalculateActualMenuHeight);
        return rect;
    }

    public final int getMenuHeight() {
        return Math.min(getWindowAvailableBounds().height() - (this.mMargin * 2), calculateActualMenuHeight());
    }

    public final PointF getMenuPosition() {
        Rect menuDraggableBoundsWith = getMenuDraggableBoundsWith(false);
        float f = menuDraggableBoundsWith.left;
        float fWidth = menuDraggableBoundsWith.width();
        Position position = this.mPercentagePosition;
        float f2 = (fWidth * position.mPercentageX) + f;
        float fHeight = (menuDraggableBoundsWith.height() * position.mPercentageY) + menuDraggableBoundsWith.top;
        float menuHeight = getMenuHeight() + fHeight + this.mMargin;
        if (this.mIsImeShowing) {
            float f3 = this.mImeTop;
            if (menuHeight >= f3) {
                fHeight = Math.max(menuDraggableBoundsWith.top, ((f3 - getMenuHeight()) - this.mMargin) - this.mImeShiftingSpace);
            }
        }
        return new PointF(f2, fHeight);
    }

    public final int getMenuRadius(int i) {
        return this.mSizeType == 0 ? i > 1 ? this.mSmallMultipleRadius : this.mSmallSingleRadius : i > 1 ? this.mLargeMultipleRadius : this.mLargeSingleRadius;
    }

    public final Rect getWindowAvailableBounds() {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.left += insetsIgnoringVisibility.left;
        rect.right -= insetsIgnoringVisibility.right;
        rect.top += insetsIgnoringVisibility.top;
        rect.bottom -= insetsIgnoringVisibility.bottom;
        return rect;
    }

    public final boolean isMenuOnLeftSide() {
        return this.mPercentagePosition.mPercentageX < 0.5f;
    }

    public final void update() {
        this.mMargin = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_margin);
        this.mSmallPadding = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_padding);
        this.mLargePadding = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_padding);
        this.mSmallIconSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_width_height);
        this.mLargeIconSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_width_height);
        this.mSmallBadgeSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_badge_width_height);
        this.mLargeBadgeSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_badge_width_height);
        this.mSmallSingleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_single_radius);
        this.mSmallMultipleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_multiple_radius);
        this.mRadii = createRadii(getMenuRadius(this.mTargetFeaturesSize), isMenuOnLeftSide());
        this.mLargeSingleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_single_radius);
        this.mLargeMultipleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_multiple_radius);
        this.mStrokeWidth = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_stroke_width);
        this.mStrokeColor = this.mRes.getColor(R.color.accessibility_floating_menu_stroke_dark);
        this.mInset = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_stroke_inset);
        this.mElevation = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_elevation);
        this.mImeShiftingSpace = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_ime_shifting_space);
        this.mBackgroundDrawable = new InstantInsetLayerDrawable(new Drawable[]{this.mRes.getDrawable(R.drawable.accessibility_floating_menu_background)});
        this.mContentDescription = this.mRes.getString(android.R.string.accessibility_service_action_perform_title);
    }
}
