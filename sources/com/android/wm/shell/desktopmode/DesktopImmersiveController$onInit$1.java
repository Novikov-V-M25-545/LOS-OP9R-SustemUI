package com.android.wm.shell.desktopmode;

import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopImmersiveController$onInit$1 implements BiConsumer {
    public /* synthetic */ DesktopImmersiveController $tmp0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        DesktopImmersiveController desktopImmersiveController = this.$tmp0;
        desktopImmersiveController.getClass();
        printWriter.println(str + "DesktopImmersiveController");
        printWriter.println((str + "  ") + "pendingImmersiveTransitions=" + desktopImmersiveController.pendingImmersiveTransitions);
    }
}
