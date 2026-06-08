package com.android.systemui.keyguard.shared.model;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrimAlpha {
    public final float behindAlpha;
    public final float notificationsAlpha;

    public ScrimAlpha(int i, float f, float f2) {
        f = (i & 2) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.0f : f2;
        this.behindAlpha = f;
        this.notificationsAlpha = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrimAlpha)) {
            return false;
        }
        ScrimAlpha scrimAlpha = (ScrimAlpha) obj;
        return Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.behindAlpha, scrimAlpha.behindAlpha) == 0 && Float.compare(this.notificationsAlpha, scrimAlpha.notificationsAlpha) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.notificationsAlpha) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(0.0f) * 31, this.behindAlpha, 31);
    }

    public final String toString() {
        return AppCompatTextHelper$$ExternalSyntheticOutline0.m("ScrimAlpha(frontAlpha=0.0, behindAlpha=", this.behindAlpha, ", notificationsAlpha=", this.notificationsAlpha, ")");
    }
}
