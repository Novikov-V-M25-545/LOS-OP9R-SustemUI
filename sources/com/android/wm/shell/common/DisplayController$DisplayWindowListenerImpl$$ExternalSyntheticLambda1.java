package com.android.wm.shell.common;

import android.content.Context;
import android.util.Slog;
import android.view.Display;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDesktopModeSupportedOnDisplay;
        switch (this.$r8$classId) {
            case 0:
                this.f$0.this$0.onDisplayAdded(this.f$1);
                return;
            case 1:
                DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl = this.f$0;
                int i = this.f$1;
                DisplayController displayController = displayWindowListenerImpl.this$0;
                synchronized (displayController.mDisplays) {
                    try {
                        if (displayController.mDisplays.get(i) == null) {
                            return;
                        }
                        for (int size = displayController.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                            ((DisplayController.OnDisplaysChangedListener) displayController.mDisplayChangedListeners.get(size)).onDisplayRemoved(i);
                        }
                        displayController.mDisplays.remove(i);
                        return;
                    } finally {
                    }
                }
            case 2:
                DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl2 = this.f$0;
                int i2 = this.f$1;
                DisplayController displayController2 = displayWindowListenerImpl2.this$0;
                synchronized (displayController2.mDisplays) {
                    try {
                        if (displayController2.mDisplays.get(i2) != null && displayController2.mDisplayManager.getDisplay(i2) != null) {
                            for (int size2 = displayController2.mDisplayChangedListeners.size() - 1; size2 >= 0; size2--) {
                                ((DisplayController.OnDisplaysChangedListener) displayController2.mDisplayChangedListeners.get(size2)).onFixedRotationFinished();
                            }
                            return;
                        }
                        Slog.w("DisplayController", "Skipping onFixedRotationFinished on unknown display, displayId=" + i2);
                        return;
                    } finally {
                    }
                }
            default:
                DisplayController.DisplayWindowListenerImpl displayWindowListenerImpl3 = this.f$0;
                int i3 = this.f$1;
                DisplayController displayController3 = displayWindowListenerImpl3.this$0;
                synchronized (displayController3.mDisplays) {
                    try {
                        DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) displayController3.mDisplays.get(i3);
                        Display display = displayController3.mDisplayManager.getDisplay(i3);
                        if (displayRecord != null && display != null) {
                            if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && displayRecord.mHasStatusAndNavBars != (zIsDesktopModeSupportedOnDisplay = displayController3.mDesktopState.isDesktopModeSupportedOnDisplay(display))) {
                                displayRecord.mHasStatusAndNavBars = zIsDesktopModeSupportedOnDisplay;
                                if (displayRecord.mDisplayId != 0) {
                                    Context context = displayRecord.mContext;
                                    displayRecord.setDisplayLayout(context, displayRecord.createLayout(context, display));
                                }
                            }
                            for (int size3 = displayController3.mDisplayChangedListeners.size() - 1; size3 >= 0; size3--) {
                                ((DisplayController.OnDisplaysChangedListener) displayController3.mDisplayChangedListeners.get(size3)).onDesktopModeEligibleChanged(i3);
                            }
                            return;
                        }
                        Slog.w("DisplayController", "Skipping onDesktopModeEligibleChanged on unknown display, displayId=" + i3);
                        return;
                    } finally {
                    }
                }
        }
    }
}
