package com.android.systemui.qs.composefragment;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QsBrightnessSettings {
    public int showSlider;
    public boolean sliderAtTop;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QsBrightnessSettings)) {
            return false;
        }
        QsBrightnessSettings qsBrightnessSettings = (QsBrightnessSettings) obj;
        return this.sliderAtTop == qsBrightnessSettings.sliderAtTop && this.showSlider == qsBrightnessSettings.showSlider;
    }

    public final int hashCode() {
        return Integer.hashCode(this.showSlider) + (Boolean.hashCode(this.sliderAtTop) * 31);
    }

    public final String toString() {
        return "QsBrightnessSettings(sliderAtTop=" + this.sliderAtTop + ", showSlider=" + this.showSlider + ")";
    }
}
