package com.android.systemui.keyboard.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BacklightModel {
    public int level;
    public int maxLevel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BacklightModel)) {
            return false;
        }
        BacklightModel backlightModel = (BacklightModel) obj;
        return this.level == backlightModel.level && this.maxLevel == backlightModel.maxLevel;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxLevel) + (Integer.hashCode(this.level) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.level, this.maxLevel, "BacklightModel(level=", ", maxLevel=", ")");
    }
}
