package com.android.systemui.util.kotlin;

import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FlowDumper extends Dumpable {
    @Override // com.android.systemui.Dumpable
    default void dump(PrintWriter printWriter, String[] strArr) {
        dumpFlows(DumpUtilsKt.asIndenting(printWriter));
    }

    void dumpFlows(IndentingPrintWriter indentingPrintWriter);
}
