package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneSizeSpecSource implements PipDisplayLayoutState.DisplayIdListener {
    public Context context;
    public int mDefaultMinSize;
    public float mOptimizedAspectRatio;
    public int mOverridableMinSize;
    public Size mOverrideMinSize;
    public float mSquareDisplayThresholdForSystemPreferredSize;
    public float mSystemPreferredDefaultSizePercent;
    public float mSystemPreferredDefaultSizePercentForSquareDisplay;
    public float mSystemPreferredMinimumSizePercent;
    public float mSystemPreferredMinimumSizePercentForSquareDisplay;
    public PipDisplayLayoutState pipDisplayLayoutState;

    public final Size adjustOverrideMinSizeToAspectRatio(float f) {
        Size overrideMinSize = getOverrideMinSize();
        if (overrideMinSize == null) {
            return null;
        }
        return ((float) overrideMinSize.getWidth()) / ((float) overrideMinSize.getHeight()) > f ? new Size(overrideMinSize.getWidth(), (int) (overrideMinSize.getWidth() / f)) : new Size((int) (overrideMinSize.getHeight() * f), overrideMinSize.getHeight());
    }

    public final Size getDefaultSize(float f) {
        Size minSize = getMinSize(f);
        if (this.mOverrideMinSize != null) {
            return minSize;
        }
        int iMax = Math.max(Math.round((getMIsSquareDisplay() ? this.mSystemPreferredDefaultSizePercentForSquareDisplay : this.mSystemPreferredDefaultSizePercent) * getMaxSize(f).getWidth()), minSize.getWidth());
        return new Size(iMax, Math.round(iMax / f));
    }

    public final boolean getMIsSquareDisplay() {
        PipDisplayLayoutState pipDisplayLayoutState = this.pipDisplayLayoutState;
        return ((float) Math.min(pipDisplayLayoutState.getDisplayLayout().mWidth, pipDisplayLayoutState.getDisplayLayout().mHeight)) / ((float) Math.max(pipDisplayLayoutState.getDisplayLayout().mWidth, pipDisplayLayoutState.getDisplayLayout().mHeight)) > this.mSquareDisplayThresholdForSystemPreferredSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Size getMaxSize(float r7) {
        /*
            r6 = this;
            com.android.wm.shell.common.pip.PipDisplayLayoutState r0 = r6.pipDisplayLayoutState
            com.android.wm.shell.common.DisplayLayout r1 = r0.getDisplayLayout()
            android.graphics.Rect r1 = r0.getInsetBounds(r1)
            android.graphics.Rect r0 = r0.getDisplayBounds()
            int r2 = r1.left
            int r3 = r0.width()
            int r4 = r1.right
            int r3 = r3 - r4
            int r3 = r3 + r2
            int r2 = r1.top
            int r4 = r0.height()
            int r1 = r1.bottom
            int r4 = r4 - r1
            int r4 = r4 + r2
            int r1 = r0.width()
            int r1 = r1 - r3
            int r0 = r0.height()
            int r0 = r0 - r4
            int r0 = java.lang.Math.min(r1, r0)
            float r6 = r6.mOptimizedAspectRatio
            int r1 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r1 < 0) goto L56
            r1 = 1
            float r1 = (float) r1
            float r2 = r1 / r6
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 > 0) goto L56
            float r2 = (float) r0
            float r3 = r6 * r2
            float r6 = r7 - r6
            float r6 = r6 * r2
            float r1 = r1 + r7
            float r6 = r6 / r1
            float r6 = r6 + r3
            int r6 = java.lang.Math.round(r6)
            int r0 = java.lang.Math.min(r6, r0)
            float r6 = (float) r0
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            goto L6c
        L56:
            r6 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 <= 0) goto L63
            float r6 = (float) r0
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            goto L6c
        L63:
            float r6 = (float) r0
            float r6 = r6 * r7
            int r6 = java.lang.Math.round(r6)
            r5 = r0
            r0 = r6
            r6 = r5
        L6c:
            android.util.Size r7 = new android.util.Size
            r7.<init>(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.pip.PhoneSizeSpecSource.getMaxSize(float):android.util.Size");
    }

    public final Size getMinSize(float f) {
        int iRound;
        int iMax;
        if (this.mOverrideMinSize != null) {
            Size sizeAdjustOverrideMinSizeToAspectRatio = adjustOverrideMinSizeToAspectRatio(f);
            sizeAdjustOverrideMinSizeToAspectRatio.getClass();
            return sizeAdjustOverrideMinSizeToAspectRatio;
        }
        Size maxSize = getMaxSize(f);
        int iRound2 = Math.round((getMIsSquareDisplay() ? this.mSystemPreferredMinimumSizePercentForSquareDisplay : this.mSystemPreferredMinimumSizePercent) * maxSize.getWidth());
        int iRound3 = Math.round((getMIsSquareDisplay() ? this.mSystemPreferredMinimumSizePercentForSquareDisplay : this.mSystemPreferredMinimumSizePercent) * maxSize.getHeight());
        if (f > 1.0f) {
            iMax = Math.max(iRound3, this.mDefaultMinSize);
            iRound = Math.round(iMax * f);
        } else {
            int iMax2 = Math.max(iRound2, this.mDefaultMinSize);
            int iRound4 = Math.round(iMax2 / f);
            iRound = iMax2;
            iMax = iRound4;
        }
        return new Size(iRound, iMax);
    }

    public final int getOverrideMinEdgeSize$1() {
        Size overrideMinSize = getOverrideMinSize();
        if (overrideMinSize == null) {
            return 0;
        }
        return Math.min(overrideMinSize.getWidth(), overrideMinSize.getHeight());
    }

    public final Size getOverrideMinSize() {
        Size size = this.mOverrideMinSize;
        if (size == null) {
            return null;
        }
        if (size.getWidth() >= this.mOverridableMinSize && size.getHeight() >= this.mOverridableMinSize) {
            return size;
        }
        int i = this.mOverridableMinSize;
        return new Size(i, i);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.context = context;
        reloadResources();
    }

    public final void reloadResources() {
        Resources resources = this.context.getResources();
        this.mDefaultMinSize = resources.getDimensionPixelSize(R.dimen.default_minimal_size_pip_resizable_task);
        this.mOverridableMinSize = resources.getDimensionPixelSize(R.dimen.overridable_minimal_size_pip_resizable_task);
        this.mSystemPreferredDefaultSizePercent = resources.getFloat(R.dimen.config_pipSystemPreferredDefaultSizePercent);
        this.mSystemPreferredMinimumSizePercent = resources.getFloat(R.dimen.config_pipSystemPreferredMinimumSizePercent);
        this.mSquareDisplayThresholdForSystemPreferredSize = resources.getFloat(R.dimen.config_pipSquareDisplayThresholdForSystemPreferredSize);
        this.mSystemPreferredDefaultSizePercentForSquareDisplay = resources.getFloat(R.dimen.config_pipSystemPreferredDefaultSizePercentForSquareDisplay);
        this.mSystemPreferredMinimumSizePercentForSquareDisplay = resources.getFloat(R.dimen.config_pipSystemPreferredMinimumSizePercentForSquareDisplay);
        float f = resources.getFloat(R.dimen.config_pipLargeScreenOptimizedAspectRatio);
        if (f > 1.0f) {
            f = 0.5625f;
        }
        this.mOptimizedAspectRatio = f;
    }
}
