package com.android.wm.shell.shared.desktopmode;

import android.view.Display;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DesktopState {
    boolean canEnterDesktopMode();

    default boolean canEnterDesktopModeOrShowAppHandle() {
        return canEnterDesktopMode() || overridesShowAppHandle();
    }

    boolean enableMultipleDesktops();

    boolean enterDesktopByDefaultOnFreeformDisplay();

    boolean getShouldShowHomeBehindDesktop();

    boolean isDesktopModeSupportedOnDisplay(int i);

    boolean isDesktopModeSupportedOnDisplay(Display display);

    boolean isFreeformEnabled();

    boolean isProjectedMode();

    boolean overridesShowAppHandle();
}
