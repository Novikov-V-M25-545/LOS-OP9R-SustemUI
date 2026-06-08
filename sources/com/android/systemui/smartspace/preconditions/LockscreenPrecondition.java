package com.android.systemui.smartspace.preconditions;

import android.app.smartspace.SmartspaceSession;
import android.util.Log;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController$preconditionListener$1;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenPrecondition {
    public DeviceProvisionedController deviceProvisionedController;
    public LockscreenPrecondition$deviceProvisionedListener$1 deviceProvisionedListener;
    public boolean deviceReady;
    public ExecutionImpl execution;
    public Set listeners;

    public final void updateDeviceReadiness() {
        if (this.deviceReady) {
            return;
        }
        boolean z = ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).deviceProvisioned.get() && ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup();
        this.deviceReady = z;
        if (z) {
            ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).removeCallback(this.deviceProvisionedListener);
            synchronized (this.listeners) {
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    CommunalSmartspaceController communalSmartspaceController = ((CommunalSmartspaceController$preconditionListener$1) it.next()).this$0;
                    if (communalSmartspaceController.session != null || communalSmartspaceController.listeners.isEmpty()) {
                        SmartspaceSession smartspaceSession = communalSmartspaceController.session;
                        if (smartspaceSession != null) {
                            smartspaceSession.requestSmartspaceUpdate();
                        }
                    } else {
                        Log.d("CommunalSmartspaceCtrlr", "Precondition criteria changed. Attempting to connect session.");
                        communalSmartspaceController.connectSession();
                    }
                }
            }
        }
    }
}
