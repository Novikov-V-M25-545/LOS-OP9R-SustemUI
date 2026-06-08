package com.android.systemui.accessibility.hearingaid;

import com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda9 implements HearingDevicesInputRoutingController.InputRoutingControlAvailableCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController.InputRoutingControlAvailableCallback
    public final void onResult(boolean z) {
        int i = this.$r8$classId;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        switch (i) {
            case 0:
                Executor executor = hearingDevicesDialogDelegate.mMainExecutor;
                HearingDevicesDialogDelegate$$ExternalSyntheticLambda17 hearingDevicesDialogDelegate$$ExternalSyntheticLambda17 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda17(1);
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda17.f$0 = hearingDevicesDialogDelegate;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda17.f$1 = z;
                VarHandle.storeStoreFence();
                executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda17);
                break;
            default:
                Executor executor2 = hearingDevicesDialogDelegate.mMainExecutor;
                HearingDevicesDialogDelegate$$ExternalSyntheticLambda17 hearingDevicesDialogDelegate$$ExternalSyntheticLambda172 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda17(0);
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda172.f$0 = hearingDevicesDialogDelegate;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda172.f$1 = z;
                VarHandle.storeStoreFence();
                executor2.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda172);
                break;
        }
    }
}
