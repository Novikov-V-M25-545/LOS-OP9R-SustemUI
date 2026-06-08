package com.android.systemui.battery.unified;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryDrawableState {
    public static final BatteryDrawableState DefaultInitialState = new BatteryDrawableState(50, false, ColorProfile.None, null);
    public final Drawable attribution;
    public final ColorProfile color;
    public final int level;
    public final boolean showPercent;

    public BatteryDrawableState(int i, boolean z, ColorProfile colorProfile, Drawable drawable) {
        this.level = i;
        this.showPercent = z;
        this.color = colorProfile;
        this.attribution = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryDrawableState)) {
            return false;
        }
        BatteryDrawableState batteryDrawableState = (BatteryDrawableState) obj;
        return this.level == batteryDrawableState.level && this.showPercent == batteryDrawableState.showPercent && this.color == batteryDrawableState.color && Intrinsics.areEqual(this.attribution, batteryDrawableState.attribution);
    }

    public final boolean hasForegroundContent() {
        return this.showPercent || this.attribution != null;
    }

    public final int hashCode() {
        int iHashCode = (this.color.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.level) * 31, 31, this.showPercent)) * 31;
        Drawable drawable = this.attribution;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        Drawable drawable = this.attribution;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("BatteryDrawableState(level=", this.level, ", showPercent=", this.showPercent, ", color=");
        sbM.append(this.color);
        sbM.append(", attribution=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
