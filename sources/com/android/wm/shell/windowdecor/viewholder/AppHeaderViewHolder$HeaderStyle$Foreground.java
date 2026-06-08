package com.android.wm.shell.windowdecor.viewholder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHeaderViewHolder$HeaderStyle$Foreground {
    public final int color;
    public final int opacity;

    public AppHeaderViewHolder$HeaderStyle$Foreground(int i, int i2) {
        this.color = i;
        this.opacity = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppHeaderViewHolder$HeaderStyle$Foreground)) {
            return false;
        }
        AppHeaderViewHolder$HeaderStyle$Foreground appHeaderViewHolder$HeaderStyle$Foreground = (AppHeaderViewHolder$HeaderStyle$Foreground) obj;
        return this.color == appHeaderViewHolder$HeaderStyle$Foreground.color && this.opacity == appHeaderViewHolder$HeaderStyle$Foreground.opacity;
    }

    public final int hashCode() {
        return Integer.hashCode(this.opacity) + (Integer.hashCode(this.color) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.color, this.opacity, "Foreground(color=", ", opacity=", ")");
    }
}
