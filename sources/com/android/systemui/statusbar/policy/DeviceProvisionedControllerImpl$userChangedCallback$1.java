package com.android.systemui.statusbar.policy;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceProvisionedControllerImpl$userChangedCallback$1 implements UserTracker.Callback {
    public /* synthetic */ DeviceProvisionedControllerImpl this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = this.this$0;
        deviceProvisionedControllerImpl.updateValues(i, false);
        deviceProvisionedControllerImpl.onUserSwitched();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
    }
}
