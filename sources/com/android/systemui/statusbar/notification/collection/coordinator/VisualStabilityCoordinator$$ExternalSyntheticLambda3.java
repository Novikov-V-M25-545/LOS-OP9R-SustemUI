package com.android.systemui.statusbar.notification.collection.coordinator;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VisualStabilityCoordinator$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VisualStabilityCoordinator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        VisualStabilityCoordinator visualStabilityCoordinator = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                visualStabilityCoordinator.mNotifPanelCollapsing = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates(zBooleanValue, "notifPanelCollapsing", false);
                break;
            case 1:
                visualStabilityCoordinator.mNotifPanelLaunchingActivity = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates(zBooleanValue, "notifPanelLaunchingActivity", false);
                break;
            default:
                visualStabilityCoordinator.mCommunalShowing = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates(zBooleanValue, "communalShowing", false);
                break;
        }
    }
}
