package com.android.systemui.statusbar.notification.row.wrapper;

import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler = this.f$0;
        switch (i) {
            case 0:
                actionPendingIntentCancellationHandler.mPendingIntent.registerCancelListener(actionPendingIntentCancellationHandler.mCancelListener);
                break;
            case 1:
                actionPendingIntentCancellationHandler.mPendingIntent.unregisterCancelListener(actionPendingIntentCancellationHandler.mCancelListener);
                break;
            default:
                actionPendingIntentCancellationHandler.mPendingIntent.unregisterCancelListener(actionPendingIntentCancellationHandler.mCancelListener);
                break;
        }
    }
}
