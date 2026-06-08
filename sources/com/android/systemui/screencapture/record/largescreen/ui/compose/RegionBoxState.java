package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionBoxState {
    public ParcelableSnapshotMutableState captureButtonBounds$delegate;
    public Density density;
    public ParcelableSnapshotMutableState dragMode$delegate;
    public ParcelableSnapshotMutableState hoveredZone$delegate;
    public ParcelableSnapshotMutableState isHoveringBox$delegate;
    public ParcelableSnapshotMutableState isHoveringButton$delegate;
    public float minSizePx;
    public ParcelableSnapshotMutableState newBoxStartOffset$delegate;
    public ParcelableSnapshotMutableState rect$delegate;
    public ParcelableSnapshotMutableState resizeZone$delegate;
    public ParcelableSnapshotMutableFloatState screenHeight$delegate;
    public ParcelableSnapshotMutableFloatState screenWidth$delegate;

    public final void dragEnd() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.screenHeight$delegate;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.screenWidth$delegate;
        float f = this.minSizePx;
        Rect rect = getRect();
        if (rect != null) {
            float f2 = rect.top;
            float f3 = rect.left;
            float fCoerceIn = RangesKt.coerceIn(rect.right - f3, f, parcelableSnapshotMutableFloatState2.getFloatValue());
            float fCoerceIn2 = RangesKt.coerceIn(rect.bottom - f2, f, parcelableSnapshotMutableFloatState.getFloatValue());
            float floatValue = parcelableSnapshotMutableFloatState2.getFloatValue() - fCoerceIn;
            if (f3 > floatValue) {
                f3 = floatValue;
            }
            float floatValue2 = parcelableSnapshotMutableFloatState.getFloatValue() - fCoerceIn2;
            if (f2 > floatValue2) {
                f2 = floatValue2;
            }
            this.rect$delegate.setValue(new Rect(f3, f2, fCoerceIn + f3, fCoerceIn2 + f2));
        }
        this.dragMode$delegate.setValue(DragMode.NONE);
        this.resizeZone$delegate.setValue(null);
    }

    public final DragMode getDragMode() {
        return (DragMode) this.dragMode$delegate.getValue();
    }

    public final Rect getRect() {
        return (Rect) this.rect$delegate.getValue();
    }

    /* JADX INFO: renamed from: getResizeZone-9oZHULk, reason: not valid java name */
    public final ResizeZone m2547getResizeZone9oZHULk(int i, long j) {
        Rect rect = getRect();
        if (rect == null) {
            return null;
        }
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(j, rect.m393getTopLeftF1C5BW0());
        float fMo58toPx0680j_4 = this.density.mo58toPx0680j_4(Dp.m739constructorimpl((i == 2 || i == 3) ? 36 : 48));
        float f = rect.right - rect.left;
        float f2 = rect.bottom - rect.top;
        float fFloor = (float) Math.floor(fMo58toPx0680j_4 / 2);
        float f3 = 0.0f - fFloor;
        float f4 = f + fFloor;
        float f5 = f2 + fFloor;
        int i2 = (int) (jM383minusMKHz9U >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        int i3 = (int) (jM383minusMKHz9U & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i3);
        if (!(fIntBitsToFloat2 < f5) || !(((fIntBitsToFloat2 > f3 ? 1 : (fIntBitsToFloat2 == f3 ? 0 : -1)) >= 0) & (((fIntBitsToFloat > f4 ? 1 : (fIntBitsToFloat == f4 ? 0 : -1)) < 0) & ((fIntBitsToFloat > f3 ? 1 : (fIntBitsToFloat == f3 ? 0 : -1)) >= 0)))) {
            return null;
        }
        float f6 = -fFloor;
        float fIntBitsToFloat3 = Float.intBitsToFloat(i3);
        boolean z = f6 <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fFloor;
        float f7 = f2 - fFloor;
        float fIntBitsToFloat4 = Float.intBitsToFloat(i3);
        boolean z2 = f7 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f5;
        float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
        boolean z3 = f6 <= fIntBitsToFloat5 && fIntBitsToFloat5 <= fFloor;
        float f8 = f - fFloor;
        float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
        boolean z4 = f8 <= fIntBitsToFloat6 && fIntBitsToFloat6 <= f4;
        if (z && z3) {
            return ResizeZone$Corner$TopLeft.INSTANCE;
        }
        if (z && z4) {
            return ResizeZone$Corner$TopRight.INSTANCE;
        }
        if (z2 && z3) {
            return ResizeZone$Corner$BottomLeft.INSTANCE;
        }
        if (z2 && z4) {
            return ResizeZone$Corner$BottomRight.INSTANCE;
        }
        if (z3) {
            return ResizeZone$Edge$Left.INSTANCE;
        }
        if (z) {
            return ResizeZone$Edge$Top.INSTANCE;
        }
        if (z4) {
            return ResizeZone$Edge$Right.INSTANCE;
        }
        if (z2) {
            return ResizeZone$Edge$Bottom.INSTANCE;
        }
        return null;
    }
}
