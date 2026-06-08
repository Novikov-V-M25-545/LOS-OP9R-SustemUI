package com.android.wm.shell.shared.desktopmode;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.view.IDisplayWindowListener;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopStateImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ DesktopStateImpl f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        DesktopStateImpl desktopStateImpl = this.f$1;
        final ProjectedModeState projectedModeState = new ProjectedModeState();
        projectedModeState.desktopState = desktopStateImpl;
        projectedModeState.displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        projectedModeState.isProjectedMode = projectedModeState.getProjectedMode();
        IDisplayWindowListener iDisplayWindowListener = new IDisplayWindowListener.Stub() { // from class: com.android.wm.shell.shared.desktopmode.ProjectedModeState$callback$1
            public final void onDesktopModeEligibleChanged(int i) {
                ProjectedModeState projectedModeState2 = projectedModeState;
                projectedModeState2.isProjectedMode = projectedModeState2.getProjectedMode();
            }

            public final void onDisplayAddSystemDecorations(int i) {
            }

            public final void onDisplayAdded(int i) {
            }

            public final void onDisplayRemoveSystemDecorations(int i) {
            }

            public final void onDisplayRemoved(int i) {
            }

            public final void onFixedRotationFinished(int i) {
            }

            public final void onDisplayAnimationsDisabledChanged(int i, boolean z) {
            }

            public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            }

            public final void onFixedRotationStarted(int i, int i2) {
            }

            public final void onKeepClearAreasChanged(int i, List list, List list2) {
            }
        };
        projectedModeState.callback = iDisplayWindowListener;
        IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
        if (windowManagerService == null) {
            VarHandle.storeStoreFence();
            return projectedModeState;
        }
        windowManagerService.registerDisplayWindowListener(iDisplayWindowListener);
        VarHandle.storeStoreFence();
        return projectedModeState;
    }
}
