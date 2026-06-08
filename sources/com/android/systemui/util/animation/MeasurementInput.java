package com.android.systemui.util.animation;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MeasurementInput {
    public final int heightMeasureSpec;
    public int widthMeasureSpec;

    public MeasurementInput(int i, int i2) {
        this.widthMeasureSpec = i;
        this.heightMeasureSpec = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeasurementInput)) {
            return false;
        }
        MeasurementInput measurementInput = (MeasurementInput) obj;
        return this.widthMeasureSpec == measurementInput.widthMeasureSpec && this.heightMeasureSpec == measurementInput.heightMeasureSpec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.heightMeasureSpec) + (Integer.hashCode(this.widthMeasureSpec) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.widthMeasureSpec, this.heightMeasureSpec, "MeasurementInput(widthMeasureSpec=", ", heightMeasureSpec=", ")");
    }
}
