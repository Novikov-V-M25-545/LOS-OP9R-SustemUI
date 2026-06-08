package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopTaskTilingState desktopTaskTilingState;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                DesktopTasksController desktopTasksController = this.f$0;
                int i2 = this.f$1;
                int i3 = this.f$2;
                Integer num = (Integer) this.f$3;
                Set set = (Set) this.f$4;
                DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = (DesktopModeEventLogger$Companion$ExitReason) this.f$5;
                DesksTransitionObserver desksTransitionObserver = desktopTasksController.desksTransitionObserver;
                int iIntValue = num.intValue();
                DesktopDisplayEventHandler desktopDisplayEventHandler = desktopTasksController.onDeskRemovedListener;
                DesktopTasksController$$ExternalSyntheticLambda9 desktopTasksController$$ExternalSyntheticLambda9 = new DesktopTasksController$$ExternalSyntheticLambda9(1);
                desktopTasksController$$ExternalSyntheticLambda9.f$0 = desktopTasksController;
                desktopTasksController$$ExternalSyntheticLambda9.f$1 = num;
                VarHandle.storeStoreFence();
                desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDesk((IBinder) obj, i2, i3, iIntValue, set, desktopDisplayEventHandler, desktopModeEventLogger$Companion$ExitReason, desktopTasksController$$ExternalSyntheticLambda9));
                break;
            default:
                int i4 = this.f$1;
                int i5 = this.f$2;
                DesktopTasksController desktopTasksController2 = this.f$0;
                WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) this.f$3;
                DisplayLayout displayLayout = (DisplayLayout) this.f$4;
                DisplayLayout displayLayout2 = (DisplayLayout) this.f$5;
                DesktopRepository desktopRepository = (DesktopRepository) obj;
                if (i4 == desktopRepository.userId) {
                    Iterator it = CollectionsKt.toList(desktopRepository.getDeskIds(i5)).iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Number) it.next()).intValue();
                        Set activeTaskIdsInDesk = desktopRepository.getActiveTaskIdsInDesk(iIntValue2);
                        if (!activeTaskIdsInDesk.isEmpty()) {
                            Iterator it2 = activeTaskIdsInDesk.iterator();
                            while (it2.hasNext()) {
                                int iIntValue3 = ((Number) it2.next()).intValue();
                                ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksController2.shellTaskOrganizer.getRunningTaskInfo(iIntValue3);
                                if (runningTaskInfo != null) {
                                    Integer leftTiledTask = desktopRepository.getLeftTiledTask(iIntValue2);
                                    if (leftTiledTask != null && iIntValue3 == leftTiledTask.intValue()) {
                                        desktopTaskTilingState = DesktopTaskTilingState.LEFT;
                                    } else {
                                        Integer rightTiledTask = desktopRepository.getRightTiledTask(iIntValue2);
                                        desktopTaskTilingState = (rightTiledTask != null && iIntValue3 == rightTiledTask.intValue()) ? DesktopTaskTilingState.RIGHT : DesktopTaskTilingState.NONE;
                                    }
                                    desktopTasksController2.applyFreeformDisplayChange(windowContainerTransaction, runningTaskInfo, displayLayout, displayLayout2, desktopTaskTilingState, iIntValue2, null);
                                }
                            }
                        }
                    }
                }
                break;
        }
        return unit;
    }
}
