package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ DesktopTasksController f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ int f$6;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopTaskTilingState desktopTaskTilingState;
        Rect dividerBoundsForZombieSession;
        Rect rect;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Integer num = (Integer) this.f$0;
                DesktopTasksController desktopTasksController = this.f$1;
                int i2 = this.f$2;
                TaskInfo taskInfo = (TaskInfo) this.f$3;
                boolean z = this.f$4;
                WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) this.f$5;
                int i3 = this.f$6;
                IBinder iBinder = (IBinder) obj;
                if (num != null) {
                    int iIntValue = num.intValue();
                    DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT;
                    desktopTasksController.addPendingMinimizeTransition(iBinder, iIntValue);
                }
                desktopTasksController.addPendingTaskLimitTransition(iBinder, i2, taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
                if (taskInfo != null && z) {
                    desktopTasksController.addPendingAppLaunchTransition(iBinder, taskInfo.taskId, num, desktopTasksController.closeTopTransparentFullscreenTask(windowContainerTransaction, i2, Integer.valueOf(taskInfo.taskId), i3));
                }
                return unit;
            case 1:
                DesktopTasksController desktopTasksController2 = this.f$1;
                int i4 = this.f$2;
                int i5 = this.f$6;
                DesktopRepository desktopRepository = (DesktopRepository) this.f$0;
                Function1 function1 = (Function1) this.f$3;
                boolean z2 = this.f$4;
                DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = (DesktopModeEventLogger$Companion$EnterReason) this.f$5;
                Integer num2 = (Integer) obj;
                if (num2 == null) {
                    Object[] objArr = {Integer.valueOf(i4), Integer.valueOf(i5)};
                    desktopTasksController2.getClass();
                    DesktopTasksController.logW$3("Failed to add desk in displayId=%d for userId=%d", objArr);
                } else {
                    int iIntValue2 = num2.intValue();
                    DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) desktopTasksController2.displayController.mDisplays.get(i4);
                    desktopRepository.addDesk(i4, iIntValue2, displayRecord != null ? displayRecord.mUniqueId : null, false);
                    function1.invoke(num2);
                    if (z2) {
                        DesktopTasksController.activateDesk$default(desktopTasksController2, num2.intValue(), i5, null, null, desktopModeEventLogger$Companion$EnterReason, 12);
                    }
                }
                return unit;
            default:
                int i6 = this.f$2;
                boolean z3 = this.f$4;
                DesktopTasksController desktopTasksController3 = this.f$1;
                ShellTaskOrganizer shellTaskOrganizer = desktopTasksController3.shellTaskOrganizer;
                DesksOrganizer desksOrganizer = desktopTasksController3.desksOrganizer;
                WindowContainerTransaction windowContainerTransaction2 = (WindowContainerTransaction) this.f$5;
                List list = (List) this.f$0;
                int i7 = this.f$6;
                DisplayLayout displayLayout = (DisplayLayout) this.f$3;
                DesktopRepository desktopRepository2 = (DesktopRepository) obj;
                int i8 = desktopRepository2.userId;
                List list2 = CollectionsKt.toList(desktopRepository2.getDeskIds(i6));
                if (!z3) {
                    DesktopTasksController.logD$4("handleProjectedModeDisconnect: moving tasks to non-desktop display", new Object[0]);
                    DisplayAreaInfo displayAreaInfo = desktopTasksController3.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i7);
                    if (displayAreaInfo == null) {
                        throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i7, "Expected to find displayAreaInfo for displayId=").toString());
                    }
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        int iIntValue3 = ((Number) it.next()).intValue();
                        Iterator it2 = desktopRepository2.getActiveTaskIdsInDesk(iIntValue3).iterator();
                        while (it2.hasNext()) {
                            ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(((Number) it2.next()).intValue());
                            if (runningTaskInfo != null) {
                                windowContainerTransaction2.reparent(runningTaskInfo.token, displayAreaInfo.token, false);
                            }
                        }
                        ((RootTaskDesksOrganizer) desksOrganizer).removeDesk(iIntValue3, i8, windowContainerTransaction2);
                        DesktopTasksController$$ExternalSyntheticLambda23 desktopTasksController$$ExternalSyntheticLambda23 = new DesktopTasksController$$ExternalSyntheticLambda23(0);
                        desktopTasksController$$ExternalSyntheticLambda23.f$0 = desktopTasksController3;
                        desktopTasksController$$ExternalSyntheticLambda23.f$1 = i8;
                        desktopTasksController$$ExternalSyntheticLambda23.f$2 = i6;
                        desktopTasksController$$ExternalSyntheticLambda23.f$3 = iIntValue3;
                        VarHandle.storeStoreFence();
                        list.add(desktopTasksController$$ExternalSyntheticLambda23);
                    }
                    return unit;
                }
                DisplayController displayController = desktopTasksController3.displayController;
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    int iIntValue4 = ((Number) it3.next()).intValue();
                    Set activeTaskIdsInDesk = desktopRepository2.getActiveTaskIdsInDesk(iIntValue4);
                    int i9 = 1;
                    if (activeTaskIdsInDesk.isEmpty()) {
                        DesktopTasksController.logD$4("handleExtendedModeDisconnect: removing empty desk=%d of user=%d", Integer.valueOf(iIntValue4), Integer.valueOf(i8));
                        ((RootTaskDesksOrganizer) desksOrganizer).removeDesk(iIntValue4, i8, windowContainerTransaction2);
                        DesktopTasksController$$ExternalSyntheticLambda23 desktopTasksController$$ExternalSyntheticLambda232 = new DesktopTasksController$$ExternalSyntheticLambda23(i9);
                        desktopTasksController$$ExternalSyntheticLambda232.f$0 = desktopTasksController3;
                        desktopTasksController$$ExternalSyntheticLambda232.f$1 = i8;
                        desktopTasksController$$ExternalSyntheticLambda232.f$2 = i6;
                        desktopTasksController$$ExternalSyntheticLambda232.f$3 = iIntValue4;
                        VarHandle.storeStoreFence();
                        list.add(desktopTasksController$$ExternalSyntheticLambda232);
                    } else {
                        Unit unit2 = unit;
                        DesktopTasksController.logD$4("handleExtendedModeDisconnect: reparenting desk=%d to display=%d for user=%d", Integer.valueOf(iIntValue4), Integer.valueOf(i7), Integer.valueOf(i8));
                        boolean zContains = activeTaskIdsInDesk.contains(Integer.valueOf(desktopTasksController3.focusTransitionObserver.getGloballyFocusedTaskId()));
                        RootTaskDesksOrganizer rootTaskDesksOrganizer = (RootTaskDesksOrganizer) desksOrganizer;
                        DesktopTasksController desktopTasksController4 = desktopTasksController3;
                        Object[] objArr2 = {Integer.valueOf(iIntValue4), Integer.valueOf(i7), Boolean.valueOf(zContains)};
                        rootTaskDesksOrganizer.getClass();
                        RootTaskDesksOrganizer.logV("moveDeskToDisplay deskId=%d, displayId=%d, toTop=%b", objArr2);
                        DisplayAreaInfo displayAreaInfo2 = rootTaskDesksOrganizer.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i7);
                        if (displayAreaInfo2 == null) {
                            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i7, "DisplayAreaInfo not found for displayId=").toString());
                        }
                        Object obj2 = rootTaskDesksOrganizer.deskRootsByDeskId.get(iIntValue4);
                        if (obj2 == null) {
                            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(iIntValue4, "Root not found for desk: ").toString());
                        }
                        RootTaskDesksOrganizer.DeskRoot deskRoot = (RootTaskDesksOrganizer.DeskRoot) obj2;
                        List list3 = list;
                        windowContainerTransaction2.reparent(deskRoot.token, displayAreaInfo2.token, zContains);
                        RootTaskDesksOrganizer.DeskMinimizationRoot deskMinimizationRoot = (RootTaskDesksOrganizer.DeskMinimizationRoot) rootTaskDesksOrganizer.deskMinimizationRootsByDeskId.get(Integer.valueOf(iIntValue4));
                        if (deskMinimizationRoot == null) {
                            throw new IllegalStateException(("Minimization root not found for desk: " + iIntValue4).toString());
                        }
                        windowContainerTransaction2.reparent(deskMinimizationRoot.token, displayAreaInfo2.token, false);
                        windowContainerTransaction2.setWindowingMode(deskRoot.token, 5);
                        windowContainerTransaction2.setWindowingMode(deskMinimizationRoot.token, 5);
                        windowContainerTransaction2.setDensityDpi(deskRoot.token, 0);
                        windowContainerTransaction2.setDensityDpi(deskMinimizationRoot.token, 0);
                        Iterator it4 = desktopRepository2.getActiveTaskIdsInDesk(iIntValue4).iterator();
                        while (it4.hasNext()) {
                            int iIntValue5 = ((Number) it4.next()).intValue();
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(iIntValue5);
                            if (runningTaskInfo2 != null) {
                                Integer leftTiledTask = desktopRepository2.getLeftTiledTask(iIntValue4);
                                if (leftTiledTask != null && iIntValue5 == leftTiledTask.intValue()) {
                                    desktopTaskTilingState = DesktopTaskTilingState.LEFT;
                                } else {
                                    Integer rightTiledTask = desktopRepository2.getRightTiledTask(iIntValue4);
                                    desktopTaskTilingState = (rightTiledTask != null && iIntValue5 == rightTiledTask.intValue()) ? DesktopTaskTilingState.RIGHT : DesktopTaskTilingState.NONE;
                                }
                                Rect rect2 = new Rect();
                                Rect rect3 = new Rect();
                                boolean z4 = zContains;
                                DisplayLayout displayLayout2 = displayController.getDisplayLayout(runningTaskInfo2.displayId);
                                if (displayLayout2 == null || displayLayout == null) {
                                    return unit2;
                                }
                                displayLayout.getStableBounds(rect2);
                                displayLayout2.getStableBounds(rect3);
                                Context displayContext = displayController.getDisplayContext(i7);
                                if (displayContext == null) {
                                    return unit2;
                                }
                                Iterator it5 = it4;
                                DesktopTaskTilingState desktopTaskTilingState2 = desktopTaskTilingState;
                                double d = ((double) displayLayout.mDensityDpi) / ((double) displayLayout2.mDensityDpi);
                                int iOrdinal = desktopTaskTilingState2.ordinal();
                                if (iOrdinal == 1) {
                                    dividerBoundsForZombieSession = DesktopTilingWindowDecoration.Companion.getDividerBoundsForZombieSession(runningTaskInfo2.configuration.windowConfiguration.getBounds(), null, rect2, rect3, d, displayContext);
                                } else if (iOrdinal != 2) {
                                    rect = null;
                                    int i10 = i7;
                                    DisplayLayout displayLayout3 = displayLayout;
                                    desktopTasksController4.applyFreeformDisplayChange(windowContainerTransaction2, runningTaskInfo2, displayLayout3, displayController.getDisplayLayout(runningTaskInfo2.displayId), desktopTaskTilingState2, iIntValue4, rect);
                                    i8 = i8;
                                    desktopRepository2 = desktopRepository2;
                                    displayLayout = displayLayout3;
                                    it4 = it5;
                                    i7 = i10;
                                    zContains = z4;
                                } else {
                                    dividerBoundsForZombieSession = DesktopTilingWindowDecoration.Companion.getDividerBoundsForZombieSession(null, runningTaskInfo2.configuration.windowConfiguration.getBounds(), rect2, rect3, d, displayContext);
                                }
                                rect = dividerBoundsForZombieSession;
                                int i102 = i7;
                                DisplayLayout displayLayout32 = displayLayout;
                                desktopTasksController4.applyFreeformDisplayChange(windowContainerTransaction2, runningTaskInfo2, displayLayout32, displayController.getDisplayLayout(runningTaskInfo2.displayId), desktopTaskTilingState2, iIntValue4, rect);
                                i8 = i8;
                                desktopRepository2 = desktopRepository2;
                                displayLayout = displayLayout32;
                                it4 = it5;
                                i7 = i102;
                                zContains = z4;
                            }
                        }
                        boolean z5 = zContains;
                        int i11 = i7;
                        DesktopRepository desktopRepository3 = desktopRepository2;
                        int i12 = i8;
                        desktopTasksController3 = desktopTasksController4;
                        DisplayLayout displayLayout4 = displayLayout;
                        DesktopTasksController$$ExternalSyntheticLambda23 desktopTasksController$$ExternalSyntheticLambda233 = new DesktopTasksController$$ExternalSyntheticLambda23(2);
                        desktopTasksController$$ExternalSyntheticLambda233.f$0 = desktopTasksController3;
                        desktopTasksController$$ExternalSyntheticLambda233.f$1 = i12;
                        desktopTasksController$$ExternalSyntheticLambda233.f$2 = iIntValue4;
                        desktopTasksController$$ExternalSyntheticLambda233.f$3 = i11;
                        VarHandle.storeStoreFence();
                        list3.add(desktopTasksController$$ExternalSyntheticLambda233);
                        WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction2;
                        Function1 function1UpdateDesksActivationOnDisconnection = desktopTasksController3.updateDesksActivationOnDisconnection(iIntValue4, i11, i12, windowContainerTransaction3, z5);
                        windowContainerTransaction2 = windowContainerTransaction3;
                        if (function1UpdateDesksActivationOnDisconnection != null) {
                            list3.add(function1UpdateDesksActivationOnDisconnection);
                        }
                        i8 = i12;
                        desktopRepository2 = desktopRepository3;
                        i7 = i11;
                        unit = unit2;
                        list = list3;
                        displayLayout = displayLayout4;
                    }
                }
                return unit;
        }
    }
}
