package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceConfig {
    public Insets insets;
    public boolean isLandscape;
    public boolean isLargeScreen;
    public boolean isRtl;
    public boolean isSmallTablet;
    public Rect windowBounds;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static DeviceConfig create(Context context, WindowManager windowManager) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout());
            Rect bounds = currentWindowMetrics.getBounds();
            Configuration configuration = context.getResources().getConfiguration();
            boolean z = false;
            boolean z2 = context.getResources().getConfiguration().orientation == 2;
            boolean z3 = MenuPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
            boolean z4 = configuration.smallestScreenWidthDp >= 600;
            Configuration configuration2 = context.getResources().getConfiguration();
            if (configuration2.smallestScreenWidthDp >= 600 && Math.max(configuration2.screenWidthDp, configuration2.screenHeightDp) < 960) {
                z = true;
            }
            DeviceConfig deviceConfig = new DeviceConfig();
            deviceConfig.isLargeScreen = z4;
            deviceConfig.isSmallTablet = z;
            deviceConfig.isLandscape = z2;
            deviceConfig.isRtl = z3;
            deviceConfig.windowBounds = bounds;
            deviceConfig.insets = insetsIgnoringVisibility;
            VarHandle.storeStoreFence();
            return deviceConfig;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceConfig)) {
            return false;
        }
        DeviceConfig deviceConfig = (DeviceConfig) obj;
        return this.isLargeScreen == deviceConfig.isLargeScreen && this.isSmallTablet == deviceConfig.isSmallTablet && this.isLandscape == deviceConfig.isLandscape && this.isRtl == deviceConfig.isRtl && Intrinsics.areEqual(this.windowBounds, deviceConfig.windowBounds) && Intrinsics.areEqual(this.insets, deviceConfig.insets);
    }

    public final int hashCode() {
        return this.insets.hashCode() + ((this.windowBounds.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isLargeScreen) * 31, 31, this.isSmallTablet), 31, this.isLandscape), 31, this.isRtl)) * 31);
    }

    public final String toString() {
        boolean z = this.isLargeScreen;
        boolean z2 = this.isSmallTablet;
        boolean z3 = this.isLandscape;
        boolean z4 = this.isRtl;
        Rect rect = this.windowBounds;
        Insets insets = this.insets;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("DeviceConfig(isLargeScreen=", ", isSmallTablet=", ", isLandscape=", z, z2);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isRtl=", ", windowBounds=", sbM, z3, z4);
        sbM.append(rect);
        sbM.append(", insets=");
        sbM.append(insets);
        sbM.append(")");
        return sbM.toString();
    }
}
