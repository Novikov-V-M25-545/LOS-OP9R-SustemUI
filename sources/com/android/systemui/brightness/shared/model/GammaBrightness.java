package com.android.systemui.brightness.shared.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GammaBrightness {
    public int value;

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m942toStringimpl(int i) {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "GammaBrightness(value=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GammaBrightness) && this.value == ((GammaBrightness) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m942toStringimpl(this.value);
    }
}
