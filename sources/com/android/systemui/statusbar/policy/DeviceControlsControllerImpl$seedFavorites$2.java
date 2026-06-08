package com.android.systemui.statusbar.policy;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.controls.controller.SeedResponse;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsControllerImpl$seedFavorites$2 implements Consumer {
    public /* synthetic */ SharedPreferences $prefs;
    public /* synthetic */ DeviceControlsControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SeedResponse seedResponse = (SeedResponse) obj;
        Log.d("DeviceControlsControllerImpl", "Controls seeded: " + seedResponse);
        if (seedResponse.accepted) {
            DeviceControlsControllerImpl.addPackageToSeededSet(this.$prefs, seedResponse.packageName);
            DeviceControlsControllerImpl deviceControlsControllerImpl = this.this$0;
            if (deviceControlsControllerImpl.position == null) {
                deviceControlsControllerImpl.position = 7;
            }
            this.this$0.fireControlsUpdate();
            DeviceControlsControllerImpl deviceControlsControllerImpl2 = this.this$0;
            Optional optional = deviceControlsControllerImpl2.controlsComponent.controlsListingController;
            DeviceControlsControllerImpl$setCallback$1 deviceControlsControllerImpl$setCallback$1 = new DeviceControlsControllerImpl$setCallback$1(3);
            deviceControlsControllerImpl$setCallback$1.this$0 = deviceControlsControllerImpl2;
            VarHandle.storeStoreFence();
            optional.ifPresent(deviceControlsControllerImpl$setCallback$1);
        }
    }
}
