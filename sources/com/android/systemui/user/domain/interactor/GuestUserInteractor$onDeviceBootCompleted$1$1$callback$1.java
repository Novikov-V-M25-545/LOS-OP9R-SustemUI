package com.android.systemui.user.domain.interactor;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ GuestUserInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        this.$continuation.resumeWith(Unit.INSTANCE);
        ((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).removeCallback(this);
    }
}
