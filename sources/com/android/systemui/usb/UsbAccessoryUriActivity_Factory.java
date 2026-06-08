package com.android.systemui.usb;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UsbAccessoryUriActivity_Factory implements Provider {
    public static UsbAccessoryUriActivity newInstance(DeviceProvisionedController deviceProvisionedController) {
        return new UsbAccessoryUriActivity(deviceProvisionedController);
    }
}
