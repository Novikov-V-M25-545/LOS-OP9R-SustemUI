package com.android.systemui.qs.tiles;

import com.android.systemui.controls.management.ControlsListingController;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsTile$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ DeviceControlsTile this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        DeviceControlsTile deviceControlsTile = this.this$0;
        if (deviceControlsTile.hasControlsApps.compareAndSet(list.isEmpty(), !list.isEmpty())) {
            deviceControlsTile.refreshState(null);
        }
    }
}
