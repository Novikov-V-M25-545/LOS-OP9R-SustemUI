package com.android.wm.shell.common.split;

import android.graphics.Rect;
import com.android.mechanics.spec.MotionSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DividerSnapAlgorithm {
    public boolean mAllowOffscreenRatios;
    public SnapTarget mDismissEndTarget;
    public SnapTarget mDismissStartTarget;
    public int mDisplayHeight;
    public int mDisplayWidth;
    public int mDividerSize;
    public SnapTarget mFirstSplitTarget;
    public boolean mFreeSnapMode;
    public Rect mInsets;
    public boolean mIsLeftRightSplit;
    public SnapTarget mLastSplitTarget;
    public SnapTarget mMiddleTarget;
    public float mMinDismissVelocityPxPerSecond;
    public float mMinFlingVelocityPxPerSecond;
    public MotionSpec mMotionSpec;
    public SnapTarget mSecondLastSplitTarget;
    public SnapTarget mSecondSplitTarget;
    public int mSnapMode;
    public ArrayList mTargets;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SnapTarget {
        public final float distanceMultiplier;
        public final int position;
        public final int snapPosition;

        public SnapTarget(int i, int i2) {
            this(i, i2, 1.0f);
        }

        public SnapTarget(int i, int i2, float f) {
            this.position = i;
            this.snapPosition = i2;
            this.distanceMultiplier = f;
        }
    }

    public final void addNonDismissingTargets(List list, List list2) {
        if (list.size() != list2.size()) {
            throw new IllegalStateException("unexpected number of snap positions");
        }
        for (int i = 0; i < list2.size(); i++) {
            this.mTargets.add(new SnapTarget(((Integer) list.get(i)).intValue(), ((Integer) list2.get(i)).intValue()));
        }
    }

    public final int getMiddleTargetPos() {
        boolean z = this.mIsLeftRightSplit;
        Rect rect = this.mInsets;
        int i = this.mDisplayWidth;
        int i2 = this.mDisplayHeight;
        int i3 = this.mDividerSize;
        int i4 = z ? rect.left : rect.top;
        return ((((z ? i - rect.right : i2 - rect.bottom) - i4) / 2) + i4) - (i3 / 2);
    }

    public final SnapTarget snap(int i, boolean z) {
        SnapTarget snapTarget;
        SnapTarget snapTarget2;
        SnapTarget snapTarget3;
        if (this.mFreeSnapMode && (snapTarget = this.mFirstSplitTarget) != (snapTarget2 = this.mMiddleTarget) && (snapTarget3 = this.mLastSplitTarget) != snapTarget2 && snapTarget.position < i && i < snapTarget3.position) {
            return new SnapTarget(i, 10);
        }
        int size = this.mTargets.size();
        int i2 = -1;
        float f = Float.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            SnapTarget snapTarget4 = (SnapTarget) this.mTargets.get(i3);
            float fAbs = Math.abs(i - snapTarget4.position);
            if (z) {
                fAbs /= snapTarget4.distanceMultiplier;
            }
            if (fAbs < f) {
                i2 = i3;
                f = fAbs;
            }
        }
        return (SnapTarget) this.mTargets.get(i2);
    }
}
