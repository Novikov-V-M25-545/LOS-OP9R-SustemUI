package com.android.systemui.biometrics;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Outline;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthPanelController extends ViewOutlineProvider {
    public int mContainerHeight;
    public int mContainerWidth;
    public int mContentHeight;
    public int mContentWidth;
    public Context mContext;
    public float mCornerRadius;
    public int mMargin;
    public View mPanelView;
    public int mPosition;
    public boolean mUseFullScreen;

    public final int getLeftBound(int i) {
        if (i == 1) {
            return (this.mContainerWidth - this.mContentWidth) / 2;
        }
        if (i != 2) {
            if (i == 3) {
                return (this.mContainerWidth - this.mContentWidth) - this.mMargin;
            }
            Log.e("BiometricPrompt/AuthPanelController", "Unrecognized position: " + i);
            return getLeftBound(1);
        }
        if (this.mUseFullScreen) {
            return this.mMargin;
        }
        return this.mMargin + WindowManagerUtils.getWindowManager(this.mContext).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).left;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i;
        int iMax;
        int iMin;
        int i2;
        int i3;
        int leftBound = getLeftBound(this.mPosition);
        int i4 = this.mPosition;
        if (this.mUseFullScreen) {
            i = this.mContentWidth + leftBound;
        } else {
            Context context = this.mContext;
            Insets insets = WindowManagerUtils.getWindowManager(context).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars());
            if (i4 == 3) {
                i2 = this.mContentWidth + leftBound;
                i3 = insets.right;
            } else {
                if (i4 == 2) {
                    i2 = this.mContentWidth + leftBound;
                    i3 = insets.left;
                }
                i = this.mContentWidth + leftBound;
            }
            i = i2 - i3;
        }
        int i5 = this.mPosition;
        if (i5 == 2 || i5 == 3) {
            iMax = Math.max((this.mContainerHeight - this.mContentHeight) / 2, this.mMargin);
        } else {
            int i6 = this.mContainerHeight - this.mContentHeight;
            int i7 = this.mMargin;
            iMax = Math.max(i6 - i7, i7);
        }
        int i8 = iMax;
        if (this.mUseFullScreen) {
            iMin = Math.min(this.mContentHeight + i8, this.mContainerHeight - this.mMargin);
        } else {
            Context context2 = this.mContext;
            Insets insets2 = WindowManagerUtils.getWindowManager(context2).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars());
            int i9 = this.mContentHeight + i8;
            int i10 = insets2.bottom;
            iMin = Math.min(i9 - i10, (this.mContainerHeight - this.mMargin) - i10);
        }
        outline.setRoundRect(leftBound, i8, i, iMin, this.mCornerRadius);
    }
}
