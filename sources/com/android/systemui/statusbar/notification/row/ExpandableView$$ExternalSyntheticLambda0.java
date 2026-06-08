package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ExpandableView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableView expandableView = this.f$0;
        PrintWriter printWriter = this.f$1;
        String[] strArr = this.f$2;
        ExpandableViewState expandableViewState = expandableView.mViewState;
        if (expandableViewState == null) {
            printWriter.println("no viewState!!!");
        } else {
            expandableViewState.dump(printWriter, strArr);
            printWriter.println();
        }
    }
}
