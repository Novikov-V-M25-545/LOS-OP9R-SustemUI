package com.android.wm.shell.common;

import android.R;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import android.view.InsetsState;
import android.view.WindowInsets;
import com.android.internal.policy.SystemBarUtils;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayLayout {
    public DisplayCutout mCutout;
    public int mDensityDpi;
    public RectF mGlobalBoundsDp;
    public int mHeight;
    public int mRotation;
    public int mUiMode;
    public int mWidth;
    public Rect mNonDecorInsets = new Rect();
    public Rect mStableInsets = new Rect();
    public boolean mHasNavigationBar = false;
    public boolean mHasStatusBar = false;
    public int mNavBarFrameHeight = 0;
    public int mTaskbarFrameHeight = 0;
    public boolean mAllowSeamlessRotationDespiteNavBarMoving = false;
    public boolean mNavigationBarCanMove = false;
    public boolean mReverseDefaultRotation = false;
    public InsetsState mInsetsState = new InsetsState();

    public DisplayLayout() {
    }

    public final float dpToPx(Number number) {
        return (number.floatValue() * this.mDensityDpi) / 160.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayLayout)) {
            return false;
        }
        DisplayLayout displayLayout = (DisplayLayout) obj;
        return this.mUiMode == displayLayout.mUiMode && this.mWidth == displayLayout.mWidth && this.mHeight == displayLayout.mHeight && Objects.equals(this.mGlobalBoundsDp, displayLayout.mGlobalBoundsDp) && Objects.equals(this.mCutout, displayLayout.mCutout) && this.mRotation == displayLayout.mRotation && this.mDensityDpi == displayLayout.mDensityDpi && Objects.equals(this.mNonDecorInsets, displayLayout.mNonDecorInsets) && Objects.equals(this.mStableInsets, displayLayout.mStableInsets) && this.mHasNavigationBar == displayLayout.mHasNavigationBar && this.mHasStatusBar == displayLayout.mHasStatusBar && this.mAllowSeamlessRotationDespiteNavBarMoving == displayLayout.mAllowSeamlessRotationDespiteNavBarMoving && this.mNavigationBarCanMove == displayLayout.mNavigationBarCanMove && this.mReverseDefaultRotation == displayLayout.mReverseDefaultRotation && this.mNavBarFrameHeight == displayLayout.mNavBarFrameHeight && this.mTaskbarFrameHeight == displayLayout.mTaskbarFrameHeight && Objects.equals(this.mInsetsState, displayLayout.mInsetsState);
    }

    public final void getStableBounds(Rect rect) {
        rect.set(0, 0, this.mWidth, this.mHeight);
        rect.inset(this.mStableInsets);
    }

    public final void getStableBoundsForDesktopMode(Rect rect) {
        getStableBounds(rect);
        int i = this.mNavBarFrameHeight;
        int i2 = this.mTaskbarFrameHeight;
        if (i != i2) {
            rect.bottom = this.mHeight - i2;
        }
    }

    public final PointF globalDpToLocalPx(Number number, Number number2) {
        return new PointF(dpToPx(Float.valueOf(number.floatValue() - this.mGlobalBoundsDp.left)), dpToPx(Float.valueOf(number2.floatValue() - this.mGlobalBoundsDp.top)));
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mUiMode), Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), this.mGlobalBoundsDp, this.mCutout, Integer.valueOf(this.mRotation), Integer.valueOf(this.mDensityDpi), this.mNonDecorInsets, this.mStableInsets, Boolean.valueOf(this.mHasNavigationBar), Boolean.valueOf(this.mHasStatusBar), Integer.valueOf(this.mNavBarFrameHeight), Integer.valueOf(this.mTaskbarFrameHeight), Boolean.valueOf(this.mAllowSeamlessRotationDespiteNavBarMoving), Boolean.valueOf(this.mNavigationBarCanMove), Boolean.valueOf(this.mReverseDefaultRotation), this.mInsetsState);
    }

    public final void init(DisplayInfo displayInfo, Resources resources, boolean z, boolean z2) {
        this.mUiMode = resources.getConfiguration().uiMode;
        this.mWidth = displayInfo.logicalWidth;
        this.mHeight = displayInfo.logicalHeight;
        this.mRotation = displayInfo.rotation;
        this.mCutout = displayInfo.displayCutout;
        this.mDensityDpi = displayInfo.logicalDensityDpi;
        this.mGlobalBoundsDp = new RectF();
        this.mHasNavigationBar = z;
        this.mHasStatusBar = z2;
        this.mAllowSeamlessRotationDespiteNavBarMoving = resources.getBoolean(R.bool.config_allowTheaterModeWakeFromDock);
        this.mNavigationBarCanMove = resources.getBoolean(R.bool.config_permissionsIndividuallyControlled);
        this.mReverseDefaultRotation = resources.getBoolean(R.bool.config_showAreaUpdateInfoSettings);
        recalcInsets(resources);
    }

    public final PointF localPxToGlobalDp(Number number, Number number2) {
        return new PointF(pxToDp(number) + this.mGlobalBoundsDp.left, pxToDp(number2) + this.mGlobalBoundsDp.top);
    }

    public final float pxToDp(Number number) {
        return (number.floatValue() * 160.0f) / this.mDensityDpi;
    }

    public void recalcInsets(Resources resources) {
        int dimensionPixelSize;
        int i = this.mRotation;
        int i2 = this.mWidth;
        int i3 = this.mHeight;
        DisplayCutout displayCutout = this.mCutout;
        InsetsState insetsState = this.mInsetsState;
        int i4 = this.mUiMode;
        Rect rect = this.mNonDecorInsets;
        boolean z = this.mHasNavigationBar;
        rect.setEmpty();
        if (z) {
            Rect displayFrame = insetsState.getDisplayFrame();
            Insets insetsCalculateInsets = insetsState.calculateInsets(displayFrame, displayFrame, WindowInsets.Type.navigationBars(), false);
            char c = (i2 == i3 || !resources.getBoolean(R.bool.config_permissionsIndividuallyControlled) || i2 <= i3) ? (char) 4 : i == 1 ? (char) 2 : (char) 1;
            boolean z2 = i2 > i3;
            if ((i4 & 15) == 3) {
                if (c == 4) {
                    dimensionPixelSize = resources.getDimensionPixelSize(z2 ? R.dimen.notification_2025_conversation_icon_badge_position : R.dimen.notification_2025_content_min_height);
                } else {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_2025_expand_button_icon_size);
                }
            } else if (c == 4) {
                dimensionPixelSize = resources.getDimensionPixelSize(z2 ? R.dimen.notification_2025_conversation_icon_badge_padding : R.dimen.notification_2025_content_margin_top);
            } else {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_2025_expand_button_horizontal_icon_padding);
            }
            if (c == 4) {
                rect.bottom = Math.max(insetsCalculateInsets.bottom, dimensionPixelSize);
            } else if (c == 2) {
                rect.right = Math.max(insetsCalculateInsets.right, dimensionPixelSize);
            } else if (c == 1) {
                rect.left = Math.max(insetsCalculateInsets.left, dimensionPixelSize);
            }
        }
        if (displayCutout != null) {
            rect.left = displayCutout.getSafeInsetLeft() + rect.left;
            rect.top = displayCutout.getSafeInsetTop() + rect.top;
            rect.right = displayCutout.getSafeInsetRight() + rect.right;
            rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
        }
        this.mStableInsets.set(this.mNonDecorInsets);
        boolean z3 = this.mHasStatusBar;
        if (z3) {
            Rect rect2 = this.mStableInsets;
            DisplayCutout displayCutout2 = this.mCutout;
            if (z3) {
                rect2.top = Math.max(rect2.top, SystemBarUtils.getStatusBarHeight(resources, displayCutout2));
            }
        }
        this.mNavBarFrameHeight = resources.getDimensionPixelSize(this.mWidth > this.mHeight ? R.dimen.notification_2025_badge_margin : R.dimen.notification_2025_badge_baseline);
        this.mTaskbarFrameHeight = SystemBarUtils.getTaskbarHeight(resources);
    }

    public final void rotateTo(int i, Resources resources) {
        int i2 = this.mWidth;
        int i3 = this.mHeight;
        int i4 = this.mRotation;
        boolean z = (((i - i4) + 4) % 4) % 2 != 0;
        this.mRotation = i;
        if (z) {
            this.mWidth = i3;
            this.mHeight = i2;
        }
        DisplayCutout displayCutout = this.mCutout;
        if (displayCutout != null) {
            this.mCutout = displayCutout.getRotated(i2, i3, i4, i);
        }
        recalcInsets(resources);
    }

    public final void set(DisplayLayout displayLayout) {
        this.mUiMode = displayLayout.mUiMode;
        this.mWidth = displayLayout.mWidth;
        this.mHeight = displayLayout.mHeight;
        this.mGlobalBoundsDp = displayLayout.mGlobalBoundsDp;
        this.mCutout = displayLayout.mCutout;
        this.mRotation = displayLayout.mRotation;
        this.mDensityDpi = displayLayout.mDensityDpi;
        this.mHasNavigationBar = displayLayout.mHasNavigationBar;
        this.mHasStatusBar = displayLayout.mHasStatusBar;
        this.mAllowSeamlessRotationDespiteNavBarMoving = displayLayout.mAllowSeamlessRotationDespiteNavBarMoving;
        this.mNavigationBarCanMove = displayLayout.mNavigationBarCanMove;
        this.mReverseDefaultRotation = displayLayout.mReverseDefaultRotation;
        this.mNavBarFrameHeight = displayLayout.mNavBarFrameHeight;
        this.mTaskbarFrameHeight = displayLayout.mTaskbarFrameHeight;
        this.mNonDecorInsets.set(displayLayout.mNonDecorInsets);
        this.mStableInsets.set(displayLayout.mStableInsets);
        this.mInsetsState.set(displayLayout.mInsetsState, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DisplayLayout(android.content.Context r7, android.view.Display r8) {
        /*
            r6 = this;
            r6.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.mNonDecorInsets = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.mStableInsets = r0
            r0 = 0
            r6.mHasNavigationBar = r0
            r6.mHasStatusBar = r0
            r6.mNavBarFrameHeight = r0
            r6.mTaskbarFrameHeight = r0
            r6.mAllowSeamlessRotationDespiteNavBarMoving = r0
            r6.mNavigationBarCanMove = r0
            r6.mReverseDefaultRotation = r0
            android.view.InsetsState r1 = new android.view.InsetsState
            r1.<init>()
            r6.mInsetsState = r1
            int r1 = r8.getDisplayId()
            android.view.DisplayInfo r2 = new android.view.DisplayInfo
            r2.<init>()
            r8.getDisplayInfo(r2)
            android.content.res.Resources r8 = r7.getResources()
            r3 = 1
            if (r1 != 0) goto L61
            java.lang.String r4 = "qemu.hw.mainkeys"
            java.lang.String r4 = android.os.SystemProperties.get(r4)
            java.lang.String r5 = "1"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L4b
        L49:
            r7 = r0
            goto L89
        L4b:
            java.lang.String r5 = "0"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L55
        L53:
            r7 = r3
            goto L89
        L55:
            android.content.res.Resources r7 = r7.getResources()
            r4 = 17891924(0x1110254, float:2.6633964E-38)
            boolean r7 = r7.getBoolean(r4)
            goto L89
        L61:
            int r4 = r2.type
            r5 = 5
            if (r4 != r5) goto L6e
            int r4 = r2.ownerUid
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r4 == r5) goto L6e
            r4 = r3
            goto L6f
        L6e:
            r4 = r0
        L6f:
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r5 = "force_desktop_mode_on_external_displays"
            int r7 = android.provider.Settings.Global.getInt(r7, r5, r0)
            if (r7 == 0) goto L7d
            r7 = r3
            goto L7e
        L7d:
            r7 = r0
        L7e:
            int r5 = r2.flags
            r5 = r5 & 64
            if (r5 != 0) goto L53
            if (r7 == 0) goto L49
            if (r4 != 0) goto L49
            goto L53
        L89:
            if (r1 != 0) goto L8c
            r0 = r3
        L8c:
            r6.init(r2, r8, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.DisplayLayout.<init>(android.content.Context, android.view.Display):void");
    }
}
