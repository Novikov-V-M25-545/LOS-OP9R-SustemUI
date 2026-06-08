package com.android.systemui.globalactions;

import android.os.SystemClock;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlobalActionsDialogLite.StandbyAction f$0;

    public /* synthetic */ GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GlobalActionsDialogLite.StandbyAction standbyAction = this.f$0;
        switch (i) {
            case 0:
                GlobalActionsDialogLite globalActionsDialogLite = standbyAction.this$0;
                globalActionsDialogLite.mUiEventLogger.log(GlobalActionsDialogLite.GlobalActionsEvent.GA_STANDBY_PRESS);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(1);
                globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0.f$0 = standbyAction;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0);
                break;
            default:
                standbyAction.this$0.mPowerManager.goToSleep(SystemClock.uptimeMillis(), 4, 0);
                break;
        }
    }
}
