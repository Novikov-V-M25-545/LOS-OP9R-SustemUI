package com.android.wm.shell.splitscreen;

import android.window.WindowContainerTransaction;
import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitScreenShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    public SplitScreenController mController;

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        SplitScreenController splitScreenController;
        splitScreenController = this.mController;
        String str = strArr[0];
        str.hashCode();
        switch (str) {
            case "switchSplitPosition":
                if (splitScreenController.mStageCoordinator.isSplitScreenVisible()) {
                    splitScreenController.mStageCoordinator.switchSplitPosition("shellCommand");
                    break;
                }
                break;
            case "moveToSideStage":
                if (strArr.length >= 3) {
                    splitScreenController.moveToStage(new Integer(strArr[1]).intValue(), strArr.length > 2 ? new Integer(strArr[2]).intValue() : 1, new WindowContainerTransaction());
                    break;
                } else {
                    printWriter.println("Error: task id should be provided as arguments");
                    break;
                }
                break;
            case "setSideStagePosition":
                if (strArr.length >= 2) {
                    splitScreenController.mStageCoordinator.setSideStagePosition(new Integer(strArr[1]).intValue(), null);
                    break;
                } else {
                    printWriter.println("Error: side stage position should be provided as arguments");
                    break;
                }
                break;
            case "exitSplitScreen":
                if (strArr.length >= 2) {
                    splitScreenController.mStageCoordinator.dismissSplitScreen(Integer.parseInt(strArr[1]), 0);
                    break;
                } else {
                    printWriter.println("Error: task id should be provided as arguments");
                    break;
                }
                break;
            default:
                printWriter.println("Invalid command: " + strArr[0]);
                break;
        }
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "    moveToSideStage <taskId> <SideStagePosition>", "      Move a task with given id in split-screen mode.", "    setSideStagePosition <SideStagePosition>", "      Sets the position of the side-stage.");
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "    switchSplitPosition", "      Reverses the split.", "    exitSplitScreen <taskId>", "      Exits split screen and leaves the provided split task on top.");
    }
}
