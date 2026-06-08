package com.android.wm.shell.common;

import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayDragMoveIndicatorController {
    public DisplayController displayController;
    public Map dragIndicators;
    public MultiDisplayDragMoveIndicatorSurface.Factory indicatorSurfaceFactory;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public ShellDesktopState shellDesktopState;

    public final void onDragEnd(int i, SurfaceControl.Transaction transaction) {
        Collection<MultiDisplayDragMoveIndicatorSurface> collectionValues;
        Map map = (Map) this.dragIndicators.remove(Integer.valueOf(i));
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        if (collectionValues.isEmpty()) {
            collectionValues = null;
        }
        if (collectionValues != null) {
            for (MultiDisplayDragMoveIndicatorSurface multiDisplayDragMoveIndicatorSurface : collectionValues) {
                SurfaceControl surfaceControl = multiDisplayDragMoveIndicatorSurface.surface;
                if (surfaceControl != null) {
                    transaction.remove(surfaceControl);
                }
                multiDisplayDragMoveIndicatorSurface.surface = null;
            }
            if (DesktopExperienceFlags.ENABLE_WINDOW_DROP_SMOOTH_TRANSITION.isTrue()) {
                return;
            }
            transaction.apply();
        }
    }
}
