package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import android.graphics.Region;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipDragToResizeHandler {
    public int mDelta;
    public Rect mDisplayBounds;
    public Rect mDragCornerSize;
    public PipTouchHandler$$ExternalSyntheticLambda4 mMovementBoundsSupplier;
    public PhonePipMenuController mPhonePipMenuController;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipResizeGestureHandler mPipResizeGestureHandler;
    public PipScheduler mPipScheduler;
    public Rect mTmpBottomLeftCorner;
    public Rect mTmpBottomRightCorner;
    public Region mTmpRegion;
    public Rect mTmpTopLeftCorner;
    public Rect mTmpTopRightCorner;

    public final boolean isWithinDragResizeRegion(int i, int i2) {
        Rect bounds = this.mPipBoundsState.getBounds();
        Rect rect = this.mDragCornerSize;
        int i3 = this.mDelta;
        rect.set(0, 0, i3, i3);
        this.mTmpTopLeftCorner.set(this.mDragCornerSize);
        this.mTmpTopRightCorner.set(this.mDragCornerSize);
        this.mTmpBottomLeftCorner.set(this.mDragCornerSize);
        this.mTmpBottomRightCorner.set(this.mDragCornerSize);
        Rect rect2 = this.mTmpTopLeftCorner;
        int i4 = bounds.left;
        int i5 = this.mDelta;
        rect2.offset(i4 - ((i5 * 3) / 4), bounds.top - ((i5 * 3) / 4));
        Rect rect3 = this.mTmpTopRightCorner;
        int i6 = bounds.right;
        int i7 = this.mDelta;
        rect3.offset(i6 - (i7 / 4), bounds.top - ((i7 * 3) / 4));
        Rect rect4 = this.mTmpBottomLeftCorner;
        int i8 = bounds.left;
        int i9 = this.mDelta;
        rect4.offset(i8 - ((i9 * 3) / 4), bounds.bottom - (i9 / 4));
        Rect rect5 = this.mTmpBottomRightCorner;
        int i10 = bounds.right;
        int i11 = this.mDelta;
        rect5.offset(i10 - (i11 / 4), bounds.bottom - (i11 / 4));
        this.mTmpRegion.setEmpty();
        Region region = this.mTmpRegion;
        Rect rect6 = this.mTmpTopLeftCorner;
        Region.Op op = Region.Op.UNION;
        region.op(rect6, op);
        this.mTmpRegion.op(this.mTmpTopRightCorner, op);
        this.mTmpRegion.op(this.mTmpBottomLeftCorner, op);
        this.mTmpRegion.op(this.mTmpBottomRightCorner, op);
        return this.mTmpRegion.contains(i, i2);
    }
}
