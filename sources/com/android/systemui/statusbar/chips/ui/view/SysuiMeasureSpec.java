package com.android.systemui.statusbar.chips.ui.view;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SysuiMeasureSpec {
    public final int specInt;

    public SysuiMeasureSpec(int i) {
        this.specInt = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SysuiMeasureSpec) && this.specInt == ((SysuiMeasureSpec) obj).specInt;
    }

    public final int hashCode() {
        return Integer.hashCode(this.specInt);
    }

    public final String toString() {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.specInt, "SysuiMeasureSpec(specInt=", ")");
    }
}
