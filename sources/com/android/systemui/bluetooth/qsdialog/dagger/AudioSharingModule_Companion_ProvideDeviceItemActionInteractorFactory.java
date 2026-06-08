package com.android.systemui.bluetooth.qsdialog.dagger;

import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingModule_Companion_ProvideDeviceItemActionInteractorFactory implements Provider {
    public static DeviceItemActionInteractor provideDeviceItemActionInteractor(LocalBluetoothManager localBluetoothManager, Lazy lazy, Lazy lazy2) {
        if (localBluetoothManager != null) {
            Object obj = lazy.get();
            obj.getClass();
            return (DeviceItemActionInteractor) obj;
        }
        Object obj2 = lazy2.get();
        obj2.getClass();
        return (DeviceItemActionInteractor) obj2;
    }
}
