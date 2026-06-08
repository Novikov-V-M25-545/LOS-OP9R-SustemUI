package com.android.wm.shell.desktopmode;

import android.window.DesktopExperienceFlags;
import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    public DesktopTasksController controller;
    public FocusTransitionObserver focusTransitionObserver;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        int globallyFocusedTaskId;
        DesktopTasksController desktopTasksController = this.controller;
        FocusTransitionObserver focusTransitionObserver = this.focusTransitionObserver;
        String str = strArr[0];
        switch (str.hashCode()) {
            case -1839711158:
                if (str.equals("moveTaskToDesk")) {
                    if (strArr.length < 2) {
                        printWriter.println("Error: task id should be provided as arguments");
                    } else {
                        try {
                            int globallyFocusedTaskId2 = Integer.parseInt(strArr[1]);
                            if (globallyFocusedTaskId2 == 0) {
                                globallyFocusedTaskId2 = focusTransitionObserver.getGloballyFocusedTaskId();
                            }
                            if (globallyFocusedTaskId2 == -1) {
                                printWriter.println("Error: no appropriate task found");
                            } else {
                                if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                                    return DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController, globallyFocusedTaskId2, DesktopModeTransitionSource.ADB_COMMAND, null, null, 26);
                                }
                                if (strArr.length < 3) {
                                    printWriter.println("Error: desk id should be provided as arguments");
                                } else {
                                    try {
                                        DesktopTasksController.moveTaskToDesk$default(desktopTasksController, globallyFocusedTaskId2, Integer.parseInt(strArr[2]), 0, null, DesktopModeTransitionSource.ADB_COMMAND, 108);
                                        return true;
                                    } catch (NumberFormatException unused) {
                                        printWriter.println("Error: desk id should be an integer");
                                    }
                                }
                            }
                        } catch (NumberFormatException unused2) {
                            printWriter.println("Error: task id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case -1730550360:
                if (str.equals("moveTaskOutOfDesk")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: task id should be provided as arguments");
                    } else {
                        try {
                            desktopTasksController.moveToFullscreen(Integer.parseInt(strArr[1]), DesktopModeTransitionSource.ADB_COMMAND, null);
                            return true;
                        } catch (NumberFormatException unused3) {
                            printWriter.println("Error: task id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case -1686444368:
                if (str.equals("getActiveDeskId")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: task id should be provided as arguments");
                    } else {
                        try {
                            Integer.parseInt(strArr[1]);
                            printWriter.println("Not implemented.");
                        } catch (NumberFormatException unused4) {
                            printWriter.println("Error: display id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case -1195207124:
                if (str.equals("activateDesk")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: desk id should be provided as arguments");
                    } else {
                        try {
                            DesktopTasksController.activateDesk$default(desktopTasksController, Integer.parseInt(strArr[1]), 0, null, null, DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND, 14);
                            return true;
                        } catch (NumberFormatException unused5) {
                            printWriter.println("Error: desk id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case -1194240360:
                if (str.equals("moveTaskToFront")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: task id should be provided as arguments");
                    } else {
                        try {
                            DesktopTasksController.moveTaskToFront$default(desktopTasksController, Integer.parseInt(strArr[1]), 0, null, DesktopModeEventLogger$Companion$UnminimizeReason.UNKNOWN, 2);
                            return true;
                        } catch (NumberFormatException unused6) {
                            printWriter.println("Error: task id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case -374927963:
                if (str.equals("canCreateDesk")) {
                    if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        try {
                            Integer.parseInt(strArr[1]);
                            printWriter.println("Not implemented.");
                        } catch (NumberFormatException unused7) {
                            printWriter.println("Error: display id should be an integer");
                        }
                    } else {
                        printWriter.println("Not supported.");
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case 178446461:
                if (str.equals("removeAllDesks")) {
                    if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        DesktopTasksController.removeAllDesks$default(desktopTasksController, DesktopModeEventLogger$Companion$ExitReason.ADB_COMMAND_EXIT);
                        return false;
                    }
                    printWriter.println("Not supported.");
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case 1098090813:
                if (str.equals("removeDesk")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: desk id should be provided as arguments");
                    } else {
                        try {
                            DesktopTasksController.removeDesk$default(desktopTasksController, Integer.parseInt(strArr[1]), DesktopModeEventLogger$Companion$ExitReason.ADB_COMMAND_EXIT);
                            return true;
                        } catch (NumberFormatException unused8) {
                            printWriter.println("Error: desk id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case 1368733109:
                if (str.equals("createDesk")) {
                    if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        printWriter.println("Not supported.");
                    } else if (strArr.length < 2) {
                        printWriter.println("Error: desk id should be provided as arguments");
                    } else {
                        try {
                            DesktopTasksController.createDesk$default(desktopTasksController, Integer.parseInt(strArr[1]), 0, false, false, null, 62);
                            return true;
                        } catch (NumberFormatException unused9) {
                            printWriter.println("Error: display id should be an integer");
                        }
                    }
                    return false;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            case 1591557251:
                if (str.equals("moveToNextDisplay")) {
                    if (strArr.length >= 2) {
                        try {
                            globallyFocusedTaskId = Integer.parseInt(strArr[1]);
                        } catch (NumberFormatException unused10) {
                            printWriter.println("Error: task id should be an integer");
                        }
                        break;
                    } else {
                        globallyFocusedTaskId = focusTransitionObserver.getGloballyFocusedTaskId();
                    }
                    if (globallyFocusedTaskId == -1) {
                        printWriter.println("Error: no appropriate task found");
                        return false;
                    }
                    desktopTasksController.moveToNextDisplay(globallyFocusedTaskId, DesktopModeEventLogger$Companion$EnterReason.ADB_COMMAND, new DesktopTasksController$$ExternalSyntheticLambda6(1));
                    return true;
                }
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
            default:
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
                return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     moveTaskToDesk <taskId|0>", "      Move a task with given id to desktop mode. TaskId 0 means focused task on the default display.", "     moveToNextDisplay <taskId> ", "      Move a task with given id to next display.");
            return;
        }
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     moveTaskToDesk <taskId|0> <deskId>", "      Move a task with given id to the given desk and activate it. TaskId 0 means focused task on the default display.", "     moveToNextDisplay <taskId>", "      Move a task with given id to next display.");
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     createDesk <displayId>", "      Creates a desk on the given display.", "     activateDesk <deskId>", "      Activates the given desk.");
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     removeDesk <deskId> ", "      Removes the given desk and all of its windows.", "     removeAllDesks", "      Removes all the desks and their windows across all displays");
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     moveTaskToFront <taskId>", "      Moves a task in front of its siblings.", "     moveTaskOutOfDesk <taskId>", "      Moves the given desktop task out of the desk into fullscreen mode.");
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "     canCreateDesk <displayId>", "      Whether creating a new desk in the given display is allowed.", "     getActivateDeskId <displayId>", "      Print the id of the active desk in the given display.");
    }
}
