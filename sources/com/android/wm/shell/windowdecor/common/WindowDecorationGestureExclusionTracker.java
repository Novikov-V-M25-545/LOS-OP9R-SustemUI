package com.android.wm.shell.windowdecor.common;

import android.content.Context;
import android.graphics.Region;
import android.os.RemoteException;
import android.util.Slog;
import android.view.IWindowManager;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationGestureExclusionTracker implements DisplayController.OnDisplaysChangedListener {
    public Context context;
    public DisplayController displayController;
    public WindowDecorationGestureExclusionTracker$exclusionListener$1 exclusionListener;
    public Region exclusionRegion;
    public WindowDecorationGestureExclusionTracker$exclusionRegions$1 exclusionRegions;
    public ShellExecutor mainExecutor;
    public IWindowManager windowManager;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ WindowDecorationGestureExclusionTracker $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker = this.$tmp0;
            windowDecorationGestureExclusionTracker.getClass();
            if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
                windowDecorationGestureExclusionTracker.displayController.addDisplayWindowListener(windowDecorationGestureExclusionTracker);
                return;
            }
            try {
                windowDecorationGestureExclusionTracker.windowManager.registerSystemGestureExclusionListener(windowDecorationGestureExclusionTracker.exclusionListener, windowDecorationGestureExclusionTracker.context.getDisplayId());
            } catch (RemoteException e) {
                Slog.e("WindowDecorGestureExclTracker", "Failed to register window manager callbacks for display: " + windowDecorationGestureExclusionTracker.context.getDisplayId(), e);
            }
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        try {
            this.windowManager.registerSystemGestureExclusionListener(this.exclusionListener, i);
            this.exclusionRegions.put(Integer.valueOf(i), new Region());
        } catch (RemoteException e) {
            Slog.e("WindowDecorGestureExclTracker", "Failed to register window manager callbacks for display: " + i, e);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) throws Exception {
        try {
            this.windowManager.unregisterSystemGestureExclusionListener(this.exclusionListener, i);
        } catch (Exception e) {
            if (!(e instanceof IllegalArgumentException) && !(e instanceof RemoteException)) {
                throw e;
            }
            Slog.e("WindowDecorGestureExclTracker", "Failed to unregister window manager callbacks for display: " + i);
        }
        this.exclusionRegions.remove(Integer.valueOf(i));
    }

    public final String toString() {
        return this.exclusionRegions.toString();
    }
}
