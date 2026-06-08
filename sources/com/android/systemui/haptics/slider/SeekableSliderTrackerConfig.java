package com.android.systemui.haptics.slider;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SeekableSliderTrackerConfig {
    public final float jumpThreshold;
    public final float lowerBookendThreshold;
    public final float upperBookendThreshold;
    public final long waitTimeMillis;

    public SeekableSliderTrackerConfig(float f, float f2) {
        this.waitTimeMillis = 100L;
        this.jumpThreshold = 0.02f;
        this.lowerBookendThreshold = f;
        this.upperBookendThreshold = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeekableSliderTrackerConfig)) {
            return false;
        }
        SeekableSliderTrackerConfig seekableSliderTrackerConfig = (SeekableSliderTrackerConfig) obj;
        return this.waitTimeMillis == seekableSliderTrackerConfig.waitTimeMillis && Float.compare(this.jumpThreshold, seekableSliderTrackerConfig.jumpThreshold) == 0 && Float.compare(this.lowerBookendThreshold, seekableSliderTrackerConfig.lowerBookendThreshold) == 0 && Float.compare(this.upperBookendThreshold, seekableSliderTrackerConfig.upperBookendThreshold) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.upperBookendThreshold) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Long.hashCode(this.waitTimeMillis) * 31, this.jumpThreshold, 31), this.lowerBookendThreshold, 31);
    }

    public final String toString() {
        return "SeekableSliderTrackerConfig(waitTimeMillis=" + this.waitTimeMillis + ", jumpThreshold=" + this.jumpThreshold + ", lowerBookendThreshold=" + this.lowerBookendThreshold + ", upperBookendThreshold=" + this.upperBookendThreshold + ")";
    }

    public /* synthetic */ SeekableSliderTrackerConfig(int i, float f, float f2) {
        this((i & 4) != 0 ? 0.05f : f, (i & 8) != 0 ? 0.95f : f2);
    }
}
