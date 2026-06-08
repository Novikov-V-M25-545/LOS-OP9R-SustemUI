package com.android.systemui.statusbar.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        View view = this.f$1;
        SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
        expandableNotificationRow.getClass();
        view.setVisibility(4);
        expandableNotificationRow.resetAllContentAlphas();
    }
}
