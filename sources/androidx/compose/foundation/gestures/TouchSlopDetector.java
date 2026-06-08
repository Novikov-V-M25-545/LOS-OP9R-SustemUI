package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchSlopDetector {
    public final Orientation orientation;
    public long totalPositionChange;

    public TouchSlopDetector(long j, Orientation orientation) {
        this.orientation = orientation;
        this.totalPositionChange = j;
    }

    /* JADX INFO: renamed from: addPointerInputChange-dBAh8RU, reason: not valid java name */
    public final long m91addPointerInputChangedBAh8RU(PointerInputChange pointerInputChange, float f) {
        long jM384plusMKHz9U = Offset.m384plusMKHz9U(this.totalPositionChange, Offset.m383minusMKHz9U(pointerInputChange.position, pointerInputChange.previousPosition));
        this.totalPositionChange = jM384plusMKHz9U;
        Orientation orientation = this.orientation;
        if ((orientation == null ? Offset.m382getDistanceimpl(jM384plusMKHz9U) : Math.abs(m92mainAxisk4lQ0M(jM384plusMKHz9U))) < f) {
            return 9205357640488583168L;
        }
        if (orientation == null) {
            long j = this.totalPositionChange;
            float fM382getDistanceimpl = Offset.m382getDistanceimpl(j);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / fM382getDistanceimpl;
            return Offset.m383minusMKHz9U(this.totalPositionChange, Offset.m385timestuRUvjQ(f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / fM382getDistanceimpl)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
        }
        float fM92mainAxisk4lQ0M = m92mainAxisk4lQ0M(this.totalPositionChange) - (Math.signum(m92mainAxisk4lQ0M(this.totalPositionChange)) * f);
        long j2 = this.totalPositionChange;
        Orientation orientation2 = Orientation.Horizontal;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (orientation == orientation2 ? j2 & 4294967295L : j2 >> 32));
        if (orientation == orientation2) {
            return (((long) Float.floatToRawIntBits(fM92mainAxisk4lQ0M)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fM92mainAxisk4lQ0M)) & 4294967295L);
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m92mainAxisk4lQ0M(long j) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
    }
}
