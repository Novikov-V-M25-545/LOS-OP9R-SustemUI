package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$removeDesk$1 implements Consumer {
    public /* synthetic */ int $deskId;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopModeTransitionSource $transitionSource;

    public /* synthetic */ DesktopTasksController$IDesktopModeImpl$removeDesk$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason;
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksController.removeDesk$default((DesktopTasksController) obj, this.$deskId, DesktopModeEventLogger$Companion$WhenMappings.$EnumSwitchMapping$0[this.$transitionSource.ordinal()] == 4 ? DesktopModeEventLogger$Companion$ExitReason.RECENTS_DISMISS : DesktopModeEventLogger$Companion$ExitReason.UNKNOWN_EXIT);
                break;
            case 1:
                DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                int i = this.$deskId;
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
                IBinder iBinder = DesktopTasksController.SYNTHETIC_TRANSITION;
                desktopTasksController.moveToNextDisplay(i, desktopModeEventLogger$Companion$EnterReason, new DesktopTasksController$$ExternalSyntheticLambda6(1));
                break;
            default:
                DesktopTasksController desktopTasksController2 = (DesktopTasksController) obj;
                int i2 = this.$deskId;
                DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$WhenMappings.$EnumSwitchMapping$0[this.$transitionSource.ordinal()] == 4 ? DesktopModeEventLogger$Companion$ExitReason.RECENTS_DISMISS : DesktopModeEventLogger$Companion$ExitReason.UNKNOWN_EXIT;
                int i3 = desktopTasksController2.shellController.mUserId;
                Integer orCreateDefaultDeskId = desktopTasksController2.getOrCreateDefaultDeskId(i2, i3);
                if (orCreateDefaultDeskId != null) {
                    desktopTasksController2.removeDesk(i2, orCreateDefaultDeskId.intValue(), i3, desktopModeEventLogger$Companion$ExitReason);
                }
                break;
        }
    }
}
