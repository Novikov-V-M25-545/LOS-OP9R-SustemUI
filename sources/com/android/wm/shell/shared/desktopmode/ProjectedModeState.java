package com.android.wm.shell.shared.desktopmode;

import android.hardware.display.DisplayManager;
import android.view.Display;
import android.window.DesktopExperienceFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProjectedModeState {
    public ProjectedModeState$callback$1 callback;
    public DesktopState desktopState;
    public DisplayManager displayManager;
    public boolean isProjectedMode;

    public final boolean getProjectedMode() {
        DisplayManager displayManager;
        Display[] displays;
        DesktopState desktopState = this.desktopState;
        if (DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() && !desktopState.isDesktopModeSupportedOnDisplay(0) && (displayManager = this.displayManager) != null && (displays = displayManager.getDisplays()) != null) {
            for (Display display : displays) {
                if (desktopState.isDesktopModeSupportedOnDisplay(display)) {
                    return true;
                }
            }
        }
        return false;
    }
}
