package com.android.systemui.communal.ui.viewmodel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ResizeInfo {
    public final DragHandle fromHandle;
    public final boolean isExpanding;
    public final int spans;

    public ResizeInfo(int i, DragHandle dragHandle) {
        this.spans = i;
        this.fromHandle = dragHandle;
        this.isExpanding = i > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResizeInfo)) {
            return false;
        }
        ResizeInfo resizeInfo = (ResizeInfo) obj;
        return this.spans == resizeInfo.spans && this.fromHandle == resizeInfo.fromHandle;
    }

    public final int hashCode() {
        return this.fromHandle.hashCode() + (Integer.hashCode(this.spans) * 31);
    }

    public final String toString() {
        return "ResizeInfo(spans=" + this.spans + ", fromHandle=" + this.fromHandle + ")";
    }
}
