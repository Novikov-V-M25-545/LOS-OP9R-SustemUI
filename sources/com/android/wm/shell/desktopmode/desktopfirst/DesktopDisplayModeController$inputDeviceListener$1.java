package com.android.wm.shell.desktopmode.desktopfirst;

import android.hardware.input.InputManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopDisplayModeController$inputDeviceListener$1 implements InputManager.InputDeviceListener {
    public /* synthetic */ DesktopDisplayModeController this$0;

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        this.this$0.updateDefaultDisplayWindowingMode();
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        this.this$0.updateDefaultDisplayWindowingMode();
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        this.this$0.updateDefaultDisplayWindowingMode();
    }
}
