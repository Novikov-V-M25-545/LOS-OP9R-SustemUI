package com.android.systemui.statusbar.notification.row;

import android.R;
import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationContentView$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ NotificationContentView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        View viewFindViewById;
        View viewFindViewById2;
        NotificationContentView notificationContentView = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        notificationContentView.mRemoteInputVisible = zBooleanValue;
        notificationContentView.setClipChildren(!zBooleanValue);
        int i = zBooleanValue ? 4 : 0;
        View view = notificationContentView.mExpandedChild;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id.action_menu_presenter)) != null) {
            viewFindViewById2.setImportantForAccessibility(i);
        }
        View view2 = notificationContentView.mHeadsUpChild;
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id.action_menu_presenter)) == null) {
            return;
        }
        viewFindViewById.setImportantForAccessibility(i);
    }
}
