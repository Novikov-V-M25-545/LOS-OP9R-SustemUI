package com.android.systemui.keyguard.ui.transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BlurConfig {
    public float maxBlurRadiusPx;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlurConfig) {
            return Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.maxBlurRadiusPx, ((BlurConfig) obj).maxBlurRadiusPx) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.maxBlurRadiusPx) + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "BlurConfig(minBlurRadiusPx=0.0, maxBlurRadiusPx=" + this.maxBlurRadiusPx + ")";
    }
}
