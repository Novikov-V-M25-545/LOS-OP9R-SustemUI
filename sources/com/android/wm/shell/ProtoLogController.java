package com.android.wm.shell;

import com.android.internal.protolog.common.IProtoLog;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ProtoLogController implements ShellCommandHandler.ShellCommandActionHandler {
    public ShellCommandHandler mShellCommandHandler;
    public IProtoLog mShellProtoLog;

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        ProtoLogController$$ExternalSyntheticLambda1 protoLogController$$ExternalSyntheticLambda1;
        Objects.requireNonNull(printWriter);
        protoLogController$$ExternalSyntheticLambda1 = new ProtoLogController$$ExternalSyntheticLambda1();
        protoLogController$$ExternalSyntheticLambda1.f$0 = printWriter;
        VarHandle.storeStoreFence();
        String str = strArr[0];
        str.hashCode();
        switch (str) {
            case "enable-text":
                String[] strArr2 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                if (this.mShellProtoLog.startLoggingToLogcat(strArr2, protoLogController$$ExternalSyntheticLambda1) != 0) {
                    return false;
                }
                printWriter.println("Starting logging on groups: " + Arrays.toString(strArr2));
                return true;
            case "enable":
                return this.mShellProtoLog.startLoggingToLogcat((String[]) Arrays.copyOfRange(strArr, 1, strArr.length), protoLogController$$ExternalSyntheticLambda1) == 0;
            case "disable-text":
                String[] strArr3 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                if (this.mShellProtoLog.stopLoggingToLogcat(strArr3, protoLogController$$ExternalSyntheticLambda1) != 0) {
                    return false;
                }
                printWriter.println("Stopping logging on groups: " + Arrays.toString(strArr3));
                return true;
            case "status":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "save-for-bugreport":
                printWriter.println("(Deprecated) legacy command");
                return false;
            case "stop":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "start":
                printWriter.println("(Deprecated) legacy command. Use Perfetto commands instead.");
                return false;
            case "disable":
                return this.mShellProtoLog.stopLoggingToLogcat((String[]) Arrays.copyOfRange(strArr, 1, strArr.length), protoLogController$$ExternalSyntheticLambda1) == 0;
            default:
                printWriter.println("Invalid command: " + strArr[0]);
                printShellCommandHelp("", printWriter);
                return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        printWriter.println(str.concat("status"));
        printWriter.println(str.concat("  Get current ProtoLog status."));
        printWriter.println(str.concat("start"));
        printWriter.println(str.concat("  Start proto logging."));
        printWriter.println(str.concat("stop"));
        printWriter.println(str.concat("  Stop proto logging and flush to file."));
        printWriter.println(str.concat("enable [group...]"));
        printWriter.println(str.concat("  Enable proto logging for given groups."));
        printWriter.println(str.concat("disable [group...]"));
        printWriter.println(str.concat("  Disable proto logging for given groups."));
        printWriter.println(str.concat("enable-text [group...]"));
        printWriter.println(str.concat("  Enable logcat logging for given groups."));
        printWriter.println(str.concat("disable-text [group...]"));
        printWriter.println(str.concat("  Disable logcat logging for given groups."));
        printWriter.println(str.concat("save-for-bugreport"));
        printWriter.println(str.concat("  Flush proto logging to file, only if it's enabled."));
    }
}
