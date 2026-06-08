package com.android.systemui.haptics.slider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderHapticFeedbackFilter {
    public final boolean vibrateOnLowerBookend;
    public final boolean vibrateOnUpperBookend;

    public SliderHapticFeedbackFilter(int i, boolean z) {
        z = (i & 2) != 0 ? true : z;
        this.vibrateOnUpperBookend = true;
        this.vibrateOnLowerBookend = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderHapticFeedbackFilter)) {
            return false;
        }
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter = (SliderHapticFeedbackFilter) obj;
        return this.vibrateOnUpperBookend == sliderHapticFeedbackFilter.vibrateOnUpperBookend && this.vibrateOnLowerBookend == sliderHapticFeedbackFilter.vibrateOnLowerBookend;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.vibrateOnLowerBookend) + (Boolean.hashCode(this.vibrateOnUpperBookend) * 31);
    }

    public final String toString() {
        return "SliderHapticFeedbackFilter(vibrateOnUpperBookend=" + this.vibrateOnUpperBookend + ", vibrateOnLowerBookend=" + this.vibrateOnLowerBookend + ")";
    }
}
