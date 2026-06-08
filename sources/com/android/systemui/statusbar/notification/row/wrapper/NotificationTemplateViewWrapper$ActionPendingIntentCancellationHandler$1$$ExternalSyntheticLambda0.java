package com.android.systemui.statusbar.notification.row.wrapper;

import android.app.PendingIntent;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler.AnonymousClass1 f$0;
    public /* synthetic */ PendingIntent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationTemplateViewWrapper.ActionPendingIntentCancellationHandler.AnonymousClass1 anonymousClass1 = this.f$0;
        anonymousClass1.this$0.mOnCancelledCallback.accept(this.f$1);
        anonymousClass1.this$0.remove();
    }
}
