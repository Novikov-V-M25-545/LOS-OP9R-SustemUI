package com.android.systemui.globalactions;

import com.android.systemui.globalactions.GlobalActionsDialogLite;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLite f$0;

    public /* synthetic */ GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GlobalActionsDialogLite.ActionsDialogLite actionsDialogLite = this.f$0;
        switch (i) {
            case 0:
                int i2 = GlobalActionsDialogLite.ActionsDialogLite.$r8$clinit;
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3(1);
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3.f$0 = actionsDialogLite;
                VarHandle.storeStoreFence();
                actionsDialogLite.startAnimation(false, globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda3);
                break;
            default:
                int i3 = GlobalActionsDialogLite.ActionsDialogLite.$r8$clinit;
                actionsDialogLite.setDismissOverride(null);
                actionsDialogLite.hide();
                actionsDialogLite.dismiss();
                break;
        }
    }
}
