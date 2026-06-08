package com.android.systemui.brightness.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessIcons {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof BrightnessIcons);
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.ic_brightness_full) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.drawable.ic_brightness_medium, Integer.hashCode(R.drawable.ic_brightness_low) * 31, 31);
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(R.drawable.ic_brightness_low, R.drawable.ic_brightness_medium, "BrightnessIcons(brightnessLow=", ", brightnessMid=", ", brightnessHigh="), R.drawable.ic_brightness_full, ")");
    }
}
