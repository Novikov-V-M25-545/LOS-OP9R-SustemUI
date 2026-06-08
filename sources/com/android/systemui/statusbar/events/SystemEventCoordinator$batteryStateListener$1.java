package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventCoordinator$batteryStateListener$1 implements BatteryController.BatteryStateChangeCallback {
    public boolean plugged;
    public boolean stateKnown;
    public /* synthetic */ SystemEventCoordinator this$0;

    public final void notifyListeners(int i) {
        if (this.plugged) {
            SystemEventCoordinator systemEventCoordinator = this.this$0;
            BatteryInteractor batteryInteractor = systemEventCoordinator.batteryInteractor;
            SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = systemEventCoordinator.scheduler;
            if (systemStatusAnimationSchedulerImpl == null) {
                systemStatusAnimationSchedulerImpl = null;
            }
            int iIntValue = ((Number) batteryInteractor.batteryIconStyle.$$delegate_0.getValue()).intValue();
            boolean zBooleanValue = ((Boolean) batteryInteractor.showPercentNextToIcon.$$delegate_0.getValue()).booleanValue();
            BatteryEvent batteryEvent = new BatteryEvent();
            batteryEvent.batteryLevel = i;
            batteryEvent.batteryIconStyle = iIntValue;
            batteryEvent.showPercentNextToIcon = zBooleanValue;
            BatteryEvent$$ExternalSyntheticLambda0 batteryEvent$$ExternalSyntheticLambda0 = new BatteryEvent$$ExternalSyntheticLambda0();
            batteryEvent$$ExternalSyntheticLambda0.f$0 = batteryEvent;
            VarHandle.storeStoreFence();
            batteryEvent.viewCreator = batteryEvent$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            systemStatusAnimationSchedulerImpl.onStatusEvent(batteryEvent);
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        if (!this.stateKnown) {
            this.stateKnown = true;
            this.plugged = z;
            notifyListeners(i);
        } else if (this.plugged != z) {
            this.plugged = z;
            notifyListeners(i);
        }
    }
}
