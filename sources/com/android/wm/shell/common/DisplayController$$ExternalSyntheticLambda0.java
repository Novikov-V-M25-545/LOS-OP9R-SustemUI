package com.android.wm.shell.common;

import android.hardware.display.DisplayManager;
import android.os.RemoteException;
import android.window.DesktopExperienceFlags;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayController displayController = this.f$0;
        try {
            for (int i : displayController.mWmService.registerDisplayWindowListener(displayController.mDisplayContainerListener)) {
                displayController.onDisplayAdded(i);
            }
            if (DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_WINDOW_DRAG.isTrue() && displayController.mDesktopState.canEnterDesktopMode()) {
                DisplayManager displayManager = displayController.mDisplayManager;
                ShellExecutor shellExecutor = displayController.mMainExecutor;
                DisplayController$$ExternalSyntheticLambda1 displayController$$ExternalSyntheticLambda1 = new DisplayController$$ExternalSyntheticLambda1();
                displayController$$ExternalSyntheticLambda1.f$0 = displayController;
                VarHandle.storeStoreFence();
                displayManager.registerTopologyListener(shellExecutor, displayController$$ExternalSyntheticLambda1);
                displayController.onDisplayTopologyChanged(displayController.mDisplayManager.getDisplayTopology());
            }
        } catch (RemoteException unused) {
            throw new RuntimeException("Unable to register display controller");
        }
    }
}
