package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconColors {
    public final int contrast;
    public final int tint;

    public MobileIconColors(int i, int i2) {
        this.tint = i;
        this.contrast = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileIconColors)) {
            return false;
        }
        MobileIconColors mobileIconColors = (MobileIconColors) obj;
        return this.tint == mobileIconColors.tint && this.contrast == mobileIconColors.contrast;
    }

    public final int hashCode() {
        return Integer.hashCode(this.contrast) + (Integer.hashCode(this.tint) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.tint, this.contrast, "MobileIconColors(tint=", ", contrast=", ")");
    }
}
