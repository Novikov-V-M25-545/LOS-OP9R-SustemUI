package com.android.systemui.statusbar.policy;

import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsControllerImpl$setCallback$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceControlsControllerImpl this$0;

    public /* synthetic */ DeviceControlsControllerImpl$setCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$1 = this.this$0.listingCallback;
                ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                controlsListingControllerImpl.getClass();
                controlsListingControllerImpl.addCallback((ControlsListingController.ControlsListingCallback) deviceControlsControllerImpl$listingCallback$1);
                break;
            case 1:
                ((ControlsControllerImpl) ((ControlsController) obj)).getClass();
                if (!Favorites.getAllStructures().isEmpty()) {
                    this.this$0.position = 3;
                    this.this$0.fireControlsUpdate();
                }
                break;
            case 2:
                ((ControlsListingControllerImpl) ((ControlsListingController) obj)).removeCallback(this.this$0.listingCallback);
                break;
            default:
                ((ControlsListingControllerImpl) ((ControlsListingController) obj)).removeCallback(this.this$0.listingCallback);
                break;
        }
    }
}
