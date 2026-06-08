package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorProfile {
    public final BatteryColors.DarkTheme dark;
    public final BatteryColors.LightTheme light;

    public ColorProfile(BatteryColors.DarkTheme darkTheme, BatteryColors.LightTheme lightTheme) {
        this.dark = darkTheme;
        this.light = lightTheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorProfile)) {
            return false;
        }
        ColorProfile colorProfile = (ColorProfile) obj;
        return Intrinsics.areEqual(this.dark, colorProfile.dark) && Intrinsics.areEqual(this.light, colorProfile.light);
    }

    public final int hashCode() {
        return this.light.hashCode() + (this.dark.hashCode() * 31);
    }

    public final String toString() {
        return "ColorProfile(dark=" + this.dark + ", light=" + this.light + ")";
    }
}
