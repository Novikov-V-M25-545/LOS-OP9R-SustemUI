package com.android.wm.shell.windowdecor;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationInsets$Frame$Relative {
    public int height;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WindowDecorationInsets$Frame$Relative) && this.height == ((WindowDecorationInsets$Frame$Relative) obj).height;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height);
    }

    public final String toString() {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.height, "Relative(height=", ")");
    }
}
