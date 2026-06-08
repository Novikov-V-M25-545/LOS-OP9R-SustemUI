package com.android.systemui.controls.controller;

import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsControllerImpl$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        ControlsControllerImpl controlsControllerImpl = this.this$0;
        DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
        ControlsControllerImpl$removeFavorites$1 controlsControllerImpl$removeFavorites$1 = new ControlsControllerImpl$removeFavorites$1(2);
        controlsControllerImpl$removeFavorites$1.$componentName = list;
        controlsControllerImpl$removeFavorites$1.this$0 = controlsControllerImpl;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$removeFavorites$1);
    }
}
