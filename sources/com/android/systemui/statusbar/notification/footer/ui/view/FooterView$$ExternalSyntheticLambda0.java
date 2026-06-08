package com.android.systemui.statusbar.notification.footer.ui.view;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.row.FooterViewButton;
import com.android.systemui.util.DumpUtilsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FooterView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FooterView footerView = this.f$0;
        IndentingPrintWriter indentingPrintWriter = this.f$1;
        int i = FooterView.$r8$clinit;
        indentingPrintWriter.println("visibility: ".concat(DumpUtilsKt.visibilityString(footerView.getVisibility())));
        FooterViewButton footerViewButton = footerView.mClearAllButton;
        if (footerViewButton != null) {
            indentingPrintWriter.println("mClearAllButton visibility: ".concat(DumpUtilsKt.visibilityString(footerViewButton.getVisibility())));
        }
    }
}
