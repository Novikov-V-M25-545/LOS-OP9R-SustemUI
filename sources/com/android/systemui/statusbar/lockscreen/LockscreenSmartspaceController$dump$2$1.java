package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceTarget;
import java.io.PrintWriter;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$dump$2$1 implements Consumer {
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        List<SmartspaceTarget> list = (List) obj;
        this.$pw.println("   Number of targets: " + list.size());
        for (SmartspaceTarget smartspaceTarget : list) {
            this.$pw.println("      " + smartspaceTarget);
        }
        this.$pw.println();
    }
}
