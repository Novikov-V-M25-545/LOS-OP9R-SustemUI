package com.android.systemui.topwindoweffects.ui.viewmodel;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SqueezeEffectHapticsBuilder {
    public static final VibrationAttributes VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(50).build();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SqueezeEffectHaptics {
        public final int initialDelay;
        public final VibrationEffect vibration;

        public SqueezeEffectHaptics(int i, VibrationEffect vibrationEffect) {
            this.initialDelay = i;
            this.vibration = vibrationEffect;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SqueezeEffectHaptics)) {
                return false;
            }
            SqueezeEffectHaptics squeezeEffectHaptics = (SqueezeEffectHaptics) obj;
            return this.initialDelay == squeezeEffectHaptics.initialDelay && Intrinsics.areEqual(this.vibration, squeezeEffectHaptics.vibration);
        }

        public final int hashCode() {
            return this.vibration.hashCode() + (Integer.hashCode(this.initialDelay) * 31);
        }

        public final String toString() {
            return "SqueezeEffectHaptics(initialDelay=" + this.initialDelay + ", vibration=" + this.vibration + ")";
        }
    }
}
