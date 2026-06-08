package com.android.wm.shell.sysui;

import com.android.wm.shell.sysui.ShellController;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ShellController.ShellInterfaceImpl f$0;
    public /* synthetic */ boolean[] f$1;
    public /* synthetic */ String[] f$2;
    public /* synthetic */ PrintWriter f$3;

    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r9 = this;
            com.android.wm.shell.sysui.ShellController$ShellInterfaceImpl r0 = r9.f$0
            boolean[] r1 = r9.f$1
            java.lang.String[] r2 = r9.f$2
            java.io.PrintWriter r9 = r9.f$3
            com.android.wm.shell.sysui.ShellController r0 = r0.this$0
            com.android.wm.shell.sysui.ShellCommandHandler r0 = r0.mShellCommandHandler
            r0.getClass()
            int r3 = r2.length
            r4 = 0
            r5 = 2
            if (r3 >= r5) goto L16
        L14:
            r3 = r4
            goto L7b
        L16:
            r3 = 1
            r6 = r2[r3]
            java.lang.String r7 = r6.toLowerCase()
            java.lang.String r8 = "help"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L5e
            java.lang.String r2 = "Window Manager Shell commands:"
            r9.println(r2)
            java.util.TreeMap r2 = r0.mCommands
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L34:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "  "
            com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(r9, r6, r5)
            java.util.TreeMap r6 = r0.mCommands
            java.lang.Object r5 = r6.get(r5)
            com.android.wm.shell.sysui.ShellCommandHandler$ShellCommandActionHandler r5 = (com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler) r5
            java.lang.String r6 = "    "
            r5.printShellCommandHelp(r6, r9)
            goto L34
        L53:
            java.lang.String r0 = "  help"
            r9.println(r0)
            java.lang.String r0 = "      Print this help text."
            r9.println(r0)
            goto L7b
        L5e:
            java.util.TreeMap r7 = r0.mCommands
            boolean r6 = r7.containsKey(r6)
            if (r6 != 0) goto L67
            goto L14
        L67:
            java.util.TreeMap r0 = r0.mCommands
            r6 = r2[r3]
            java.lang.Object r0 = r0.get(r6)
            com.android.wm.shell.sysui.ShellCommandHandler$ShellCommandActionHandler r0 = (com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler) r0
            int r6 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOfRange(r2, r5, r6)
            java.lang.String[] r2 = (java.lang.String[]) r2
            r0.onShellCommand(r9, r2)
        L7b:
            r1[r4] = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.sysui.ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.run():void");
    }
}
