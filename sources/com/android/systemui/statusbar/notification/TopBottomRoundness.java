package com.android.systemui.statusbar.notification;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopBottomRoundness {
    public final float bottomRoundness;
    public final float topRoundness;

    public TopBottomRoundness(float f, float f2) {
        this.topRoundness = f;
        this.bottomRoundness = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopBottomRoundness)) {
            return false;
        }
        TopBottomRoundness topBottomRoundness = (TopBottomRoundness) obj;
        return Float.compare(this.topRoundness, topBottomRoundness.topRoundness) == 0 && Float.compare(this.bottomRoundness, topBottomRoundness.bottomRoundness) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottomRoundness) + (Float.hashCode(this.topRoundness) * 31);
    }

    public final String toString() {
        return AppCompatTextHelper$$ExternalSyntheticOutline0.m("TopBottomRoundness(topRoundness=", this.topRoundness, ", bottomRoundness=", this.bottomRoundness, ")");
    }

    public /* synthetic */ TopBottomRoundness(int i, float f, float f2) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }
}
