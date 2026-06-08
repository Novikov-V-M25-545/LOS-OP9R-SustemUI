package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeZone$Edge$Top implements ResizeZone {
    public static final ResizeZone$Edge$Top INSTANCE = new ResizeZone$Edge$Top();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ResizeZone$Edge$Top);
    }

    public final int hashCode() {
        return -25047923;
    }

    @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
    /* JADX INFO: renamed from: processResizeDrag-YqVAtuI */
    public final Rect mo2548processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
        return new Rect(rect.left, RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.top, 0.0f, rect.bottom - f), rect.right, rect.bottom);
    }

    public final String toString() {
        return "Top";
    }
}
