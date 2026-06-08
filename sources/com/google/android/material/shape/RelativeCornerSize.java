package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RelativeCornerSize implements CornerSize {
    public float percent;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RelativeCornerSize) && this.percent == ((RelativeCornerSize) obj).percent;
    }

    @Override // com.google.android.material.shape.CornerSize
    public final float getCornerSize(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.percent;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.percent)});
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder(), (int) (this.percent * 100.0f), "%");
    }
}
