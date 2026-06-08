package com.android.systemui.communal.data.db;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetItem {
    public final String componentName;
    public final long itemId;
    public final int spanY;
    public final int spanYNew;
    public final long uid;
    public final int userSerialNumber;
    public final int widgetId;

    public CommunalWidgetItem(long j, int i, String str, long j2, int i2, int i3, int i4) {
        this.uid = j;
        this.widgetId = i;
        this.componentName = str;
        this.itemId = j2;
        this.userSerialNumber = i2;
        this.spanY = i3;
        this.spanYNew = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalWidgetItem)) {
            return false;
        }
        CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
        return this.uid == communalWidgetItem.uid && this.widgetId == communalWidgetItem.widgetId && Intrinsics.areEqual(this.componentName, communalWidgetItem.componentName) && this.itemId == communalWidgetItem.itemId && this.userSerialNumber == communalWidgetItem.userSerialNumber && this.spanY == communalWidgetItem.spanY && this.spanYNew == communalWidgetItem.spanYNew;
    }

    public final int hashCode() {
        return Integer.hashCode(this.spanYNew) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.spanY, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userSerialNumber, Scale$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.widgetId, Long.hashCode(this.uid) * 31, 31), this.componentName, 31), 31, this.itemId), 31), 31);
    }

    public final String toString() {
        return "CommunalWidgetItem(uid=" + this.uid + ", widgetId=" + this.widgetId + ", componentName=" + this.componentName + ", itemId=" + this.itemId + ", userSerialNumber=" + this.userSerialNumber + ", spanY=" + this.spanY + ", spanYNew=" + this.spanYNew + ")";
    }
}
