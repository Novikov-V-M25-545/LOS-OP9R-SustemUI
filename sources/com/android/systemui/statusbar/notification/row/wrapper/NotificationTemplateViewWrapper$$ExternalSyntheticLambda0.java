package com.android.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.app.PendingIntent;
import android.widget.Button;
import com.android.internal.widget.NotificationActionListLayout;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationTemplateViewWrapper f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = this.f$0;
        PendingIntent pendingIntent = (PendingIntent) obj;
        notificationTemplateViewWrapper.mCancelledPendingIntents.add(Integer.valueOf(System.identityHashCode(pendingIntent.getTarget().asBinder())));
        NotificationActionListLayout notificationActionListLayout = notificationTemplateViewWrapper.mActions;
        if (notificationActionListLayout != null) {
            int childCount = notificationActionListLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                Button button = (Button) notificationTemplateViewWrapper.mActions.getChildAt(i);
                if (pendingIntent.equals((PendingIntent) button.getTag(R.id.permission_group))) {
                    notificationTemplateViewWrapper.disableActionView(button);
                }
            }
        }
    }
}
