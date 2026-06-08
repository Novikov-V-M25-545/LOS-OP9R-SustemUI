package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ DesktopModeEventLogger$Companion$ExitReason f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopTasksController desktopTasksController = this.f$0;
        int i = this.f$1;
        Integer num = this.f$2;
        int i2 = this.f$3;
        boolean z = this.f$4;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = this.f$5;
        DesksTransitionObserver desksTransitionObserver = desktopTasksController.desksTransitionObserver;
        int iIntValue = num.intValue();
        DesktopTasksController$$ExternalSyntheticLambda9 desktopTasksController$$ExternalSyntheticLambda9 = new DesktopTasksController$$ExternalSyntheticLambda9(0);
        desktopTasksController$$ExternalSyntheticLambda9.f$0 = desktopTasksController;
        desktopTasksController$$ExternalSyntheticLambda9.f$1 = num;
        VarHandle.storeStoreFence();
        DeskTransition.DeactivateDesk deactivateDesk = new DeskTransition.DeactivateDesk((IBinder) obj, i, iIntValue, i2, z, desktopModeEventLogger$Companion$ExitReason);
        deactivateDesk.runOnTransitEnd = desktopTasksController$$ExternalSyntheticLambda9;
        desksTransitionObserver.addPendingTransition(deactivateDesk);
        return Unit.INSTANCE;
    }
}
