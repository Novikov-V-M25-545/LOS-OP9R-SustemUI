package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetSizeInfo {
    public final int maxHeightPx;
    public final int minHeightPx;

    public WidgetSizeInfo(int i, int i2) {
        this.minHeightPx = i;
        this.maxHeightPx = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetSizeInfo)) {
            return false;
        }
        WidgetSizeInfo widgetSizeInfo = (WidgetSizeInfo) obj;
        return this.minHeightPx == widgetSizeInfo.minHeightPx && this.maxHeightPx == widgetSizeInfo.maxHeightPx;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxHeightPx) + (Integer.hashCode(this.minHeightPx) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.minHeightPx, this.maxHeightPx, "WidgetSizeInfo(minHeightPx=", ", maxHeightPx=", ")");
    }
}
