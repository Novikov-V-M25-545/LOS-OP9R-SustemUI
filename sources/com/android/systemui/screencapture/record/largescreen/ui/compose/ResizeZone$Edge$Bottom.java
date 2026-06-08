package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeZone$Edge$Bottom implements ResizeZone {
    public static final ResizeZone$Edge$Bottom INSTANCE = new ResizeZone$Edge$Bottom();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ResizeZone$Edge$Bottom);
    }

    public final int hashCode() {
        return 606544883;
    }

    @Override // com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone
    /* JADX INFO: renamed from: processResizeDrag-YqVAtuI */
    public final Rect mo2548processResizeDragYqVAtuI(Rect rect, long j, float f, float f2, float f3) {
        return new Rect(rect.left, rect.top, rect.right, RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)) + rect.bottom, rect.top + f, f3));
    }

    public final String toString() {
        return "Bottom";
    }
}
