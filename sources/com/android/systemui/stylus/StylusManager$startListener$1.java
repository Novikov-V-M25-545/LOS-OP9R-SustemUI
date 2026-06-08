package com.android.systemui.stylus;

import android.os.Build;
import android.util.ArrayMap;
import android.util.Log;
import android.view.InputDevice;
import com.android.systemui.shared.hardware.InputManagerKt;
import java.util.Iterator;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.FilteringSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusManager$startListener$1 implements Runnable {
    public /* synthetic */ StylusManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.hasStarted) {
            return;
        }
        boolean z = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z) {
            Log.println(3, simpleName, "Listener has started.");
        }
        StylusManager stylusManager = this.this$0;
        stylusManager.hasStarted = true;
        Iterator it = InputManagerKt.getInputDeviceSequence(stylusManager.inputManager).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                break;
            }
            InputDevice inputDevice = (InputDevice) anonymousClass1.next();
            if (inputDevice.supportsSource(16386) && !inputDevice.isExternal() && StylusManager.access$isBatteryStateValid(stylusManager, inputDevice.getBatteryState())) {
                break;
            }
        }
        StylusManager stylusManager2 = this.this$0;
        for (int i : stylusManager2.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice2 = stylusManager2.inputManager.getInputDevice(i);
            if (inputDevice2 != null && inputDevice2.supportsSource(16386)) {
                ((ArrayMap) stylusManager2.inputDeviceAddressMap).put(Integer.valueOf(i), inputDevice2.getBluetoothAddress());
                if (inputDevice2.isExternal()) {
                    String bluetoothAddress = inputDevice2.getBluetoothAddress();
                    if (bluetoothAddress != null) {
                        stylusManager2.onStylusBluetoothConnected(i, bluetoothAddress);
                    }
                } else {
                    stylusManager2.registerBatteryListener(i);
                }
            }
        }
        StylusManager stylusManager3 = this.this$0;
        stylusManager3.inputManager.registerInputDeviceListener(stylusManager3, stylusManager3.handler);
    }
}
