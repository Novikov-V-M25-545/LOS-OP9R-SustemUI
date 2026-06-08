package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RingerButtonUiModel {
    public final int backgroundColor;
    public final int cornerRadius;
    public final int tintColor;

    public RingerButtonUiModel(int i, int i2, int i3) {
        this.tintColor = i;
        this.backgroundColor = i2;
        this.cornerRadius = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerButtonUiModel)) {
            return false;
        }
        RingerButtonUiModel ringerButtonUiModel = (RingerButtonUiModel) obj;
        return this.tintColor == ringerButtonUiModel.tintColor && this.backgroundColor == ringerButtonUiModel.backgroundColor && this.cornerRadius == ringerButtonUiModel.cornerRadius;
    }

    public final int hashCode() {
        return Integer.hashCode(this.cornerRadius) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.backgroundColor, Integer.hashCode(this.tintColor) * 31, 31);
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.tintColor, this.backgroundColor, "RingerButtonUiModel(tintColor=", ", backgroundColor=", ", cornerRadius="), this.cornerRadius, ")");
    }
}
