package com.android.systemui.statusbar.notification.collection.provider;

import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugModeFilterProvider implements Dumpable {
    public List allowedPackages;
    public CommandRegistry commandRegistry;
    public ListenerSet listeners;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotifFilterCommand implements Command {
        public /* synthetic */ DebugModeFilterProvider this$0;

        public static void invalidCommand(String str, PrintWriter printWriter) {
            printWriter.println("Error: ".concat(str));
            printWriter.println();
            printWriter.println("Usage: adb shell cmd statusbar notif-filter <command>");
            printWriter.println("Available commands:");
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "  reset", "     Restore the default system behavior.", "  allowed-pkgs <package> ...", "     Hide all notification except from packages listed here.");
            printWriter.println("     Providing no packages is treated as a reset.");
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            DebugModeFilterProvider debugModeFilterProvider = this.this$0;
            String str = (String) CollectionsKt.firstOrNull(list);
            if (Intrinsics.areEqual(str, "reset")) {
                if (list.size() > 1) {
                    invalidCommand("Unexpected arguments for 'reset' command", printWriter);
                    return;
                }
                debugModeFilterProvider.allowedPackages = EmptyList.INSTANCE;
            } else {
                if (!Intrinsics.areEqual(str, "allowed-pkgs")) {
                    if (str == null) {
                        invalidCommand("Missing command", printWriter);
                        return;
                    }
                    invalidCommand("Unknown command: " + CollectionsKt.firstOrNull(list), printWriter);
                    return;
                }
                debugModeFilterProvider.allowedPackages = CollectionsKt.drop(list, 1);
            }
            Log.d("DebugModeFilterProvider", "Updated allowedPackages: " + debugModeFilterProvider.allowedPackages);
            if (debugModeFilterProvider.allowedPackages.isEmpty()) {
                printWriter.print("Resetting allowedPackages ... ");
            } else {
                printWriter.print("Updating allowedPackages: " + debugModeFilterProvider.allowedPackages + " ... ");
            }
            Iterator it = debugModeFilterProvider.listeners.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            printWriter.println("DONE");
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "initialized", Boolean.valueOf(!this.listeners.isEmpty()));
        List list = this.allowedPackages;
        indentingPrintWriterAsIndenting.append("allowedPackages").append((CharSequence) ": ").println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }
}
