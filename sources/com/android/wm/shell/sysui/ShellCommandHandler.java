package com.android.wm.shell.sysui;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;
import java.util.TreeMap;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellCommandHandler {
    public TreeMap mCommands;
    public TreeMap mDumpables;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ShellCommandActionHandler {
        boolean onShellCommand(PrintWriter printWriter, String[] strArr);

        void printShellCommandHelp(String str, PrintWriter printWriter);
    }

    public final void addCommandCallback(String str, ShellCommandActionHandler shellCommandActionHandler, Object obj) {
        this.mCommands.put(str, shellCommandActionHandler);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_INIT, -7021501875761171703L, 0, str, obj.getClass().getSimpleName());
        }
    }

    public final void addDumpCallback(BiConsumer biConsumer, Object obj) {
        this.mDumpables.put(obj.getClass().getSimpleName(), biConsumer);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_INIT, 5564691995529851186L, 0, obj.getClass().getSimpleName());
        }
    }
}
