package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.window.RemoteTransition;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$activateDesk$1 implements Consumer {
    public /* synthetic */ int $deskId;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteTransition $remoteTransition;
    public /* synthetic */ int $taskIdInFront;
    public /* synthetic */ DesktopModeTransitionSource $transitionSource;

    public /* synthetic */ DesktopTasksController$IDesktopModeImpl$activateDesk$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason;
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason2;
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                int i = this.$deskId;
                RemoteTransition remoteTransition = this.$remoteTransition;
                int i2 = this.$taskIdInFront;
                Integer numValueOf = i2 != -1 ? Integer.valueOf(i2) : null;
                switch (this.$transitionSource.ordinal()) {
                    case 0:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND;
                        break;
                    case 1:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_DRAG;
                        break;
                    case 2:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW_TASK_MENU;
                        break;
                    case 3:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_MENU_BUTTON;
                        break;
                    case 4:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                        break;
                    case 5:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.RECENTS;
                        break;
                    case 6:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.TASKBAR_ICON;
                        break;
                    default:
                        desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
                        break;
                }
                DesktopTasksController.activateDesk$default(desktopTasksController, i, 0, remoteTransition, numValueOf, desktopModeEventLogger$Companion$EnterReason, 2);
                break;
            default:
                DesktopTasksController desktopTasksController2 = (DesktopTasksController) obj;
                int i3 = this.$deskId;
                RemoteTransition remoteTransition2 = this.$remoteTransition;
                int i4 = this.$taskIdInFront;
                Integer numValueOf2 = i4 != -1 ? Integer.valueOf(i4) : null;
                DesktopModeTransitionSource desktopModeTransitionSource = this.$transitionSource;
                IBinder iBinder = DesktopTasksController.SYNTHETIC_TRANSITION;
                int i5 = desktopTasksController2.shellController.mUserId;
                DesktopTasksController.logV$4("showDesktopApps", new Object[0]);
                Integer orCreateDefaultDeskId = desktopTasksController2.getOrCreateDefaultDeskId(i3, i5);
                if (orCreateDefaultDeskId != null) {
                    int iIntValue = orCreateDefaultDeskId.intValue();
                    switch (desktopModeTransitionSource.ordinal()) {
                        case 0:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND;
                            break;
                        case 1:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_DRAG;
                            break;
                        case 2:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW_TASK_MENU;
                            break;
                        case 3:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_MENU_BUTTON;
                            break;
                        case 4:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                            break;
                        case 5:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.RECENTS;
                            break;
                        case 6:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.TASKBAR_ICON;
                            break;
                        default:
                            desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
                            break;
                    }
                    desktopTasksController2.activateDesk(iIntValue, i5, remoteTransition2, numValueOf2, desktopModeEventLogger$Companion$EnterReason2);
                }
                break;
        }
    }
}
