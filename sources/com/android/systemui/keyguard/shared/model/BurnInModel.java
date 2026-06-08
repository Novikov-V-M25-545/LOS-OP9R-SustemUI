package com.android.systemui.keyguard.shared.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BurnInModel {
    public final float scale;
    public final boolean scaleClockOnly;
    public final int translationX;
    public final int translationY;

    public BurnInModel(int i, int i2, float f, boolean z) {
        this.translationX = i;
        this.translationY = i2;
        this.scale = f;
        this.scaleClockOnly = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInModel)) {
            return false;
        }
        BurnInModel burnInModel = (BurnInModel) obj;
        return this.translationX == burnInModel.translationX && this.translationY == burnInModel.translationY && Float.compare(this.scale, burnInModel.scale) == 0 && this.scaleClockOnly == burnInModel.scaleClockOnly;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.scaleClockOnly) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.translationY, Integer.hashCode(this.translationX) * 31, 31), this.scale, 31);
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.translationX, this.translationY, "BurnInModel(translationX=", ", translationY=", ", scale=");
        sbM.append(this.scale);
        sbM.append(", scaleClockOnly=");
        sbM.append(this.scaleClockOnly);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ BurnInModel(int i, int i2, int i3, float f) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? 0.9f : f, false);
    }
}
