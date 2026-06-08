package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeZone$Edge$Right implements ResizeZone {
    public static final ResizeZone$Edge$Right INSTANCE = new ResizeZone$Edge$Right();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ResizeZone$Edge$Right);
    }

    public final int hashCode() {
        return 1696718676;
    }

    @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
    /* JADX INFO: renamed from: processResizeDrag-YqVAtuI */
    public final Rect mo2548processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
        return new Rect(rect.left, rect.top, RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) + rect.right, rect.left + f, f2), rect.bottom);
    }

    public final String toString() {
        return "Right";
    }
}
