package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ IndentingPrintWriter f$2;
    public /* synthetic */ String[] f$3;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        int i = this.f$1;
        PrintWriter printWriter = this.f$2;
        String[] strArr = this.f$3;
        SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
        expandableNotificationRow.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            printWriter.println();
            ((ExpandableView) expandableNotificationRow.mChildrenContainer.getTransientView(i2)).dump(printWriter, strArr);
        }
    }
}
