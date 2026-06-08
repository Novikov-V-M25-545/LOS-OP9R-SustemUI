package com.android.wm.shell.common;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DevicePostureController$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ DevicePostureController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TabletopModeController tabletopModeController = (TabletopModeController) obj;
        int i = this.f$0.mDevicePosture;
        if (tabletopModeController.mDevicePosture != i) {
            tabletopModeController.onDevicePostureOrDisplayRotationChanged(i, tabletopModeController.mDisplayRotation);
        }
    }
}
