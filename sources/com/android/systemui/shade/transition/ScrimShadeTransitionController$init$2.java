package com.android.systemui.shade.transition;

import com.android.systemui.Dumpable;
import java.io.PrintWriter;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimShadeTransitionController$init$2 implements Dumpable {
    public /* synthetic */ ScrimShadeTransitionController $tmp0;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ScrimShadeTransitionController scrimShadeTransitionController = this.$tmp0;
        printWriter.println(StringsKt__IndentKt.trimIndent("\n                ScrimShadeTransitionController:\n                  State:\n                    currentPanelState: " + scrimShadeTransitionController.currentPanelState + "\n                    lastExpansionFraction: " + scrimShadeTransitionController.lastExpansionFraction + "\n                    lastExpansionEvent: " + scrimShadeTransitionController.lastExpansionEvent + "\n            "));
    }
}
